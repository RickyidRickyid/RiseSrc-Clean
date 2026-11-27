using System.IO;
using System.IO.Compression;
using System.Text;
using System.Text.Json;
using RiseLauncher.Models;

namespace RiseLauncher.Services;

public sealed class ConfigItem
{
    public string Name { get; set; } = "";
    public string FileName { get; set; } = "";
    public string ServerIp { get; set; } = "";
    public string Updated { get; set; } = "";
    public bool IsFeatured { get; set; }
    public bool IsBuiltin { get; set; }
    public bool IsActive { get; set; }
    public string? LocalPath { get; set; }
    public string? JarEntryPath { get; set; }

    public string Subtitle => string.IsNullOrWhiteSpace(ServerIp)
        ? (string.IsNullOrWhiteSpace(Updated) ? FileName : Updated)
        : (string.IsNullOrWhiteSpace(Updated) ? ServerIp : $"{ServerIp}  ·  {Updated}");
}

public sealed class ConfigService
{
    public List<ConfigItem> LoadAll(LauncherSettings settings)
    {
        var items = new List<ConfigItem>();
        var seenFiles = new HashSet<string>(StringComparer.OrdinalIgnoreCase);

        // 1. Local configs in <GameDir>\Rise\configs\*.json
        string localDir = Path.Combine(settings.GameDir, "Rise", "configs");
        if (Directory.Exists(localDir))
        {
            foreach (string file in Directory.GetFiles(localDir, "*.json").OrderBy(f => f, StringComparer.OrdinalIgnoreCase))
            {
                string fname = Path.GetFileName(file);
                if (fname.Equals("latest.json", StringComparison.OrdinalIgnoreCase) ||
                    fname.Equals("index.json", StringComparison.OrdinalIgnoreCase))
                    continue;

                var info = new FileInfo(file);
                items.Add(new ConfigItem
                {
                    Name = Path.GetFileNameWithoutExtension(fname),
                    FileName = fname,
                    Updated = info.LastWriteTime.ToString("yyyy-MM-dd HH:mm"),
                    IsBuiltin = false,
                    LocalPath = file
                });
                seenFiles.Add(fname);
            }
        }

        // 2. Bundled CAS configs inside libs\Rise-1.8.9.jar
        if (File.Exists(settings.BootJarPath))
        {
            try
            {
                using var zip = ZipFile.OpenRead(settings.BootJarPath);
                var catalogEntry = zip.GetEntry("cas-configs/catalog.json");
                if (catalogEntry != null)
                {
                    using var sr = new StreamReader(catalogEntry.Open(), Encoding.UTF8);
                    using var doc = JsonDocument.Parse(sr.ReadToEnd());
                    if (doc.RootElement.TryGetProperty("configs", out var arr) && arr.ValueKind == JsonValueKind.Array)
                    {
                        foreach (var el in arr.EnumerateArray())
                        {
                            string name = el.TryGetProperty("name", out var n) ? n.GetString() ?? "" : "";
                            string file = el.TryGetProperty("file", out var f) ? f.GetString() ?? "" : "";
                            string ip = el.TryGetProperty("ip", out var i) ? i.GetString() ?? "" : "";
                            string upd = el.TryGetProperty("updated", out var u) ? u.GetString() ?? "" : "";
                            bool feat = el.TryGetProperty("featured", out var fe) && fe.ValueKind == JsonValueKind.True;

                            if (string.IsNullOrWhiteSpace(file)) continue;
                            string entryPath = "cas-configs/" + file;
                            if (zip.GetEntry(entryPath) == null) continue;

                            // Avoid duplicate if same file already exported locally, upgrade metadata instead
                            var existing = items.FirstOrDefault(x => x.FileName.Equals(file, StringComparison.OrdinalIgnoreCase));
                            if (existing != null)
                            {
                                existing.Name = string.IsNullOrWhiteSpace(name) ? existing.Name : name;
                                existing.ServerIp = ip;
                                existing.IsFeatured = feat;
                                existing.IsBuiltin = true;
                                existing.JarEntryPath = entryPath;
                                if (!string.IsNullOrWhiteSpace(upd)) existing.Updated = upd;
                            }
                            else
                            {
                                items.Add(new ConfigItem
                                {
                                    Name = string.IsNullOrWhiteSpace(name) ? Path.GetFileNameWithoutExtension(file) : name,
                                    FileName = file,
                                    ServerIp = ip,
                                    Updated = upd,
                                    IsFeatured = feat,
                                    IsBuiltin = true,
                                    JarEntryPath = entryPath
                                });
                            }
                        }
                    }
                }
            }
            catch
            {
                // Non-fatal if jar cannot be read
            }
        }

        string active = (settings.ActiveConfigName ?? "").Trim();
        if (!string.IsNullOrEmpty(active))
        {
            foreach (var item in items)
            {
                item.IsActive = item.Name.Equals(active, StringComparison.OrdinalIgnoreCase)
                    || Path.GetFileNameWithoutExtension(item.FileName).Equals(active, StringComparison.OrdinalIgnoreCase);
            }
        }

        return items
            .OrderByDescending(c => c.IsActive)
            .ThenByDescending(c => c.IsFeatured)
            .ThenBy(c => c.IsBuiltin)
            .ThenBy(c => c.Name, StringComparer.OrdinalIgnoreCase)
            .ToList();
    }

    public void ApplyConfig(LauncherSettings settings, ConfigItem item)
    {
        string configDir = Path.Combine(settings.GameDir, "Rise", "configs");
        Directory.CreateDirectory(configDir);
        string latestPath = Path.Combine(configDir, "latest.json");

        string content;
        if (!string.IsNullOrEmpty(item.LocalPath) && File.Exists(item.LocalPath))
        {
            content = File.ReadAllText(item.LocalPath, Encoding.UTF8);
        }
        else if (!string.IsNullOrEmpty(item.JarEntryPath) && File.Exists(settings.BootJarPath))
        {
            using var zip = ZipFile.OpenRead(settings.BootJarPath);
            var entry = zip.GetEntry(item.JarEntryPath)
                ?? throw new FileNotFoundException("Bundled config not found: " + item.JarEntryPath);
            using var sr = new StreamReader(entry.Open(), Encoding.UTF8);
            content = sr.ReadToEnd();
        }
        else
        {
            throw new FileNotFoundException("Config source not found.");
        }

        // Auto-backup existing latest.json before overwriting
        if (File.Exists(latestPath))
        {
            string backupPath = Path.Combine(configDir, "latest-backup.json");
            File.Copy(latestPath, backupPath, overwrite: true);
        }

        File.WriteAllText(latestPath, content, new UTF8Encoding(false));
        settings.ActiveConfigName = item.Name;
        settings.Save();
    }

    public string BackupActiveConfig(LauncherSettings settings)
    {
        string configDir = Path.Combine(settings.GameDir, "Rise", "configs");
        string latestPath = Path.Combine(configDir, "latest.json");
        if (!File.Exists(latestPath))
            throw new FileNotFoundException("latest.json does not exist yet.");

        string name = $"backup-{DateTime.Now:yyyyMMdd-HHmmss}.json";
        string dest = Path.Combine(configDir, name);
        File.Copy(latestPath, dest, overwrite: true);
        return name;
    }
}
