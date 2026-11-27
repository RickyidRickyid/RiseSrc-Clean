using System.Collections;
using System.Diagnostics;
using System.IO;
using System.Runtime.InteropServices;
using System.Text;
using System.Text.RegularExpressions;
using RiseLauncher.Models;

namespace RiseLauncher.Services;

public enum LogLevel
{
    Info,
    System,
    Warn,
    Error
}

public sealed record LogEntry(string Timestamp, string Text, LogLevel Level);

/// <summary>
/// Launches javaw.exe via Win32 CreateProcessW with stdout/stderr redirected directly
/// to an OS file handle (zero pipes, zero background reader threads, safe for detached
/// execution even after the launcher exits).
/// </summary>
public sealed class GameLaunchService
{
    private Process? _process;
    private readonly object _lock = new();
    private long _logReadOffset;
    private bool _readyNotified;

    public bool IsRunning => _process is { HasExited: false };
    public int? ProcessId => IsRunning ? _process?.Id : null;
    public string? LatestLogPath { get; private set; }

    public event Action? ClientReady;
    public event Action<int>? ProcessExited;

    public static bool IsValidUsername(string name) =>
        !string.IsNullOrWhiteSpace(name) && Regex.IsMatch(name.Trim(), "^[A-Za-z0-9_]{1,16}$");

    public void Start(LauncherSettings settings)
    {
        lock (_lock)
        {
            if (IsRunning) throw new InvalidOperationException("Client is already running.");
        }

        bool isMsa = settings.AccountMode == "microsoft"
            && !string.IsNullOrWhiteSpace(settings.MsUsername)
            && !string.IsNullOrWhiteSpace(settings.MsUuid)
            && !string.IsNullOrWhiteSpace(settings.MsAccessToken);

        string username = isMsa ? settings.MsUsername.Trim() : settings.Username.Trim();
        if (!IsValidUsername(username))
            throw new ArgumentException("Username must be 1-16 letters, numbers, or underscores.");

        RequireFile(settings.JavaPath, "Java executable");
        RequireFile(settings.BuiltJarPath, "Built client JAR (dist\\Rise-1.8.9-built.jar)");
        RequireFile(settings.BootJarPath, "Bootstrap JAR (libs\\Rise-1.8.9.jar)");
        RequireFile(settings.LibrariesJarPath, "Libraries JAR (libs\\libraries-1.0.jar)");
        RequireFile(Path.Combine(settings.AssetsDir, "indexes", "1.8.json"), "Minecraft 1.8 assets index");
        RequireFile(Path.Combine(settings.NativesDir, "lwjgl64.dll"), "LWJGL native library");

        Directory.CreateDirectory(settings.GameDir);
        string logDir = Path.Combine(settings.GameDir, "logs");
        Directory.CreateDirectory(logDir);

        string logFile = Path.Combine(logDir, $"client-{DateTime.Now:yyyyMMdd-HHmmss}.log");
        LatestLogPath = logFile;
        _logReadOffset = 0;
        _readyNotified = false;

        string classpath = string.Join(";", settings.BuiltJarPath, settings.BootJarPath, settings.LibrariesJarPath);
        int xmsMb = Math.Clamp(settings.MemoryMb / 2, 1024, 2048);

        var args = new List<string>
        {
            $"-Xms{xmsMb}M",
            $"-Xmx{settings.MemoryMb}M"
        };

        if (settings.UseG1Gc)
        {
            args.Add("-XX:+UseG1GC");
            args.Add("-XX:+UnlockExperimentalVMOptions");
            args.Add("-XX:G1NewSizePercent=20");
            args.Add("-XX:G1ReservePercent=20");
            args.Add("-XX:MaxGCPauseMillis=50");
            args.Add("-XX:G1HeapRegionSize=32M");
            args.Add("-XX:+DisableExplicitGC");
            args.Add("-XX:+ParallelRefProcEnabled");
        }

        args.Add("--enable-native-access=ALL-UNNAMED");
        args.Add("-Dfile.encoding=UTF-8");
        args.Add("-Dstdout.encoding=UTF-8");
        args.Add("-Dstderr.encoding=UTF-8");
        args.Add("-Dsun.stdout.encoding=UTF-8");
        args.Add("-Dsun.stderr.encoding=UTF-8");
        args.Add("--add-opens=java.base/java.nio=ALL-UNNAMED");
        args.Add("--add-opens=java.base/sun.nio.ch=ALL-UNNAMED");
        args.Add("-Dio.netty.tryReflectionSetAccessible=true");
        args.Add($"-Drise.offline.username={username}");
        args.Add($"-Drise.rawMouse={settings.RawMouse.ToString().ToLowerInvariant()}");
        args.Add($"-Djava.library.path={settings.NativesDir}");

        if (!string.IsNullOrWhiteSpace(settings.ExtraJvmArgs))
        {
            foreach (string token in SplitArgs(settings.ExtraJvmArgs))
                args.Add(token);
        }

        args.Add("-cp");
        args.Add(classpath);
        args.Add("RiseBootstrap");
        args.Add("--username");
        args.Add(username);
        if (isMsa)
        {
            args.Add("--uuid");
            args.Add(settings.MsUuid.Trim());
            args.Add("--accessToken");
            args.Add(settings.MsAccessToken.Trim());
            args.Add("--userType");
            args.Add("msa");
        }
        args.Add("--gameDir");
        args.Add(settings.GameDir);
        args.Add("--assetsDir");
        args.Add(settings.AssetsDir);
        args.Add("--assetIndex");
        args.Add("1.8");
        args.Add("--width");
        args.Add(settings.WindowWidth.ToString());
        args.Add("--height");
        args.Add(settings.WindowHeight.ToString());

        // Write header line before child inherits handle (never log accessToken!)
        string modeLabel = isMsa ? "Microsoft" : "Offline";
        File.WriteAllText(
            logFile,
            $"[Launcher] Launching Rise 1.8.9 as {username} ({modeLabel}, Xms={xmsMb}M Xmx={settings.MemoryMb}M G1GC={settings.UseG1Gc} RawMouse={settings.RawMouse}){Environment.NewLine}",
            new UTF8Encoding(false));

        int pid = SpawnWithFileRedirect(settings.JavaPath, args, settings.GameDir, settings.NativesDir, logFile);

        try
        {
            var proc = Process.GetProcessById(pid);
            proc.EnableRaisingEvents = true;
            proc.Exited += (_, _) =>
            {
                int code = 0;
                try { code = proc.ExitCode; } catch { }
                lock (_lock)
                {
                    _process = null;
                }
                ProcessExited?.Invoke(code);
            };
            lock (_lock)
            {
                _process = proc;
            }
        }
        catch
        {
            // Process exited almost immediately
            ProcessExited?.Invoke(-1);
        }
    }

    public void Stop()
    {
        Process? p;
        lock (_lock) { p = _process; }
        if (p != null && !p.HasExited)
        {
            try { p.Kill(entireProcessTree: true); } catch { }
        }
    }

    /// <summary>
    /// Incrementally reads newly appended log lines from disk without locking or pipes.
    /// Safe to call only when startup detection is active or the Logs tab is visible.
    /// </summary>
    public List<LogEntry> PollNewLogLines(int maxBytes = 131072)
    {
        var result = new List<LogEntry>();
        string? path = LatestLogPath;
        if (string.IsNullOrEmpty(path) || !File.Exists(path)) return result;

        try
        {
            using var fs = new FileStream(path, FileMode.Open, FileAccess.Read, FileShare.ReadWrite);
            if (fs.Length <= _logReadOffset) return result;

            fs.Seek(_logReadOffset, SeekOrigin.Begin);
            int toRead = (int)Math.Min(maxBytes, fs.Length - _logReadOffset);
            byte[] buf = new byte[toRead];
            int read = fs.Read(buf, 0, toRead);
            if (read <= 0) return result;

            // Only advance up to the last newline so we never split a partial line mid-write
            int lastLf = Array.LastIndexOf(buf, (byte)'\n', read - 1);
            if (lastLf < 0)
            {
                if (IsRunning) return result; // Wait for newline while running
                lastLf = read - 1;
            }

            int consume = lastLf + 1;
            _logReadOffset += consume;

            string chunk = Encoding.UTF8.GetString(buf, 0, consume);
            string ts = DateTime.Now.ToString("HH:mm:ss");
            foreach (string raw in chunk.Split('\n'))
            {
                string line = raw.TrimEnd('\r');
                if (line.Length == 0) continue;
                result.Add(new LogEntry(ts, line, Classify(line)));

                if (!_readyNotified && line.Contains("[Launcher] Client ready.", StringComparison.Ordinal))
                {
                    _readyNotified = true;
                    ClientReady?.Invoke();
                }
            }
        }
        catch
        {
            // Ignore transient file access issues
        }
        return result;
    }

    /// <summary>
    /// Lightweight check used during startup when Logs tab is hidden, just to detect Client ready.
    /// </summary>
    public bool HasReadyNotified => _readyNotified;

    private static LogLevel Classify(string line)
    {
        if (line.StartsWith("[Launcher]", StringComparison.Ordinal) ||
            line.StartsWith("[Rise]", StringComparison.Ordinal) ||
            line.StartsWith("[Config]", StringComparison.Ordinal) ||
            line.StartsWith("[RawMouse]", StringComparison.Ordinal) ||
            line.StartsWith("[Native]", StringComparison.Ordinal))
            return LogLevel.System;

        if (line.Contains("ERROR", StringComparison.OrdinalIgnoreCase) ||
            line.Contains("Exception", StringComparison.Ordinal) ||
            line.Contains("FATAL", StringComparison.OrdinalIgnoreCase))
            return LogLevel.Error;

        if (line.Contains("WARN", StringComparison.OrdinalIgnoreCase))
            return LogLevel.Warn;

        return LogLevel.Info;
    }

    private static void RequireFile(string path, string label)
    {
        if (string.IsNullOrWhiteSpace(path) || !File.Exists(path))
            throw new FileNotFoundException($"{label} not found: {path}");
    }

    private static IEnumerable<string> SplitArgs(string input)
    {
        var matches = Regex.Matches(input, @"[\""].+?[\""]|[^ ]+");
        foreach (Match m in matches)
            yield return m.Value.Trim('"');
    }

    // ==================== WIN32 DIRECT FILE-HANDLE PROCESS SPAWN ====================

    private static int SpawnWithFileRedirect(string exePath, IReadOnlyList<string> args, string workingDir, string nativesDir, string logFile)
    {
        var sa = new SECURITY_ATTRIBUTES
        {
            nLength = Marshal.SizeOf<SECURITY_ATTRIBUTES>(),
            lpSecurityDescriptor = IntPtr.Zero,
            bInheritHandle = true
        };

        IntPtr hLog = CreateFileW(
            logFile,
            FILE_APPEND_DATA,
            FILE_SHARE_READ | FILE_SHARE_WRITE,
            ref sa,
            OPEN_ALWAYS,
            FILE_ATTRIBUTE_NORMAL,
            IntPtr.Zero);

        if (hLog == INVALID_HANDLE_VALUE)
            throw new IOException($"Unable to open log file (Win32 {Marshal.GetLastWin32Error()}): {logFile}");

        try
        {
            var si = new STARTUPINFO
            {
                cb = Marshal.SizeOf<STARTUPINFO>(),
                dwFlags = STARTF_USESTDHANDLES,
                hStdInput = IntPtr.Zero,
                hStdOutput = hLog,
                hStdError = hLog
            };

            string cmdLine = BuildCommandLine(exePath, args);
            string envBlock = BuildEnvironmentBlock(nativesDir, Path.GetDirectoryName(exePath) ?? "");

            IntPtr envPtr = Marshal.StringToHGlobalUni(envBlock);
            try
            {
                bool ok = CreateProcessW(
                    exePath,
                    new StringBuilder(cmdLine),
                    IntPtr.Zero,
                    IntPtr.Zero,
                    bInheritHandles: true,
                    CREATE_NO_WINDOW | CREATE_UNICODE_ENVIRONMENT,
                    envPtr,
                    workingDir,
                    ref si,
                    out PROCESS_INFORMATION pi);

                if (!ok)
                    throw new IOException($"CreateProcessW failed (Win32 {Marshal.GetLastWin32Error()}).");

                int pid = (int)pi.dwProcessId;
                CloseHandle(pi.hThread);
                CloseHandle(pi.hProcess);
                return pid;
            }
            finally
            {
                Marshal.FreeHGlobal(envPtr);
            }
        }
        finally
        {
            // Child owns its inherited handle; parent closes immediately so launcher can exit anytime
            CloseHandle(hLog);
        }
    }

    private static string BuildCommandLine(string exePath, IReadOnlyList<string> args)
    {
        var sb = new StringBuilder();
        sb.Append(QuoteWinArg(exePath));
        foreach (string a in args)
        {
            sb.Append(' ');
            sb.Append(QuoteWinArg(a));
        }
        return sb.ToString();
    }

    private static string QuoteWinArg(string arg)
    {
        if (arg.Length == 0) return "\"\"";
        if (!arg.Any(c => char.IsWhiteSpace(c) || c == '"')) return arg;
        var sb = new StringBuilder();
        sb.Append('"');
        int backslashes = 0;
        foreach (char c in arg)
        {
            if (c == '\\')
            {
                backslashes++;
            }
            else if (c == '"')
            {
                sb.Append('\\', backslashes * 2 + 1);
                sb.Append('"');
                backslashes = 0;
            }
            else
            {
                if (backslashes > 0) { sb.Append('\\', backslashes); backslashes = 0; }
                sb.Append(c);
            }
        }
        if (backslashes > 0) sb.Append('\\', backslashes * 2);
        sb.Append('"');
        return sb.ToString();
    }

    private static string BuildEnvironmentBlock(string nativesDir, string javaBin)
    {
        var dict = new SortedDictionary<string, string>(StringComparer.OrdinalIgnoreCase);
        foreach (DictionaryEntry de in Environment.GetEnvironmentVariables())
        {
            string? k = de.Key?.ToString();
            string? v = de.Value?.ToString();
            if (!string.IsNullOrEmpty(k) && v != null) dict[k] = v;
        }
        string existingPath = dict.TryGetValue("PATH", out string? p) ? p : "";
        dict["PATH"] = $"{nativesDir};{javaBin};{existingPath}";

        var sb = new StringBuilder();
        foreach (var kv in dict)
        {
            sb.Append(kv.Key).Append('=').Append(kv.Value).Append('\0');
        }
        sb.Append('\0');
        return sb.ToString();
    }

    private static readonly IntPtr INVALID_HANDLE_VALUE = new(-1);
    private const uint FILE_APPEND_DATA = 0x0004;
    private const uint FILE_SHARE_READ = 0x00000001;
    private const uint FILE_SHARE_WRITE = 0x00000002;
    private const uint OPEN_ALWAYS = 4;
    private const uint FILE_ATTRIBUTE_NORMAL = 0x80;
    private const uint STARTF_USESTDHANDLES = 0x00000100;
    private const uint CREATE_NO_WINDOW = 0x08000000;
    private const uint CREATE_UNICODE_ENVIRONMENT = 0x00000400;

    [StructLayout(LayoutKind.Sequential)]
    private struct SECURITY_ATTRIBUTES
    {
        public int nLength;
        public IntPtr lpSecurityDescriptor;
        [MarshalAs(UnmanagedType.Bool)] public bool bInheritHandle;
    }

    [StructLayout(LayoutKind.Sequential, CharSet = CharSet.Unicode)]
    private struct STARTUPINFO
    {
        public int cb;
        public string? lpReserved;
        public string? lpDesktop;
        public string? lpTitle;
        public uint dwX, dwY, dwXSize, dwYSize;
        public uint dwXCountChars, dwYCountChars, dwFillAttribute, dwFlags;
        public short wShowWindow, cbReserved2;
        public IntPtr lpReserved2, hStdInput, hStdOutput, hStdError;
    }

    [StructLayout(LayoutKind.Sequential)]
    private struct PROCESS_INFORMATION
    {
        public IntPtr hProcess;
        public IntPtr hThread;
        public uint dwProcessId;
        public uint dwThreadId;
    }

    [DllImport("kernel32.dll", CharSet = CharSet.Unicode, SetLastError = true)]
    private static extern IntPtr CreateFileW(
        string lpFileName, uint dwDesiredAccess, uint dwShareMode,
        ref SECURITY_ATTRIBUTES lpSecurityAttributes, uint dwCreationDisposition,
        uint dwFlagsAndAttributes, IntPtr hTemplateFile);

    [DllImport("kernel32.dll", CharSet = CharSet.Unicode, SetLastError = true)]
    [return: MarshalAs(UnmanagedType.Bool)]
    private static extern bool CreateProcessW(
        string? lpApplicationName, StringBuilder lpCommandLine,
        IntPtr lpProcessAttributes, IntPtr lpThreadAttributes,
        [MarshalAs(UnmanagedType.Bool)] bool bInheritHandles, uint dwCreationFlags,
        IntPtr lpEnvironment, string lpCurrentDirectory,
        ref STARTUPINFO lpStartupInfo, out PROCESS_INFORMATION lpProcessInformation);

    [DllImport("kernel32.dll", SetLastError = true)]
    [return: MarshalAs(UnmanagedType.Bool)]
    private static extern bool CloseHandle(IntPtr hObject);
}
