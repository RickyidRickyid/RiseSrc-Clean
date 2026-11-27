using System.ComponentModel;

namespace RiseLauncher.Services;

public sealed class I18n : INotifyPropertyChanged
{
    public static I18n Instance { get; } = new();

    private string _lang = "zh";
    public string Language
    {
        get => _lang;
        set
        {
            string norm = value == "en" ? "en" : "zh";
            if (_lang == norm) return;
            _lang = norm;
            PropertyChanged?.Invoke(this, new PropertyChangedEventArgs(nameof(Language)));
            PropertyChanged?.Invoke(this, new PropertyChangedEventArgs(nameof(LangToggleLabel)));
            PropertyChanged?.Invoke(this, new PropertyChangedEventArgs("Item[]"));
        }
    }

    public string LangToggleLabel => _lang == "zh" ? "EN" : "中文";

    public event PropertyChangedEventHandler? PropertyChanged;

    public string this[string key] => Get(key);

    public string Get(string key)
    {
        var dict = _lang == "zh" ? Zh : En;
        if (dict.TryGetValue(key, out string? v)) return v;
        if (En.TryGetValue(key, out string? fallback)) return fallback;
        return key;
    }

    public void Toggle() => Language = _lang == "zh" ? "en" : "zh";

    private static readonly Dictionary<string, string> Zh = new()
    {
        ["AppTitle"] = "Rise 启动器",
        ["NavPlay"] = "启动",
        ["NavConfigs"] = "配置库",
        ["NavLogs"] = "日志",
        ["NavSettings"] = "设置",
        ["HeroSubtitle"] = "OptiFine HD U L5  ·  ViaVersion  ·  Native Mod Suite",
        ["StatusStarting"] = "正在启动客户端...",
        ["StatusRunning"] = "运行中",
        ["StatusFailed"] = "启动失败",
        ["PlayerName"] = "玩家昵称",
        ["PlayerNameInvalid"] = "昵称仅支持 1-16 位字母、数字或下划线",
        ["ActiveConfig"] = "当前配置",
        ["GameFolder"] = "游戏目录",
        ["ConfigFolder"] = "配置目录",
        ["LaunchRise"] = "启动 Rise",
        ["StartingRise"] = "启动中...",
        ["StopRise"] = "结束进程",
        ["ConfigsTitle"] = "配置库",
        ["ConfigsSubtitle"] = "内置 CAS 预设与本地配置，一键应用并自动备份原配置",
        ["SearchConfigs"] = "搜索配置或服务器 IP...",
        ["FilterAll"] = "全部",
        ["FilterBuiltin"] = "内置",
        ["FilterLocal"] = "本地",
        ["BackupCurrent"] = "备份当前",
        ["Refresh"] = "刷新",
        ["TagBuiltin"] = "内置",
        ["TagLocal"] = "本地",
        ["TagFeatured"] = "推荐",
        ["TagActive"] = "当前",
        ["ApplyConfig"] = "应用",
        ["AppliedBtn"] = "已激活",
        ["AppliedToast"] = "已应用配置：",
        ["BackupToast"] = "已备份至：",
        ["NoConfigsFound"] = "没有匹配的配置",
        ["LogsTitle"] = "实时日志",
        ["LogsSubtitle"] = "直写磁盘文件，仅在查看此页时按需增量加载最近 600 行，零后台性能干扰",
        ["SearchLogs"] = "过滤日志关键词...",
        ["OnlyErrors"] = "仅警告/错误",
        ["AutoScroll"] = "自动滚动",
        ["CopyLogs"] = "复制",
        ["ClearLogs"] = "清空",
        ["OpenLogFile"] = "打开文件",
        ["CopiedToast"] = "已复制到剪贴板",
        ["SettingsTitle"] = "高级设置",
        ["SettingsSubtitle"] = "内存、GC 调优、输入与启动后行为配置",
        ["SecPerformance"] = "性能与启动行为",
        ["MemoryAlloc"] = "内存分配 (推荐 4 GB)",
        ["Resolution"] = "窗口分辨率",
        ["RawMouse"] = "原生鼠标输入 (Raw Input)",
        ["RawMouseDesc"] = "绕过系统鼠标加速，提供精准相对位移",
        ["G1Gc"] = "G1GC 低卡顿优化",
        ["G1GcDesc"] = "启用 32M Region、禁用显式 Full GC 并开放 Netty 直接内存",
        ["PostLaunchLabel"] = "启动后行为",
        ["PostLaunchKeep"] = "保持打开",
        ["PostLaunchMinimize"] = "就绪后最小化",
        ["PostLaunchClose"] = "启动后自动关闭",
        ["PostLaunchDesc"] = "选择「自动关闭」可确保游戏运行期间零后台进程与零渲染干扰",
        ["SecPaths"] = "运行环境与路径",
        ["JavaPathLabel"] = "Java 21+ (javaw.exe)",
        ["GameDirLabel"] = "游戏目录 (--gameDir)",
        ["AssetsDirLabel"] = "资源目录 (--assetsDir)",
        ["NativesDirLabel"] = "原生库目录 (natives)",
        ["ExtraJvmLabel"] = "附加 JVM 参数",
        ["CustomResLabel"] = "自定义宽高 (px)",
        ["Browse"] = "浏览",
        ["AutoDetect"] = "自动探测",
        ["SaveSettings"] = "保存设置",
        ["SavedToast"] = "设置已保存",
        ["DetectedToast"] = "已自动探测环境路径",
        ["BuiltJarLabel"] = "客户端构建包",
        ["Found"] = "READY",
        ["Missing"] = "MISSING",
        ["Close"] = "关闭",
        ["Minimize"] = "最小化"
    };

    private static readonly Dictionary<string, string> En = new()
    {
        ["AppTitle"] = "Rise Launcher",
        ["NavPlay"] = "Play",
        ["NavConfigs"] = "Configs",
        ["NavLogs"] = "Logs",
        ["NavSettings"] = "Settings",
        ["HeroSubtitle"] = "OptiFine HD U L5  ·  ViaVersion  ·  Native Mod Suite",
        ["StatusStarting"] = "STARTING...",
        ["StatusRunning"] = "RUNNING",
        ["StatusFailed"] = "LAUNCH FAILED",
        ["PlayerName"] = "PLAYER",
        ["PlayerNameInvalid"] = "Use 1-16 letters, numbers, or underscores",
        ["ActiveConfig"] = "CONFIG",
        ["GameFolder"] = "Game Folder",
        ["ConfigFolder"] = "Configs",
        ["LaunchRise"] = "Launch Rise",
        ["StartingRise"] = "Starting...",
        ["StopRise"] = "Stop Client",
        ["ConfigsTitle"] = "Configs",
        ["ConfigsSubtitle"] = "Bundled CAS presets & local profiles — applies cleanly with automatic backup",
        ["SearchConfigs"] = "Search configs or server IP...",
        ["FilterAll"] = "All",
        ["FilterBuiltin"] = "Bundled",
        ["FilterLocal"] = "Local",
        ["BackupCurrent"] = "Backup Active",
        ["Refresh"] = "Refresh",
        ["TagBuiltin"] = "Bundled",
        ["TagLocal"] = "Local",
        ["TagFeatured"] = "Featured",
        ["TagActive"] = "ACTIVE",
        ["ApplyConfig"] = "Apply",
        ["AppliedBtn"] = "Active",
        ["AppliedToast"] = "Applied: ",
        ["BackupToast"] = "Backed up to: ",
        ["NoConfigsFound"] = "No matching configs",
        ["LogsTitle"] = "Logs",
        ["LogsSubtitle"] = "Direct-to-disk output — lazy-tailed only while this tab is visible (last 600 lines)",
        ["SearchLogs"] = "Filter logs...",
        ["OnlyErrors"] = "Warn / Error",
        ["AutoScroll"] = "Auto-scroll",
        ["CopyLogs"] = "Copy",
        ["ClearLogs"] = "Clear",
        ["OpenLogFile"] = "Open File",
        ["CopiedToast"] = "Copied to clipboard",
        ["SettingsTitle"] = "Settings",
        ["SettingsSubtitle"] = "Memory, G1GC tuning, input, post-launch behavior, and runtime paths",
        ["SecPerformance"] = "PERFORMANCE & LAUNCH",
        ["MemoryAlloc"] = "Memory Allocation (4 GB recommended)",
        ["Resolution"] = "Window Resolution",
        ["RawMouse"] = "Raw Mouse Input",
        ["RawMouseDesc"] = "Direct Windows raw relative mouse motion",
        ["G1Gc"] = "G1GC Low-Stutter Tuning",
        ["G1GcDesc"] = "32M regions, DisableExplicitGC, and Java 21 Netty direct buffer access",
        ["PostLaunchLabel"] = "After Launch",
        ["PostLaunchKeep"] = "Keep Open",
        ["PostLaunchMinimize"] = "Minimize",
        ["PostLaunchClose"] = "Close Launcher",
        ["PostLaunchDesc"] = "Closing the launcher leaves zero background overhead while playing",
        ["SecPaths"] = "RUNTIME & PATHS",
        ["JavaPathLabel"] = "Java 21+ (javaw.exe)",
        ["GameDirLabel"] = "Game Directory (--gameDir)",
        ["AssetsDirLabel"] = "Assets Directory (--assetsDir)",
        ["NativesDirLabel"] = "Natives Directory",
        ["ExtraJvmLabel"] = "Extra JVM Arguments",
        ["CustomResLabel"] = "Custom Size (px)",
        ["Browse"] = "Browse",
        ["AutoDetect"] = "Auto-Detect",
        ["SaveSettings"] = "Save Settings",
        ["SavedToast"] = "Settings saved",
        ["DetectedToast"] = "Runtime paths detected",
        ["BuiltJarLabel"] = "Client Build Artifact",
        ["Found"] = "READY",
        ["Missing"] = "MISSING",
        ["Close"] = "Close",
        ["Minimize"] = "Minimize"
    };
}
