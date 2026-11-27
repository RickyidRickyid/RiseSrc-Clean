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
    private readonly MicrosoftAuthService _msAuth = new();

    // Bounded ring buffer (600 lines max) — never grows unbounded
    private readonly Queue<LogEntry> _ringLogs = new(MaxUiLines + 32);
    private readonly ObservableCollection<LogEntry> _visibleLogs = new();
    private readonly DispatcherTimer _logPollTimer;
    private readonly DispatcherTimer _toastTimer;

    private List<ConfigItem> _allConfigs = new();
    private bool _initializing = true;
    private string _runtimeState = "idle"; // "idle" | "starting" | "running" | "failed"
    private CancellationTokenSource? _msLoginCts;
    private DeviceCodePrompt? _currentDevicePrompt;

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

    // Native Windows 11 glass engine: Smoked Obsidian Acrylic (SetWindowCompositionAttribute) + Native DWM Backdrops
    private const int GWL_STYLE = -16;
    private const int WS_SYSMENU = 0x00080000;
    private const uint SWP_NOSIZE = 0x0001;
    private const uint SWP_NOMOVE = 0x0002;
    private const uint SWP_NOZORDER = 0x0004;
    private const uint SWP_NOACTIVATE = 0x0010;
    private const uint SWP_FRAMECHANGED = 0x0020;

    private const int DWMWA_USE_IMMERSIVE_DARK_MODE = 20;
    private const int DWMWA_WINDOW_CORNER_PREFERENCE = 33;
    private const int DWMWA_SYSTEMBACKDROP_TYPE = 38;
    private const int DWMWCP_ROUND = 2;
    private const int DWMSBT_NONE = 1;
    private const int DWMSBT_TRANSIENTWINDOW = 3; // Native Acrylic
    private const int DWMSBT_TABBEDWINDOW = 4;    // Mica Alt

    private const int WCA_ACCENT_POLICY = 19;
    private const int WM_ENTERSIZEMOVE = 0x0231;
    private const int WM_EXITSIZEMOVE = 0x0232;

    private enum AccentState
    {
        ACCENT_DISABLED = 0,
        ACCENT_ENABLE_GRADIENT = 1,
        ACCENT_ENABLE_TRANSPARENTGRADIENT = 2,
        ACCENT_ENABLE_BLURBEHIND = 3,
        ACCENT_ENABLE_ACRYLICBLURBEHIND = 4
    }

    [StructLayout(LayoutKind.Sequential)]
    private struct AccentPolicy
    {
        public AccentState AccentState;
        public uint AccentFlags;
        public uint GradientColor;
        public uint AnimationId;
    }

    [StructLayout(LayoutKind.Sequential)]
    private struct WindowCompositionAttributeData
    {
        public int Attribute;
        public IntPtr Data;
        public int SizeOfData;
    }

    private bool _hwndReady;
    private bool _isDraggingWindow;
    private HwndSource? _hwndSource;

    [StructLayout(LayoutKind.Sequential)]
    private struct MARGINS
    {
        public int Left, Right, Top, Bottom;
    }

    [DllImport("user32.dll")]
    private static extern int GetWindowLong(IntPtr hwnd, int nIndex);

    [DllImport("user32.dll")]
    private static extern int SetWindowLong(IntPtr hwnd, int nIndex, int dwNewLong);

    [DllImport("user32.dll")]
    private static extern bool SetWindowPos(IntPtr hwnd, IntPtr hWndInsertAfter, int X, int Y, int cx, int cy, uint uFlags);

    [DllImport("user32.dll")]
    private static extern int SetWindowCompositionAttribute(IntPtr hwnd, ref WindowCompositionAttributeData data);

    [DllImport("dwmapi.dll")]
    private static extern int DwmSetWindowAttribute(IntPtr hwnd, int attr, ref int attrValue, int attrSize);

    [DllImport("dwmapi.dll")]
    private static extern int DwmExtendFrameIntoClientArea(IntPtr hwnd, ref MARGINS pMarInset);

    protected override void OnSourceInitialized(EventArgs e)
    {
        base.OnSourceInitialized(e);
        _hwndReady = true;
        try
        {
            IntPtr hwnd = new WindowInteropHelper(this).Handle;

            // Strip WS_SYSMENU so Win11 DWM never paints ghost native _ □ × caption buttons over our custom controls,
            // while preserving WS_CAPTION for native rounded corners, drop shadow, and Acrylic/Mica backdrop.
            int style = GetWindowLong(hwnd, GWL_STYLE);
            SetWindowLong(hwnd, GWL_STYLE, style & ~WS_SYSMENU);
            SetWindowPos(hwnd, IntPtr.Zero, 0, 0, 0, 0, SWP_NOMOVE | SWP_NOSIZE | SWP_NOZORDER | SWP_NOACTIVATE | SWP_FRAMECHANGED);

            _hwndSource = HwndSource.FromHwnd(hwnd);
            if (_hwndSource != null)
            {
                _hwndSource.CompositionTarget.BackgroundColor = Colors.Transparent;
                _hwndSource.AddHook(WndProc);
            }

            var margins = new MARGINS { Left = -1, Right = -1, Top = -1, Bottom = -1 };
            DwmExtendFrameIntoClientArea(hwnd, ref margins);

            int darkMode = 1;
            DwmSetWindowAttribute(hwnd, DWMWA_USE_IMMERSIVE_DARK_MODE, ref darkMode, sizeof(int));

            int cornerPref = DWMWCP_ROUND;
            DwmSetWindowAttribute(hwnd, DWMWA_WINDOW_CORNER_PREFERENCE, ref cornerPref, sizeof(int));
        }
        catch { }

        ApplyWindowBackdrop(_settings.BackdropMode);
    }

    private IntPtr WndProc(IntPtr hwnd, int msg, IntPtr wParam, IntPtr lParam, ref bool handled)
    {
        if (msg == WM_ENTERSIZEMOVE)
        {
            if (_settings.BackdropMode == "smoked")
            {
                _isDraggingWindow = true;
                SetAccentPolicy(hwnd, AccentState.ACCENT_ENABLE_BLURBEHIND, BuildSmokedAbgr(_settings.GlassOpacity));
            }
        }
        else if (msg == WM_EXITSIZEMOVE)
        {
            if (_isDraggingWindow)
            {
                _isDraggingWindow = false;
                if (_settings.BackdropMode == "smoked")
                {
                    SetAccentPolicy(hwnd, AccentState.ACCENT_ENABLE_ACRYLICBLURBEHIND, BuildSmokedAbgr(_settings.GlassOpacity));
                }
            }
        }
        return IntPtr.Zero;
    }

    private static uint BuildSmokedAbgr(int opacityPercent)
    {
        // Deep smoked obsidian (#0B0C10 -> ABGR 0x00100C0B); alpha guaranteed non-zero for Win11 acrylic
        byte alpha = (byte)Math.Clamp((int)Math.Round(opacityPercent * 2.55), 0x4D, 0xE6);
        return ((uint)alpha << 24) | 0x00100C0Bu;
    }

    private static bool SetAccentPolicy(IntPtr hwnd, AccentState state, uint gradientColor)
    {
        var accent = new AccentPolicy
        {
            AccentState = state,
            AccentFlags = state == AccentState.ACCENT_DISABLED ? 0u : 2u,
            GradientColor = gradientColor,
            AnimationId = 0
        };

        int size = Marshal.SizeOf<AccentPolicy>();
        IntPtr ptr = Marshal.AllocHGlobal(size);
        try
        {
            Marshal.StructureToPtr(accent, ptr, false);
            var data = new WindowCompositionAttributeData
            {
                Attribute = WCA_ACCENT_POLICY,
                SizeOfData = size,
                Data = ptr
            };
            return SetWindowCompositionAttribute(hwnd, ref data) != 0;
        }
        catch
        {
            return false;
        }
        finally
        {
            Marshal.FreeHGlobal(ptr);
        }
    }

    private void ApplyWindowBackdrop(string mode)
    {
        if (!_hwndReady) return;

        IntPtr hwnd = new WindowInteropHelper(this).Handle;
        bool supportsSystemBackdrop = OperatingSystem.IsWindowsVersionAtLeast(10, 0, 22621);
        int opacity = Math.Clamp(_settings.GlassOpacity, 30, 90);

        if (mode == "smoked")
        {
            if (supportsSystemBackdrop)
            {
                int none = DWMSBT_NONE;
                try { DwmSetWindowAttribute(hwnd, DWMWA_SYSTEMBACKDROP_TYPE, ref none, sizeof(int)); } catch { }
            }

            var targetState = _isDraggingWindow
                ? AccentState.ACCENT_ENABLE_BLURBEHIND
                : AccentState.ACCENT_ENABLE_ACRYLICBLURBEHIND;

            if (SetAccentPolicy(hwnd, targetState, BuildSmokedAbgr(opacity)))
            {
                RootBackdropLayer.Background = Brushes.Transparent;
            }
            else
            {
                RootBackdropLayer.Background = (Brush)FindResource("BgSolidFallback");
            }
            return;
        }

        // Disable WCA accent first so it never stacks with DWMWA_SYSTEMBACKDROP_TYPE
        SetAccentPolicy(hwnd, AccentState.ACCENT_DISABLED, 0);

        if (mode == "acrylic" || mode == "mica")
        {
            int backdropType = mode == "mica" ? DWMSBT_TABBEDWINDOW : DWMSBT_TRANSIENTWINDOW;
            int hr = -1;
            if (supportsSystemBackdrop)
            {
                try { hr = DwmSetWindowAttribute(hwnd, DWMWA_SYSTEMBACKDROP_TYPE, ref backdropType, sizeof(int)); } catch { }
            }

            if (supportsSystemBackdrop && hr == 0)
            {
                byte a = (byte)Math.Clamp((int)Math.Round((opacity - 20) * (mode == "mica" ? 0.9 : 1.4)), 0x12, 0xB8);
                RootBackdropLayer.Background = new SolidColorBrush(Color.FromArgb(a, 0x0B, 0x0C, 0x10));
            }
            else
            {
                RootBackdropLayer.Background = (Brush)FindResource("BgSolidFallback");
            }
            return;
        }

        // Solid dark fallback ("none")
        if (supportsSystemBackdrop)
        {
            int none = DWMSBT_NONE;
            try { DwmSetWindowAttribute(hwnd, DWMWA_SYSTEMBACKDROP_TYPE, ref none, sizeof(int)); } catch { }
        }
        RootBackdropLayer.Background = (Brush)FindResource("BgSolidFallback");
    }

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
                        CustomBgImage.Source = bmp;
                        CustomBgImage.Visibility = Visibility.Visible;
                        CustomBgScrim.Visibility = Visibility.Visible;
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
        SelectBackdropRadio(_settings.BackdropMode);
        SldGlassOpacity.Value = _settings.GlassOpacity;
        TxtGlassOpacity.Text = $"{_settings.GlassOpacity}%";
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

        UpdateAccountUi();
        RefreshBuiltJarStatus();
    }

    private void UpdateAccountUi()
    {
        bool isMsa = _settings.AccountMode == "microsoft";
        BtnAccountMode.Content = I18n.Instance[isMsa ? "AccountMicrosoft" : "AccountOffline"];
        TxtUsername.Visibility = isMsa ? Visibility.Collapsed : Visibility.Visible;
        PanelMsAccount.Visibility = isMsa ? Visibility.Visible : Visibility.Collapsed;

        bool hasAccount = !string.IsNullOrWhiteSpace(_settings.MsUsername) && !string.IsNullOrWhiteSpace(_settings.MsRefreshToken);
        BtnMsSignIn.Visibility = hasAccount ? Visibility.Collapsed : Visibility.Visible;
        PanelMsSignedIn.Visibility = hasAccount ? Visibility.Visible : Visibility.Collapsed;
        TxtMsUsername.Text = _settings.MsUsername;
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

    private void SelectBackdropRadio(string mode)
    {
        BackdropSmoked.IsChecked = mode == "smoked";
        BackdropAcrylic.IsChecked = mode == "acrylic";
        BackdropMica.IsChecked = mode == "mica";
        BackdropNone.IsChecked = mode == "none";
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
        UpdateAccountUi();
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

    private void BtnAccountMode_Click(object sender, RoutedEventArgs e)
    {
        if (_settings.AccountMode == "microsoft")
        {
            _settings.AccountMode = "offline";
            _settings.Save();
            UpdateAccountUi();
            return;
        }

        if (!string.IsNullOrWhiteSpace(_settings.MsUsername) && !string.IsNullOrWhiteSpace(_settings.MsRefreshToken))
        {
            _settings.AccountMode = "microsoft";
            _settings.Save();
            UpdateAccountUi();
        }
        else
        {
            _ = StartMicrosoftLoginAsync();
        }
    }

    private void BtnMsSignIn_Click(object sender, RoutedEventArgs e) => _ = StartMicrosoftLoginAsync();

    private void BtnMsSignOut_Click(object sender, RoutedEventArgs e)
    {
        _settings.MsUsername = "";
        _settings.MsUuid = "";
        _settings.MsAccessToken = "";
        _settings.MsRefreshToken = "";
        _settings.MsTokenExpiresAtUtc = DateTime.MinValue;
        _settings.AccountMode = "offline";
        _settings.Save();
        UpdateAccountUi();
        ShowToast(I18n.Instance["MsSignedOutToast"]);
    }

    private void BtnMsOpenBrowser_Click(object sender, RoutedEventArgs e)
    {
        string url = _currentDevicePrompt?.VerificationUri ?? "https://www.microsoft.com/link";
        try { Process.Start(new ProcessStartInfo { FileName = url, UseShellExecute = true }); } catch { }
    }

    private void BtnMsCopyCode_Click(object sender, RoutedEventArgs e)
    {
        if (_currentDevicePrompt == null) return;
        try
        {
            Clipboard.SetText(_currentDevicePrompt.UserCode);
            ShowToast(I18n.Instance["MsCodeCopiedToast"]);
        }
        catch { }
    }

    private void BtnMsCancel_Click(object sender, RoutedEventArgs e)
    {
        _msLoginCts?.Cancel();
        MsLoginOverlay.Visibility = Visibility.Collapsed;
    }

    private async Task StartMicrosoftLoginAsync()
    {
        _msLoginCts?.Cancel();
        _msLoginCts?.Dispose();
        _msLoginCts = new CancellationTokenSource();
        CancellationToken ct = _msLoginCts.Token;

        TxtMsDeviceCode.Text = "...";
        TxtMsAuthStatus.Text = I18n.Instance["MsWaitingAuth"];
        MsLoginOverlay.Visibility = Visibility.Visible;

        try
        {
            DeviceCodePrompt prompt = await _msAuth.StartDeviceCodeAsync(ct);
            _currentDevicePrompt = prompt;
            TxtMsDeviceCode.Text = prompt.UserCode;
            try { Clipboard.SetText(prompt.UserCode); } catch { }
            try { Process.Start(new ProcessStartInfo { FileName = prompt.VerificationUri, UseShellExecute = true }); } catch { }

            MinecraftSession session = await _msAuth.PollAndSignInAsync(prompt, ct);
            _settings.MsUsername = session.Username;
            _settings.MsUuid = session.Uuid;
            _settings.MsAccessToken = session.AccessToken;
            _settings.MsRefreshToken = session.RefreshToken;
            _settings.MsTokenExpiresAtUtc = session.ExpiresAtUtc;
            _settings.AccountMode = "microsoft";
            _settings.Save();

            MsLoginOverlay.Visibility = Visibility.Collapsed;
            UpdateAccountUi();
            ShowToast(I18n.Instance["MsSignedInToast"] + session.Username);
        }
        catch (OperationCanceledException)
        {
            MsLoginOverlay.Visibility = Visibility.Collapsed;
        }
        catch (Exception ex)
        {
            MsLoginOverlay.Visibility = Visibility.Collapsed;
            ShowToast(ex.Message);
        }
    }

    private async void BtnLaunch_Click(object sender, RoutedEventArgs e)
    {
        if (_launchService.IsRunning)
        {
            _launchService.Stop();
            return;
        }

        if (_settings.AccountMode == "microsoft")
        {
            if (string.IsNullOrWhiteSpace(_settings.MsRefreshToken) || string.IsNullOrWhiteSpace(_settings.MsUsername))
            {
                await StartMicrosoftLoginAsync();
                return;
            }

            if (string.IsNullOrWhiteSpace(_settings.MsAccessToken) || _settings.MsTokenExpiresAtUtc <= DateTime.UtcNow.AddMinutes(5))
            {
                BtnLaunch.IsEnabled = false;
                TxtHeroRuntimeState.Visibility = Visibility.Visible;
                TxtHeroRuntimeState.Text = I18n.Instance["MsRefreshing"];
                try
                {
                    MinecraftSession refreshed = await _msAuth.RefreshSessionAsync(_settings.MsRefreshToken, CancellationToken.None);
                    _settings.MsUsername = refreshed.Username;
                    _settings.MsUuid = refreshed.Uuid;
                    _settings.MsAccessToken = refreshed.AccessToken;
                    _settings.MsRefreshToken = refreshed.RefreshToken;
                    _settings.MsTokenExpiresAtUtc = refreshed.ExpiresAtUtc;
                    _settings.Save();
                    UpdateAccountUi();
                }
                catch (Exception ex)
                {
                    TxtHeroRuntimeState.Visibility = Visibility.Collapsed;
                    BtnLaunch.IsEnabled = true;
                    ShowToast(ex.Message);
                    await StartMicrosoftLoginAsync();
                    return;
                }
                finally
                {
                    BtnLaunch.IsEnabled = true;
                }
            }
        }
        else if (!GameLaunchService.IsValidUsername(TxtUsername.Text))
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

    private void Backdrop_Checked(object sender, RoutedEventArgs e)
    {
        if (_initializing) return;
        if (sender is RadioButton rb && rb.Tag is string mode)
        {
            _settings.BackdropMode = mode;
            _settings.Save();
            ApplyWindowBackdrop(mode);
        }
    }

    private void SldGlassOpacity_ValueChanged(object sender, RoutedPropertyChangedEventArgs<double> e)
    {
        if (_initializing || TxtGlassOpacity == null) return;
        int val = (int)Math.Round(e.NewValue);
        _settings.GlassOpacity = Math.Clamp(val, 30, 90);
        TxtGlassOpacity.Text = $"{_settings.GlassOpacity}%";
        ApplyWindowBackdrop(_settings.BackdropMode);
    }

    private void SldGlassOpacity_SaveTrigger(object sender, RoutedEventArgs e)
    {
        if (_initializing) return;
        _settings.Save();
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
        _msLoginCts?.Cancel();
        _hwndSource?.RemoveHook(WndProc);
        _hwndSource = null;
        try
        {
            PullSettingsFromUi();
            _settings.Save();
        }
        catch { }
    }
}
