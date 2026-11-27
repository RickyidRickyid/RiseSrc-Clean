# 源码与工程目录分类导航 / Source & Project Structure Index

本文档说明 `RiseSrc-Clean` 的目录分类结构与主要源码模块分布。

---

## 1. 工程根目录 / Project Root

| 目录 / 文件 | 用途 (中文) | Purpose (EN) |
| :--- | :--- | :--- |
| `RiseLauncher.exe` | 极简暗炭黑双语启动器（.NET 10 单文件 WPF） | Minimalist dark charcoal bilingual launcher |
| `run.bat` | Windows 零编译直启脚本（4 GB + G1GC + UTF-8） | Direct `javaw.exe` launch script |
| `RiseCleanBuild.java` | 一体化构建、增量热补丁与测试启动驱动 | Build, hot-patch & smoke-test driver |
| `README.md` | 中英文使用与构建说明 | Bilingual project documentation |
| `MAPPINGS.md` / `MAPPINGS.tsv` | 类名与成员混淆映射对照表 | Class & member remap reference |
| `exclude.txt` / `exclude-runtime.txt` | 编译期与运行期字节码排除清单 | Compile/runtime class exclusion lists |

---

## 2. 子目录分类 / Categorized Subdirectories

| 目录 | 说明 |
| :--- | :--- |
| `src/main/java/` | **纯 Java 源码**（已移除所有非 Java 资源文件） |
| `src/main/resources/` | **客户端资源**（`assets/` 贴图与语言、`cas-configs/` 预设配置、`native/`） |
| `launcher/` | **启动器完整 C# WPF 源码**（`Models/`、`Services/`、`App.xaml`、`MainWindow.xaml`） |
| `dist/` | **构建产物**（`Rise-1.8.9-built.jar`） |
| `tools/` | **活跃构建工具**（`ModHooksPatcher.java` ASM 织入器、`AuditBuiltJar.java`、`asm*.jar`） |
| `tools/deobf-pipeline/` | 反混淆、重映射、自动修复与反编译流水线脚本（`DeobfPass1/2`、`RemapPass3`、`vf.jar` 等） |
| `tools/audit/` | 历史映射与静态/冒烟审计脚本（`AuditMappings`、`CheckClinit`、`RunSmoke` 等） |
| `docs/` | 源码分类索引文档（本文件） |
| `libs/` & `work/` | 依赖库（`libraries-1.0.jar`、`Rise-1.8.9.jar`）与基线重映射包（`client-pass3-remapped.jar`） |

---

## 3. `src/main/java/` 包分类说明 / Java Packages

> **为什么 `hackclient/rise/` 保持平铺包名？**  
> Rise 原版混淆器将模块、事件与工具类展平在 `hackclient.rise` 同包下，且大量类之间存在 `package-private` 调用以及 JVM `NestHost`/`NestMembers` 校验约束（与 `work/client-pass3-remapped.jar` 及 `exclude.txt` 中 5 个 JNI 锚定类一一对应）。强行拆分目录修改 `package` 会破坏二进制兼容性，因此通过下表进行逻辑分类索引：

### A. 顶层包一览
- `hackclient/rise/` — Rise 核心客户端、模块、事件、ClickGUI、渲染、命令与自研模组
- `com/alan/clients/` — Rise 脚本引擎 API、Alt 账号管理界面与菜单组件
- `de/florianmichael/` — `ViaMCP` / `ViaLoadingBase`（1.7 ~ 1.21.11 跨版本协议栈）
- `net/minecraft/` — Minecraft 1.8.9 客户端与集成服务端源码
- `net/optifine/` — OptiFine HD U L5 渲染、着色器与动态纹理源码
- `rip/vantage/` — Vantage 网络层与配置同步数据包定义
- `rise/` — 本地运行配置与引导桥接类

### B. `hackclient/rise/` 内部逻辑分类
1. **自研 / 移植增强模组（Native Mod Suite）**
   - `InputFixModule.java` — Windows IME / CJK 中文输入修复（默认开启）
   - `NoViewBobModule.java` — 视角/手部摇晃控制（`Full` / `Camera Only`）
   - `OldAnimationsModule.java` — 1.7 格挡挥手、防砍优化、鱼竿、红甲、血条与平滑蹲起（默认开启）
   - `SmoothZoomModule.java` — 平滑放大、滚轮调倍、平滑鼠标与自定义键位（含 `MOUSE4/5`）
   - `ModHooks.java` — 上述模组的运行时 Hook 中枢（配合 `tools/ModHooksPatcher.java` ASM 织入）
2. **核心架构与配置注册**
   - `a.java` — Rise 客户端主单例
   - `gn.java` — 模块管理器与注册表（ModuleManager）
   - `gj.java` / `gm.java` — 模块基类与 `@ModuleInfo` 注解
   - `Value.java`、`BooleanValue.java`、`NumberValue.java`、`BoundsNumberValue.java`、`ModeValue.java`、`BooleanModeValue.java`、`StringValue.java`、`ColorValue.java`
3. **功能模块（按命名后缀检索）**
   - `*Module.java` — 全部功能模块主类（如 `KillAuraModule.java`、`ScaffoldModule.java`、`StreamerModule.java` 等）
   - `*_Mode_*.java` / `*Mode.java` — 各模块的子模式实现（如 `KillAura_Mode_*.java`、`Speed_Mode_*.java`）
4. **渲染、字体与界面**
   - `RiseFontRenderer.java` — 字体渲染器
   - `RenderUtil.java` — 2D/3D OpenGL 绘制工具
   - `ClickGUIModule.java`、`InterfaceModule.java`、`TargetInfo_*.java`
5. **命令系统**
   - `*Command.java`（如 `ConfigCommand.java`、`BindCommand.java` 等）与 `CommandPalette.java`
