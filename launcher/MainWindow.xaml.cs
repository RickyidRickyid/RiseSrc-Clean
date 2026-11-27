using System.Collections.ObjectModel;
using System.Diagnostics;
using System.IO;
using System.Runtime.InteropServices;
using System.Text;
using System.Windows;
using System.Windows.Controls;
using System.Windows.Input;
using System.Windows.Interop;
using System.Windows.Media;
using System.Windows.Media.Imaging;
using System.Windows.Threading;
using Microsoft.Win32;
using RiseLauncher.Models;
using RiseLauncher.Services;

namespace RiseLauncher;

public partial class MainWindow : Window
{
    private readonly LauncherSettings _settings;
    private readonly ConfigService _configService = new();
    private readonly GameLaunchService _launchService = new();

    // Bounded ring buffer (600 lines max) — never grows unbounded
    private readonly Queue<LogEntry> _ringLogs = new(MaxUiLines + 32);
    private readonly ObservableCollection<LogEntry> _visibleLogs = new();
    private readonly DispatcherTimer _logPollTimer;
    private readonly DispatcherTimer _toastTimer;

    private List<ConfigItem> _allConfigs = new();
    private bool _initializing = true;
    private string _runtimeState = "idle"; // "idle" | "starting" | "running" | "failed"

    private const int MaxUiLines = 600;

    public MainWindow()
    {
        InitializeComponent();

        _settings = LauncherSettings.Load();
        I18n.Instance.Language = _settings.Language;

        LogListBox.ItemsSource = _visibleLogs;

        // 250ms lazy log tailer — strictly stopped when not actively needed!
        _logPollTimer = new DispatcherTimer(DispatcherPriority.Background)
        {
            Interval = TimeSpan.FromMilliseconds(250)
        };
        _logPollTimer.Tick += (_, _) => PollAndFlushLogs();

        _toastTimer = new DispatcherTimer { Interval = TimeSpan.FromSeconds(2.2) };
        _toastTimer.Tick += (_, _) =>
        {
            _toastTimer.Stop();
            ToastBanner.Visibility = Visibility.Collapsed;
        };

        _launchService.ClientReady += () => Dispatcher.BeginInvoke(OnClientReady);
        _launchService.ProcessExited += code => Dispatcher.BeginInvoke(() => OnClientExited(code));

        TryLoadCustomHeroBackground();
        PopulateUiFromSettings();
        RefreshConfigs();

        _initializing = false;
    }

    // Native Windows 11 DWM rounded corners (12px) + subtle charcoal border — zero AllowsTransparency overhead!
    protected override void OnSourceInitialized(EventArgs e)
    {
        base.OnSourceInitialized(e);
        try
        {
            IntPtr hwnd = new WindowInteropHelper(this).Handle;
            int pref = 2; // DWMWCP_ROUND
            DwmSetWindowAttribute(hwnd, 33, ref pref, sizeof(int));
            int borderColor = 0x00262629; // COLORREF BGR for #292626 neutral charcoal hairline
            DwmSetWindowAttribute(hwnd, 34, ref borderColor, sizeof(int));
        }
        catch { }
    }

    [DllImport("dwmapi.dll")]
    private static extern int DwmSetWindowAttribute(IntPtr hwnd, int attr, ref int attrValue, int attrSize);

    private void TryLoadCustomHeroBackground()
    {
        string[] dirs = { AppContext.BaseDirectory, _settings.ProjectRoot };
        string[] names = { "bg.png", "bg.jpg", "bg.jpeg", "bg.webp" };
        foreach (string dir in dirs.Distinct(StringComparer.OrdinalIgnoreCase))
        {
            if (string.IsNullOrWhiteSpace(dir)) continue;
            foreach (string name in names)
            {
                string path = Path.Combine(dir, name);
                if (File.Exists(path))
                {
                    try
                    {
                        var bmp = new BitmapImage();
                        bmp.BeginInit();
                        bmp.CacheOption = BitmapCacheOption.OnLoad;
                        bmp.UriSource = new Uri(path, UriKind.Absolute);
                        bmp.EndInit();
                        bmp.Freeze();
                        HeroBgImage.Source = bmp;
                        HeroBgImage.Visibility = Visibility.Visible;
                        HeroPatternLayer.Visibility = Visibility.Collapsed;
                        return;
                    }
                    catch { }
                }
            }
        }
    }

    private void PopulateUiFromSettings()
    {
        TxtUsername.Text = _settings.Username;
        SelectMemoryRadio(_settings.MemoryMb);
        SelectResolutionRadio(_settings.WindowWidth, _settings.WindowHeight);
        SelectPostLaunchRadio(_settings.PostLaunchAction);
        ChkRawMouse.IsChecked = _settings.RawMouse;
        ChkG1Gc.IsChecked = _settings.UseG1Gc;

        TxtActiveConfig.Text = string.IsNullOrWhiteSpace(_settings.ActiveConfigName)
            ? (File.Exists(Path.Combine(_settings.GameDir, "Rise", "configs", "latest.json")) ? "Saved profile" : "Hypixel 1.8")
            : _settings.ActiveConfigName;

        TxtGameDir.Text = _settings.GameDir;
        TxtJavaPath.Text = _settings.JavaPath;
        TxtAssetsDir.Text = _settings.AssetsDir;
        TxtNativesDir.Text = _settings.NativesDir;
        TxtWidth.Text = _settings.WindowWidth.ToString();
        TxtHeight.Text = _settings.WindowHeight.ToString();
        TxtExtraJvm.Text = _settings.ExtraJvmArgs;

        RefreshBuiltJarStatus();
    }

    private void RefreshBuiltJarStatus()
    {
        TxtBuiltJarPath.Text = _settings.BuiltJarPath;
        bool exists = File.Exists(_settings.BuiltJarPath);
        TxtBuiltJarState.Text = I18n.Instance[exists ? "Found" : "Missing"];
        TxtBuiltJarState.Foreground = new SolidColorBrush((Color)ColorConverter.ConvertFromString(exists ? "#D4D4D8" : "#EF4444"));
    }

    private void SelectMemoryRadio(int mb)
    {
        RadioButton[] btns = { Mem2G, Mem3G, Mem4G, Mem6G, Mem8G };
        RadioButton match = btns.FirstOrDefault(b => int.TryParse(b.Tag?.ToString(), out int v) && v == mb) ?? Mem4G;
        match.IsChecked = true;
    }

    private void SelectResolutionRadio(int w, int h)
    {
        string key = $"{w}x{h}";
        Res1100.IsChecked = key == "1100x700";
        Res1280.IsChecked = key == "1280x720";
        Res1600.IsChecked = key == "1600x900";
    }

    private void SelectPostLaunchRadio(string action)
    {
        PostKeep.IsChecked = action == "keep";
        PostMinimize.IsChecked = action == "minimize";
        PostClose.IsChecked = action == "close";
    }

    // ==================== LAZY TIMER LIFECYCLE (ZERO IDLE CPU) ====================

    private void UpdateLogPollingState()
    {
        bool logsTabActive = NavLogs.IsChecked == true && WindowState != WindowState.Minimized && IsActive;
        bool startupWatching = _launchService.IsRunning && !_launchService.HasReadyNotified;

        if (logsTabActive || startupWatching)
        {
            if (!_logPollTimer.IsEnabled)
            {
                PollAndFlushLogs();
                _logPollTimer.Start();
            }
        }
        else
        {
            if (_logPollTimer.IsEnabled)
            {
                _logPollTimer.Stop();
            }
        }
    }

    private void Window_StateChanged(object? sender, EventArgs e) => UpdateLogPollingState();
    private void Window_ActiveChanged(object? sender, EventArgs e) => UpdateLogPollingState();

    // ==================== WINDOW CHROME & NAVIGATION ====================

    private void TitleBar_MouseLeftButtonDown(object sender, MouseButtonEventArgs e)
    {
        if (e.ChangedButton == MouseButton.Left) DragMove();
    }

    private void BtnMinimize_Click(object sender, RoutedEventArgs e) => WindowState = WindowState.Minimized;
    private void BtnClose_Click(object sender, RoutedEventArgs e) => Close();

    private void BtnLangToggle_Click(object sender, RoutedEventArgs e)
    {
        I18n.Instance.Toggle();
        _settings.Language = I18n.Instance.Language;
        _settings.Save();
        RefreshBuiltJarStatus();
        UpdateRuntimeUi();
    }

    private void Nav_Changed(object sender, RoutedEventArgs e)
    {
        if (ViewPlay == null) return;
        ViewPlay.Visibility = NavPlay.IsChecked == true ? Visibility.Visible : Visibility.Collapsed;
        ViewConfigs.Visibility = NavConfigs.IsChecked == true ? Visibility.Visible : Visibility.Collapsed;
        ViewLogs.Visibility = NavLogs.IsChecked == true ? Visibility.Visible : Visibility.Collapsed;
        ViewSettings.Visibility = NavSettings.IsChecked == true ? Visibility.Visible : Visibility.Collapsed;

        if (NavConfigs.IsChecked == true) RefreshConfigs();
        if (NavSettings.IsChecked == true) RefreshBuiltJarStatus();
        if (NavLogs.IsChecked == true)
        {
            PollAndFlushLogs();
            RebuildVisibleLogs();
        }
        UpdateLogPollingState();
    }

    private void BtnGoConfigs_Click(object sender, RoutedEventArgs e) => NavConfigs.IsChecked = true;

    // ==================== PLAY & LAUNCH ====================

    private void TxtUsername_TextChanged(object sender, TextChangedEventArgs e)
    {
        if (_initializing) return;
        if (GameLaunchService.IsValidUsername(TxtUsername.Text))
        {
            _settings.Username = TxtUsername.Text.Trim();
            _settings.Save();
        }
    }

    private void BtnLaunch_Click(object sender, RoutedEventArgs e)
    {
        if (_launchService.IsRunning)
        {
            _launchService.Stop();
            return;
        }

        if (!GameLaunchService.IsValidUsername(TxtUsername.Text))
        {
            ShowToast(I18n.Instance["PlayerNameInvalid"]);
            TxtUsername.Focus();
            return;
        }

        PullSettingsFromUi();
        _settings.Save();

        try
        {
            _ringLogs.Clear();
            _visibleLogs.Clear();

            _launchService.Start(_settings);
            _runtimeState = "starting";
            UpdateRuntimeUi();

            if (_settings.PostLaunchAction == "close")
            {
                // Game has its own inherited log file handle; launcher can exit immediately for 0% background footprint
                Application.Current.Shutdown();
                return;
            }

            UpdateLogPollingState();
        }
        catch (Exception ex)
        {
            _runtimeState = "failed";
            UpdateRuntimeUi();
            AppendToRing(new LogEntry(DateTime.Now.ToString("HH:mm:ss"), "[Launcher] Error: " + ex.Message, LogLevel.Error));
            ShowToast(ex.Message);
        }
    }

    private void OnClientReady()
    {
        _runtimeState = "running";
        UpdateRuntimeUi();

        if (_settings.PostLaunchAction == "minimize")
        {
            WindowState = WindowState.Minimized;
        }
        // Immediately stop polling timer if user is not looking at Logs tab -> 0% CPU
        UpdateLogPollingState();
    }

    private void OnClientExited(int code)
    {
        // Drain final lines once if Logs tab is open
        if (NavLogs.IsChecked == true) PollAndFlushLogs();
        _runtimeState = "idle";
        UpdateRuntimeUi();
        UpdateLogPollingState();
    }

    private void UpdateRuntimeUi()
    {
        if (_launchService.IsRunning)
        {
            BtnLaunch.Style = (Style)FindResource("StopCtaButtonStyle");
            BtnLaunch.Content = _runtimeState == "starting"
                ? I18n.Instance["StartingRise"]
                : I18n.Instance["StopRise"];

            TxtHeroRuntimeState.Visibility = Visibility.Visible;
            TxtHeroRuntimeState.Foreground = new SolidColorBrush((Color)ColorConverter.ConvertFromString("#D4D4D8"));
            TxtHeroRuntimeState.Text = _runtimeState == "starting"
                ? I18n.Instance["StatusStarting"]
                : $"{I18n.Instance["StatusRunning"]}  ·  PID {_launchService.ProcessId}  ·  {_settings.MemoryMb} MB";
        }
        else
        {
            BtnLaunch.Style = (Style)FindResource("PrimaryCtaButtonStyle");
            BtnLaunch.Content = I18n.Instance["LaunchRise"];

            if (_runtimeState == "failed")
            {
                TxtHeroRuntimeState.Visibility = Visibility.Visible;
                TxtHeroRuntimeState.Foreground = new SolidColorBrush((Color)ColorConverter.ConvertFromString("#EF4444"));
                TxtHeroRuntimeState.Text = I18n.Instance["StatusFailed"];
            }
            else
            {
                TxtHeroRuntimeState.Visibility = Visibility.Collapsed;
            }
        }
    }

    private void BtnOpenGameFolder_Click(object sender, RoutedEventArgs e) => OpenPath(_settings.GameDir);

    private void BtnOpenConfigFolder_Click(object sender, RoutedEventArgs e) =>
        OpenPath(Path.Combine(_settings.GameDir, "Rise", "configs"));

    // ==================== CONFIGS VIEW ====================

    private void RefreshConfigs()
    {
        _allConfigs = _configService.LoadAll(_settings);
        ApplyConfigFilter();
    }

    private void TxtConfigSearch_TextChanged(object sender, TextChangedEventArgs e)
    {
        TxtConfigSearchPlaceholder.Visibility = string.IsNullOrEmpty(TxtConfigSearch.Text)
            ? Visibility.Visible
            : Visibility.Collapsed;
        ApplyConfigFilter();
    }

    private void CfgFilter_Changed(object sender, RoutedEventArgs e) => ApplyConfigFilter();

    private void ApplyConfigFilter()
    {
        if (ConfigListControl == null) return;
        string q = (TxtConfigSearch?.Text ?? "").Trim();
        bool onlyBuiltin = CfgFilterBuiltin?.IsChecked == true;
        bool onlyLocal = CfgFilterLocal?.IsChecked == true;

        var filtered = _allConfigs.Where(c =>
        {
            if (onlyBuiltin && !c.IsBuiltin) return false;
            if (onlyLocal && c.IsBuiltin) return false;
            if (!string.IsNullOrEmpty(q))
            {
                return c.Name.Contains(q, StringComparison.OrdinalIgnoreCase)
                    || c.ServerIp.Contains(q, StringComparison.OrdinalIgnoreCase)
                    || c.FileName.Contains(q, StringComparison.OrdinalIgnoreCase);
            }
            return true;
        }).ToList();

        ConfigListControl.ItemsSource = filtered;
        TxtNoConfigs.Visibility = filtered.Count == 0 ? Visibility.Visible : Visibility.Collapsed;
    }

    private void BtnApplyConfig_Click(object sender, RoutedEventArgs e)
    {
        if (sender is Button btn && btn.Tag is ConfigItem item)
        {
            try
            {
                _configService.ApplyConfig(_settings, item);
                TxtActiveConfig.Text = item.Name;
                RefreshConfigs();
                ShowToast(I18n.Instance["AppliedToast"] + item.Name);
            }
            catch (Exception ex)
            {
                ShowToast(ex.Message);
            }
        }
    }

    private void BtnBackupConfig_Click(object sender, RoutedEventArgs e)
    {
        try
        {
            string saved = _configService.BackupActiveConfig(_settings);
            RefreshConfigs();
            ShowToast(I18n.Instance["BackupToast"] + saved);
        }
        catch (Exception ex)
        {
            ShowToast(ex.Message);
        }
    }

    private void BtnRefreshConfigs_Click(object sender, RoutedEventArgs e) => RefreshConfigs();

    // ==================== LOGS VIEW (BOUNDED RING BUFFER) ====================

    private void PollAndFlushLogs()
    {
        var fresh = _launchService.PollNewLogLines();
        if (fresh.Count == 0) return;

        bool uiLogsVisible = NavLogs.IsChecked == true && WindowState != WindowState.Minimized;
        bool addedVisible = false;

        foreach (var entry in fresh)
        {
            AppendToRing(entry);
            if (uiLogsVisible && MatchesLogFilter(entry))
            {
                _visibleLogs.Add(entry);
                addedVisible = true;
            }
        }

        // Batch-trim UI collection only when overflowing, avoiding per-line O(N) churn
        if (_visibleLogs.Count > MaxUiLines + 100)
        {
            RebuildVisibleLogs();
        }
        else if (addedVisible && uiLogsVisible && ChkAutoScroll.IsChecked == true && _visibleLogs.Count > 0)
        {
            LogListBox.ScrollIntoView(_visibleLogs[^1]);
        }
    }

    private void AppendToRing(LogEntry entry)
    {
        if (_ringLogs.Count >= MaxUiLines) _ringLogs.Dequeue();
        _ringLogs.Enqueue(entry);
    }

    private bool MatchesLogFilter(LogEntry entry)
    {
        if (ChkOnlyErrors.IsChecked == true && entry.Level != LogLevel.Warn && entry.Level != LogLevel.Error)
            return false;

        string q = (TxtLogSearch.Text ?? "").Trim();
        if (!string.IsNullOrEmpty(q) && !entry.Text.Contains(q, StringComparison.OrdinalIgnoreCase))
            return false;

        return true;
    }

    private void RebuildVisibleLogs()
    {
        _visibleLogs.Clear();
        foreach (var entry in _ringLogs)
        {
            if (MatchesLogFilter(entry)) _visibleLogs.Add(entry);
        }
        if (ChkAutoScroll.IsChecked == true && _visibleLogs.Count > 0)
        {
            LogListBox.ScrollIntoView(_visibleLogs[^1]);
        }
    }

    private void TxtLogSearch_TextChanged(object sender, TextChangedEventArgs e)
    {
        TxtLogSearchPlaceholder.Visibility = string.IsNullOrEmpty(TxtLogSearch.Text)
            ? Visibility.Visible
            : Visibility.Collapsed;
        RebuildVisibleLogs();
    }

    private void LogFilter_Changed(object sender, RoutedEventArgs e) => RebuildVisibleLogs();

    private void BtnCopyLogs_Click(object sender, RoutedEventArgs e)
    {
        var sb = new StringBuilder();
        foreach (var l in _visibleLogs) sb.Append('[').Append(l.Timestamp).Append("] ").AppendLine(l.Text);
        Clipboard.SetText(sb.ToString());
        ShowToast(I18n.Instance["CopiedToast"]);
    }

    private void BtnClearLogs_Click(object sender, RoutedEventArgs e)
    {
        _ringLogs.Clear();
        _visibleLogs.Clear();
    }

    private void BtnOpenLogFile_Click(object sender, RoutedEventArgs e)
    {
        if (!string.IsNullOrEmpty(_launchService.LatestLogPath) && File.Exists(_launchService.LatestLogPath))
            OpenPath(_launchService.LatestLogPath);
        else
            OpenPath(Path.Combine(_settings.GameDir, "logs"));
    }

    // ==================== SETTINGS VIEW ====================

    private void Mem_Checked(object sender, RoutedEventArgs e)
    {
        if (_initializing) return;
        if (sender is RadioButton rb && int.TryParse(rb.Tag?.ToString(), out int mb))
        {
            _settings.MemoryMb = mb;
            _settings.Save();
        }
    }

    private void PostLaunch_Checked(object sender, RoutedEventArgs e)
    {
        if (_initializing) return;
        if (sender is RadioButton rb && rb.Tag is string act)
        {
            _settings.PostLaunchAction = act;
            _settings.Save();
        }
    }

    private void Res_Checked(object sender, RoutedEventArgs e)
    {
        if (_initializing) return;
        if (sender is RadioButton rb && rb.Tag is string tag)
        {
            var parts = tag.Split('x');
            if (parts.Length == 2 && int.TryParse(parts[0], out int w) && int.TryParse(parts[1], out int h))
            {
                _settings.WindowWidth = w;
                _settings.WindowHeight = h;
                TxtWidth.Text = w.ToString();
                TxtHeight.Text = h.ToString();
                _settings.Save();
            }
        }
    }

    private void QuickOption_Changed(object sender, RoutedEventArgs e)
    {
        if (_initializing) return;
        _settings.RawMouse = ChkRawMouse.IsChecked == true;
        _settings.UseG1Gc = ChkG1Gc.IsChecked == true;
        _settings.Save();
    }

    private void PullSettingsFromUi()
    {
        _settings.Username = TxtUsername.Text.Trim();
        _settings.RawMouse = ChkRawMouse.IsChecked == true;
        _settings.UseG1Gc = ChkG1Gc.IsChecked == true;
        _settings.GameDir = TxtGameDir.Text.Trim();
        _settings.JavaPath = TxtJavaPath.Text.Trim();
        _settings.AssetsDir = TxtAssetsDir.Text.Trim();
        _settings.NativesDir = TxtNativesDir.Text.Trim();
        _settings.ExtraJvmArgs = TxtExtraJvm.Text.Trim();
        if (int.TryParse(TxtWidth.Text.Trim(), out int w) && w >= 640) _settings.WindowWidth = w;
        if (int.TryParse(TxtHeight.Text.Trim(), out int h) && h >= 480) _settings.WindowHeight = h;
    }

    private void BtnSaveSettings_Click(object sender, RoutedEventArgs e)
    {
        PullSettingsFromUi();
        _settings.Save();
        SelectResolutionRadio(_settings.WindowWidth, _settings.WindowHeight);
        RefreshBuiltJarStatus();
        RefreshConfigs();
        ShowToast(I18n.Instance["SavedToast"]);
    }

    private void BtnAutoDetect_Click(object sender, RoutedEventArgs e)
    {
        _settings.AutoDetectMissingPaths(force: true);
        _settings.Save();
        _initializing = true;
        PopulateUiFromSettings();
        _initializing = false;
        ShowToast(I18n.Instance["DetectedToast"]);
    }

    private void BtnBrowseGameDir_Click(object sender, RoutedEventArgs e) => BrowseFolder(TxtGameDir);
    private void BtnBrowseAssets_Click(object sender, RoutedEventArgs e) => BrowseFolder(TxtAssetsDir);
    private void BtnBrowseNatives_Click(object sender, RoutedEventArgs e) => BrowseFolder(TxtNativesDir);

    private void BtnBrowseJava_Click(object sender, RoutedEventArgs e)
    {
        var dlg = new OpenFileDialog
        {
            Filter = "Java Executable (javaw.exe;java.exe)|javaw.exe;java.exe|All Files (*.*)|*.*",
            InitialDirectory = Directory.Exists(Path.GetDirectoryName(TxtJavaPath.Text))
                ? Path.GetDirectoryName(TxtJavaPath.Text)
                : Environment.GetFolderPath(Environment.SpecialFolder.ProgramFiles)
        };
        if (dlg.ShowDialog(this) == true) TxtJavaPath.Text = dlg.FileName;
    }

    private void BrowseFolder(TextBox target)
    {
        var dlg = new OpenFolderDialog
        {
            InitialDirectory = Directory.Exists(target.Text) ? target.Text : _settings.ProjectRoot
        };
        if (dlg.ShowDialog(this) == true) target.Text = dlg.FolderName;
    }

    // ==================== HELPERS ====================

    private void ShowToast(string message)
    {
        ToastText.Text = message;
        ToastBanner.Visibility = Visibility.Visible;
        _toastTimer.Stop();
        _toastTimer.Start();
    }

    private static void OpenPath(string path)
    {
        try
        {
            if (!File.Exists(path) && !Directory.Exists(path))
                Directory.CreateDirectory(path);
            Process.Start(new ProcessStartInfo { FileName = path, UseShellExecute = true });
        }
        catch { }
    }

    private void Window_Closing(object sender, System.ComponentModel.CancelEventArgs e)
    {
        _logPollTimer.Stop();
        try
        {
            PullSettingsFromUi();
            _settings.Save();
        }
        catch { }
    }
}
