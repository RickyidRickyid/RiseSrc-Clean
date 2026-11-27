# 更新日志 / Changelog

本文档按时间顺序记录 **RiseSrc-Clean** 从反混淆重建、可编译工程落地、内置模块集成到启动器重构与疑难修复的完整演进历程。

---

## v1.0.0-clean (2026-11-27) — 疑难修复、视觉重构与工程整理

### 稳定性与性能修复 / Stability & Performance Fixes
- **修复长时间游玩多核 CPU 占满（28 核飙升至 50%+）**：
  - 根因：反编译器将 `net/optifine/player/b.java`（`CapeUtils.parseCape`）中原本的 `int var1 = 64; int var2 = 32;` 错推为 `byte`（`-128..127`）。每遇到一名佩戴高清 OptiFine 披风（宽 `> 64` 或高 `> 32`）的玩家，`var1 *= 2` 溢出为 `-128 -> 0`，导致 `Texture Downloader` 线程原地死循环永久锁死 1 个 CPU 核心。
  - 修复：将 `net/optifine/player/b.java` 改为 `int` 并增加 `< 16384` 上限保护；同时排查全工程，一并修复 `net/optifine/util/ak.java`（`kA`/`kB`/`kC` 2 的幂次计算 `byte` 溢出死循环）与 `CommandPalette.java`（评分累加 `byte` 溢出）。
- **修复多人游戏按 Tab 键卡顿 / 卡死**
  - 修复 `StreamerModule` 每帧无条件调用 `getFormattedText()` 无限追加 `§r` 导致玩家列表字符串长度失控的问题：改为先通过 `asc()` 读取纯文本判断是否包含玩家名，并增加替换名包含原名的防循环校验。
  - 优化 `RiseFontRenderer`，将每次解析颜色符 `§` 时整串分配 `toLowerCase(Locale.ENGLISH)` 替换为零分配的 `Character.toLowerCase(...)`，消除渲染长文本时的 GC 爆炸。
- **修复单人游戏「对局域网开放 (Open to LAN)」崩溃**
  - 在 `tools/ModHooksPatcher.java` 新增 `lanFix` 字节码补丁：在 `GuiIngameMenu`（`net.minecraft.client.gui.aa.actionPerformed`）打开 `GuiShareToLan`（`net.minecraft.client.gui.cg`）后直接 `return`，阻止逻辑穿透执行 `Reconnect` 引发空指针崩溃。
- **彻底解决启动游戏后过一会儿变卡的根因**
  - **启动器零后台占用**：`stdout/stderr` 异步日志改为有界环形缓冲 + 批量节流刷新；当切出「实时日志」页或窗口最小化时暂停 UI 渲染，仅后台写入日志文件；彻底移除后台呼吸灯与高耗能模糊/外发光特效。
  - **JVM 内存与 GC 优化**：默认内存提升至 `4 GB`（`Xms=2G / Xmx=4G`）并启用低停顿 G1GC 参数；补充 `-Dfile.encoding=UTF-8`，统一日志编码解决中文路径/存档名乱码。
  - **启动后行为选项**：支持「保持打开 / 游戏就绪后最小化 / 启动后自动关闭」。

### 启动器重构与体验升级 / Launcher Visual Overhaul (`RiseLauncher.exe`)
- **Win11 原生深邃烟熏亚克力毛玻璃（Zero Software Blur）**：
  - 接入 Win32 `SetWindowCompositionAttribute`（`ACCENT_ENABLE_ACRYLICBLURBEHIND = 4`）深黑曜石染色，消除系统原生亚克力发灰雾感；支持 `WM_ENTERSIZEMOVE / WM_EXITSIZEMOVE` 拖动自动降级防掉帧。
  - 支持 **深邃亚克力（默认）/ 原生亚克力 / 云母 Alt / 纯黑** 4 档材质实时切换，并新增 **30% ~ 90% 毛玻璃不透明度** 滑块微调与持久化保存。
  - 采用中性暗炭黑分层玻璃配色与 `1.5px` 线性矢量图标，彻底去除科技蓝渐变、霓虹外发光与大圆点底纹。
- **微软正版登录（Microsoft OAuth 2.0 Device Code Flow）**：
  - 集成设备码安全登录 → Xbox Live → XSTS → Minecraft 正版令牌全链路，支持底部启动坞 **「离线 / 微软正版」** 一键切换与毛玻璃设备码登录浮层。
  - `RefreshToken` 经 Windows **DPAPI（`CryptProtectData`）** 按系统用户加密本地保存，启动前自动续期；同步修复 `RiseBootstrap.java` 透传正版 `--accessToken`、`--uuid` 与 `--userType msa`。
- **主页视觉与启动坞分离**：高频启动操作收敛至底部一体式启动坞，低频设置统一移入「高级设置」页；支持同级目录自动加载 `bg.png` / `bg.jpg` 背景图，未放置背景图时提供克制几何暗纹与径向暗角过渡。
- **细节抛光**：
  - 配置库为当前激活配置增加左侧亮条、边框提亮与 `当前 / ACTIVE` 徽标。
  - 实时日志支持长行自动换行与自定义暗色复选框，消除中文乱码与截断问题。
  - 高级设置页优化滚动区顶部内边距，避免向下滚动时标题被硬裁剪。
  - 保留完整中英双语实时切换（`EN / 中文`）。

### 工程整理与文档 / Project Organization & Documentation
- 将非 Java 资源从 `src/main/java/` 归位至 `src/main/resources/`（`assets/`、`cas-configs/`、`native/`）。
- 分层整理 `tools/`：顶层保留核心构建与审计工具（`ModHooksPatcher.java`、`AuditBuiltJar.java`、`asm*.jar`），历史反混淆管线移入 `tools/deobf-pipeline/`，离线校验脚本移入 `tools/audit/`。
- 新增源码模块分类索引 [`docs/SOURCE_INDEX.md`](docs/SOURCE_INDEX.md) 与本更新日志 [`CHANGELOG.md`](CHANGELOG.md)。

---

## v0.9.0-modules — 原生增强模块、本地引导与定制启动器上线

### 内置增强模块 / Integrated Native Modules (`ModHooks` + `ModHooksPatcher`)
- **InputFix**（默认开启）：修复 Windows 中文输入法（IME / CJK）无法在聊天栏与 GUI 输入的问题。
- **OldAnimations**（默认开启）：实现 1.7 格挡挥手、防砍优化（修复吃东西/格挡结束误挥与挖方块）、1.7 鱼竿、红甲、血条与平滑蹲起。
- **NoViewBob**（默认关闭）：支持 `Full`（全禁用）与 `Camera Only`（仅视角不晃、手部保留摆动）双模式。
- **SmoothZoom**（默认关闭）：移植平滑 C 键放大，支持自定义按键（`Zoom Key` 下拉 + `Custom Key` 文本框，含鼠标侧键 `MOUSE4/5`）、滚轮调倍与平滑鼠标；开启后自动屏蔽 OptiFine 原生缩放。
- **RawMouseInput**：集成 Windows 原生鼠标输入支持，绕过桌面指针加速干扰。

### 本地启动与配置生态 / Local Bootstrap & Launcher Foundation
- 构建原生 `.NET 10` 单文件 WPF 启动器 `RiseLauncher.exe`（含预设配置库 `cas-configs/` 切换、多语言支持、实时日志与 JVM 参数管理）。
- 完善本地 `RiseBootstrap` 离线会话与本地 CAS 配置加载，支持完全离线及 `--gameDir` 隔离启动。

---

## v0.8.0-build — Java 21 全量编译管线与字节码完整性审计

- 建立一体化构建驱动 [`RiseCleanBuild.java`](RiseCleanBuild.java)，支持 `setup`（编译支持包生成）、`build`（全量编译 + ASM 织入 `dist/Rise-1.8.9-built.jar`）、`patch`（单文件增量热补丁）与 `run`（45 秒自动冒烟测试）。
- 建立字节码完整性校验器 [`tools/AuditBuiltJar.java`](tools/AuditBuiltJar.java)：对照 `work/client-pass3-remapped.jar`（`4137` 基线类）校验 `dist/Rise-1.8.9-built.jar`（`4217` 构建类），确保 `0` 缺失类、`0` 缺失 Rise 字段/方法、`0` 破坏 Nest。
- 制定 `exclude.txt` 与 `exclude-runtime.txt` 排除清单，在保留原有二进制兼容性的前提下实现核心包高覆盖率编译（`com/alan` `100%`、`de/florianmichael` `100%`、`hackclient/rise` `99.50%`）。
- 补充 Windows 零编译直启脚本 `run.bat`，并与原始归档（`D:\Download\RiseSrc`、`D:\Download\RiseData`、`libs\original-client.jar`）彻底物理隔离。

---

## v0.5.0-deobf — 三阶段反混淆与映射重建

- 完成 `tools/deobf-pipeline/` 三阶段反混淆与重映射流水线（`DeobfPass1` → `DeobfPass2` → `RemapPass3` → `AutoFixClean` / `FixResugarAndSource` / `MakeSupportJar`）。
- 生成 [`MAPPINGS.md`](MAPPINGS.md) 与 `MAPPINGS.tsv`，累计还原 **551** 个类映射（MC/OptiFine 核心 `16` 个、Rise 核心/事件/UI `103` 个、Rise 模块 `149` 个、模式与子类 `283` 个）与 **187** 个成员映射。
- 识别并锁定 `native_jvm` JNI 锚定类（`Category`、`a`、`bq`、`do`、`zo`、`cu`、`rk`、`rip/vantage/network/core/a`），确保原生库 `FindClass` / `GetMethodID` / `GetFieldID` 契约零破坏。
