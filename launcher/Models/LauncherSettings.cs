using System.IO;
using System.Text.Json;
using System.Text.Json.Serialization;

namespace RiseLauncher.Models;

public sealed class LauncherSettings
{
    public string Username { get; set; } = "DevPlayer";
    /// <summary>"offline" or "microsoft"</summary>
    public string AccountMode { get; set; } = "offline";
    public string MsUsername { get; set; } = "";
    public string MsUuid { get; set; } = "";
    public string MsAccessToken { get; set; } = "";
    public string MsRefreshToken { get; set; } = "";
    public DateTime MsTokenExpiresAtUtc { get; set; } = DateTime.MinValue;
    public int MemoryMb { get; set; } = 4096;
    public bool RawMouse { get; set; } = true;
    public bool UseG1Gc { get; set; } = true;
    /// <summary>"keep", "minimize", or "close"</summary>
    public string PostLaunchAction { get; set; } = "minimize";
    /// <summary>"smoked", "acrylic", "mica", or "none"</summary>
    public string BackdropMode { get; set; } = "smoked";
    /// <summary>Glass tint opacity percentage (30..90) for smoked/frosted modes</summary>
    public int GlassOpacity { get; set; } = 58;
    public string Language { get; set; } = "zh";
    public string ActiveConfigName { get; set; } = "Saved profile";
    public string GameDir { get; set; } = "";
    public string JavaPath { get; set; } = "";
    public string AssetsDir { get; set; } = "";
    public string NativesDir { get; set; } = "";
    public int WindowWidth { get; set; } = 1100;
    public int WindowHeight { get; set; } = 700;
    public string ExtraJvmArgs { get; set; } = "";

    [JsonIgnore]
    public string ProjectRoot { get; set; } = "";

    [JsonIgnore]
    public string BuiltJarPath => Path.Combine(ProjectRoot, "dist", "Rise-1.8.9-built.jar");

    [JsonIgnore]
    public string BootJarPath => Path.Combine(ProjectRoot, "libs", "Rise-1.8.9.jar");

    [JsonIgnore]
    public string LibrariesJarPath => Path.Combine(ProjectRoot, "libs", "libraries-1.0.jar");

    private static readonly JsonSerializerOptions JsonOpts = new()
    {
        WriteIndented = true,
        PropertyNameCaseInsensitive = true
    };

    public static string FindProjectRoot()
    {
        string? cur = AppContext.BaseDirectory;
        for (int i = 0; i < 6 && !string.IsNullOrEmpty(cur); i++)
        {
            if (File.Exists(Path.Combine(cur, "dist", "Rise-1.8.9-built.jar")) ||
                File.Exists(Path.Combine(cur, "libs", "Rise-1.8.9.jar")))
            {
                return cur;
            }
            cur = Directory.GetParent(cur)?.FullName;
        }
        const string fallback = @"D:\Download\RiseSrc-Clean";
        if (Directory.Exists(fallback)) return fallback;
        return AppContext.BaseDirectory.TrimEnd(Path.DirectorySeparatorChar);
    }

    public static string SettingsFilePath(string projectRoot) =>
        Path.Combine(projectRoot, "launcher-settings.json");

    public static LauncherSettings Load()
    {
        string root = FindProjectRoot();
        string path = SettingsFilePath(root);
        LauncherSettings s = new();
        if (File.Exists(path))
        {
            try
            {
                string json = File.ReadAllText(path);
                var parsed = JsonSerializer.Deserialize<LauncherSettings>(json, JsonOpts);
                if (parsed != null) s = parsed;
            }
            catch
            {
                // Ignore malformed file and use defaults
            }
        }
        s.ProjectRoot = root;
        s.AutoDetectMissingPaths(force: false);
        return s;
    }

    public void Save()
    {
        if (string.IsNullOrWhiteSpace(ProjectRoot)) ProjectRoot = FindProjectRoot();
        string path = SettingsFilePath(ProjectRoot);
        Directory.CreateDirectory(Path.GetDirectoryName(path)!);
        File.WriteAllText(path, JsonSerializer.Serialize(this, JsonOpts));
    }

    public void AutoDetectMissingPaths(bool force)
    {
        if (string.IsNullOrWhiteSpace(ProjectRoot)) ProjectRoot = FindProjectRoot();

        string? detectedRuntime = DetectRuntimeDir();

        if (force || string.IsNullOrWhiteSpace(JavaPath) || !File.Exists(JavaPath))
        {
            string? javaw = detectedRuntime != null
                ? Path.Combine(detectedRuntime, "java", "bin", "javaw.exe")
                : null;
            if (javaw != null && File.Exists(javaw))
            {
                JavaPath = javaw;
            }
            else if (File.Exists(@"C:\MCLDownload\ext\jre-v64-220420\jdk22\bin\javaw.exe"))
            {
                JavaPath = @"C:\MCLDownload\ext\jre-v64-220420\jdk22\bin\javaw.exe";
            }
        }

        if (force || string.IsNullOrWhiteSpace(NativesDir) || !Directory.Exists(NativesDir))
        {
            string? nat = detectedRuntime != null ? Path.Combine(detectedRuntime, "natives") : null;
            if (nat != null && Directory.Exists(nat)) NativesDir = nat;
        }

        if (force || string.IsNullOrWhiteSpace(AssetsDir) || !Directory.Exists(AssetsDir))
        {
            string[] candidates =
            {
                @"D:\Download\RiseData\game\assets",
                Path.Combine(ProjectRoot, "runtime", "assets"),
                Path.Combine(Environment.GetFolderPath(Environment.SpecialFolder.ApplicationData), ".minecraft", "assets")
            };
            foreach (string c in candidates)
            {
                if (File.Exists(Path.Combine(c, "indexes", "1.8.json")))
                {
                    AssetsDir = c;
                    break;
                }
            }
        }

        if (force || string.IsNullOrWhiteSpace(GameDir))
        {
            GameDir = Directory.Exists(@"D:\Download\RiseTestGame")
                ? @"D:\Download\RiseTestGame"
                : Path.Combine(ProjectRoot, "game");
        }

        if (MemoryMb < 1024 || MemoryMb > 32768) MemoryMb = 4096;
        if (WindowWidth < 640) WindowWidth = 1100;
        if (WindowHeight < 480) WindowHeight = 700;
        if (Language != "zh" && Language != "en") Language = "zh";
        if (PostLaunchAction != "keep" && PostLaunchAction != "minimize" && PostLaunchAction != "close")
            PostLaunchAction = "minimize";
        if (BackdropMode != "smoked" && BackdropMode != "acrylic" && BackdropMode != "mica" && BackdropMode != "none")
            BackdropMode = "smoked";
        if (GlassOpacity < 30 || GlassOpacity > 90)
            GlassOpacity = 58;
        if (AccountMode != "offline" && AccountMode != "microsoft")
            AccountMode = "offline";
    }

    private string? DetectRuntimeDir()
    {
        string local = Path.Combine(ProjectRoot, "runtime");
        if (File.Exists(Path.Combine(local, "java", "bin", "javaw.exe"))) return local;

        const string riseRuntimeRoot = @"D:\Download\RiseData\.runtime";
        if (Directory.Exists(riseRuntimeRoot))
        {
            foreach (string sub in Directory.GetDirectories(riseRuntimeRoot))
            {
                string rt = Path.Combine(sub, "runtime");
                if (File.Exists(Path.Combine(rt, "java", "bin", "javaw.exe")))
                    return rt;
            }
        }
        return null;
    }
}
