# RiseSrc-Clean (Rise 1.8.9 Clean Deobfuscated Project \& Launcher)

> \*\*中文 / English Bilingual Guide\*\* — A readable, compilable, and runnable Java 21 deobfuscation workspace for Rise 1.8.9 with integrated native modules (`InputFix`, `NoViewBob`, `OldAnimations`, `SmoothZoom`) and a custom C# WPF launcher (`RiseLauncher.exe`).

> \*\*Safety \& Isolation / 安全与隔离说明\*\*  
> Original archives and workspaces (`D:\\Download\\RiseSrc`, `D:\\Download\\RiseData`, and `libs\\original-client.jar`) are kept completely unmodified. Runtime testing uses an isolated `--gameDir` (default `D:\\Download\\RiseTestGame`).

\---

## 快速开始 / Quick Start

### 1\. 使用全新启动器 / Launch via `RiseLauncher.exe` (Recommended)

1. 双击根目录下的 **`RiseLauncher.exe`**（原生 .NET 10 WPF，无黑框、零后台占用）。
2. 在底部启动坞输入**玩家昵称**、选择或切换**预设配置**，点击 **「启动 Rise / Launch Rise」**。
3. **自定义背景**：在 `RiseLauncher.exe` 同级目录放置 `bg.png` 或 `bg.jpg`，启动器会自动加载为带渐变遮罩的主页背景。
4. **高级设置**：可在「设置」页调整内存（默认 `4 GB`，`Xms=2G / Xmx=4G`）、G1GC 低卡顿优化、Raw Mouse Input、启动后行为（保持打开 / 就绪后最小化 / 启动后自动关闭）以及 Java/Assets/GameDir 路径。
5. **双语切换**：点击左下角 `EN / 中文` 即可实时切换中英文界面。

### 2\. 使用快捷脚本 / Direct Launch via `run.bat`

* 双击 `run.bat` 可零编译直启 `javaw.exe`（已配置 `4 GB` 内存与低停顿 G1GC 参数）。

\---

## 内置增强模块 / Integrated Native Modules

全部原生集成于 `src\\main\\java\\hackclient\\rise\\`（由 `ModHooks.java` 与编译期 ASM 织入器 `tools\\ModHooksPatcher.java` 驱动）：

|模块 / Module|默认开启|功能说明 (中文)|Description (EN)|
|-|:-:|-|-|
|**InputFix**|`ON`|修复 Windows 中文输入法（IME / CJK）无法在聊天栏与 GUI 输入的问题|Allows Windows IME / CJK input in chat and GUIs|
|**OldAnimations**|`ON`|1.7 格挡挥手、防砍优化（修复吃东西/格挡结束误挥与挖方块）、1.7 鱼竿、红甲、血条与平滑蹲起|1.7 blockhit, rod, red armor, health \& smooth sneak|
|**NoViewBob**|`OFF`|支持 `Full`（全禁用）与 `Camera Only`（仅视角不晃、手部保留摆动）两种模式|Disables camera or full hand view bobbing|
|**SmoothZoom**|`OFF`|移植平滑 C 键放大：支持自定义按键（`Zoom Key` 下拉 + `Custom Key` 文本框，含鼠标侧键 `MOUSE4/5`）、滚轮调倍与平滑鼠标；开启后自动屏蔽 OptiFine 原生缩放|Smooth zoom with scroll scaling, smooth mouse \& custom keybind|

\---

## 编译、审计与增量热补丁 / Build, Audit \& Hot-Patch

需要 **JDK 21+**（例如 `C:\\MCLDownload\\ext\\jre-v64-220420\\jdk22\\bin\\java.exe`）：

```powershell
cd D:\\Download\\RiseSrc-Clean

# 1. 初始化编译期支持包与 Stub（首次或更新 work\\client-pass3-remapped.jar 后执行）
\& "C:\\MCLDownload\\ext\\jre-v64-220420\\jdk22\\bin\\java.exe" RiseCleanBuild.java setup

# 2. 全量编译源码 + ASM 织入 -> dist\\Rise-1.8.9-built.jar
\& "C:\\MCLDownload\\ext\\jre-v64-220420\\jdk22\\bin\\java.exe" RiseCleanBuild.java build

# 3. 字节码完整性审计（对比 work\\client-pass3-remapped.jar）
\& "C:\\MCLDownload\\ext\\jre-v64-220420\\jdk22\\bin\\java.exe" -cp "tools\\asm.jar;tools\\asm-commons.jar;libs\\libraries-1.0.jar" tools\\AuditBuiltJar.java

# 4. 单文件增量热补丁（快速调试单个类）
\& "C:\\MCLDownload\\ext\\jre-v64-220420\\jdk22\\bin\\java.exe" RiseCleanBuild.java patch src/main/java/hackclient/rise/KillAuraModule.java

# 5. 命令行启动 / 45 秒自动冒烟测试
\& "C:\\MCLDownload\\ext\\jre-v64-220420\\jdk22\\bin\\java.exe" RiseCleanBuild.java run --timeout 45
```

### 构建自定义启动器 / Build `RiseLauncher.exe` (.NET 10 SDK)

```powershell
cd D:\\Download\\RiseSrc-Clean\\launcher
dotnet publish RiseLauncher.csproj -c Release -r win-x64 --self-contained false -p:PublishSingleFile=true -p:DebugType=none -p:DebugSymbols=false -o publish
Copy-Item publish\\RiseLauncher.exe ..\\RiseLauncher.exe -Force
```

\---

## 编译覆盖率 / Compilation Coverage

由 `tools\\AuditBuiltJar.java` 校验 `work\\client-pass3-remapped.jar`（`4137` 基线类）与 `dist\\Rise-1.8.9-built.jar`（`4217` 构建类，`0` 缺失类、`0` 缺失 Rise 字段/方法、`0` 破坏 Nest）：

|Package Group|Total|Compiled|Excluded|Coverage|
|-|-:|-:|-:|-:|
|`com/alan`|187|187|0|**100.00%**|
|`de/florianmichael`|28|28|0|**100.00%**|
|`hackclient/rise`|998|993|5|**99.50%**|
|`net/optifine`|392|302|90|77.04%|
|`net/minecraft`|2411|1581|830|65.57%|
|`rip/vantage`|112|38|74|33.93%|
|`other`|31|27|4|87.10%|

\---

## 目录结构 / Key Files

完整目录与源码模块索引请参见 [`docs/SOURCE_INDEX.md`](docs/SOURCE_INDEX.md)。

* `RiseLauncher.exe` — 编译完成的极简暗炭黑双语启动器（单文件 WPF）
* `launcher/` — `RiseLauncher` 完整 C# / XAML 源码工程（`Models/`, `Services/`, `App.xaml`, `MainWindow.xaml`）
* `dist/Rise-1.8.9-built.jar` — 已编译并织入全部 ModHooks（含 Tab 列表卡死修复与局域网开放防崩修复）的客户端主包
* `src/main/java/` — 反混淆修复后的 Java 源码（含 `StreamerModule` 防死循环修复、`RiseFontRenderer` 零 GC 查色修复等）
* `src/main/resources/` — 客户端资源、CAS 配置与原生依赖库（`assets/`, `cas-configs/`, `native/`）
* `docs/` — 项目文档与源码分类索引（[`docs/SOURCE_INDEX.md`](docs/SOURCE_INDEX.md)）
* `CHANGELOG.md` — 中英文更新日志（[`CHANGELOG.md`](CHANGELOG.md)）
* `tools/` — 核心构建期字节码修补与校验工具（`ModHooksPatcher.java` 含 `GuiIngameMenu` Open-to-LAN 修复、`AuditBuiltJar.java`、`asm*.jar`）
  * `tools/deobf-pipeline/` — 历史三阶段反混淆与映射重建工具链（`DeobfPass1/2`、`RemapPass3`、`AutoFixClean` 等）
  * `tools/audit/` — 离线映射、原生库与静态校验辅助脚本
* `RiseCleanBuild.java` — 一体化构建、热补丁与测试启动驱动
* `run.bat` — Windows 零编译直启脚本
* `MAPPINGS.md` \& `MAPPINGS.tsv` — 类名与成员混淆映射对照表
* `exclude.txt` \& `exclude-runtime.txt` — 编译期与运行期字节码排除清单


