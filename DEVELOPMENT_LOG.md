# Development History

> 当前页面只记录 `codex/nexaudio-rebrand` 分支从 `7273f2e`（2026-11-22）开始的新 UI 重构工作。旧 Android UI、玻璃渲染路线和更早版本记录已移至 [历史开发日志](docs/DEVELOPMENT_LOG_LEGACY.md)。
>
> 当前 UI 使用 Flutter Add-to-App + `prism_ui`，连接服务、RFCOMM/SPP 协议和型号适配器仍由原生层负责；本页只记录当前重构分支的可审计状态。

## 当前基线（2026-12-05）

- 当前分支为 `codex/nexaudio-rebrand`，GitHub 默认分支保持一致；代码与品牌资产基线为 [`cbd9c0a`](https://github.com/ct-yx/nexaudio/commit/cbd9c0a5296a49cb2ad746b535a1d90a713989fd)（`fix: fit brand icons from original PNG`）。
- 最新 Android 云端构建为 Actions [`47407484939`](https://github.com/ct-yx/nexaudio/actions/runs/47407484939)，对应 CI 运行时升级提交 `d5e2bac`，Flutter 分析、UI contract、Gradle 测试和 Debug/Release APK 构建均成功。
- Pages 部署为 [`47407481599`](https://github.com/ct-yx/nexaudio/actions/runs/47407481599)，对应同一 CI 基线并已成功完成。
- 当前可供真机验收的产物：[`Release artifact`](https://github.com/ct-yx/nexaudio/actions/runs/47407484939/artifacts/15879674187)（artifact ZIP 22,438,790 bytes）、[`Debug artifact`](https://github.com/ct-yx/nexaudio/actions/runs/47407484939/artifacts/15879564267)（artifact ZIP 67,448,015 bytes）和 [`automated-test-report`](https://github.com/ct-yx/nexaudio/actions/runs/47407484939/artifacts/15881470336)（artifact ZIP 63,812 bytes）。这些大小是 Actions artifact 压缩包大小，不是 APK 文件大小。
- 本轮已将 `checkout`、`setup-java`、`cache`、`upload-artifact` 和 `setup-android` 升级到当前主线版本；该构建不再出现 Node.js 20 或 `setup-java@v4` 弃用警告。Android SDK、AGP、Kotlin 模板的独立弃用提示仍记录为后续工具链任务。
- 已完成的证据仅覆盖源码静态检查、云端构建和 Pages 部署；新 UI 的真实设备首帧、底部安全区、页面错位、蓝牙连接、读回、后台重连和无障碍仍待验收。
- 当前真机测试基线为 HUAWEI FreeBuds 6i；截至本记录生成时本机 `adb devices` 未发现 Android 设备。验收矩阵和回填模板见 [`docs/REAL_DEVICE_ACCEPTANCE_FREEBUDS_6I.md`](docs/REAL_DEVICE_ACCEPTANCE_FREEBUDS_6I.md)。

## v4.7.3-brand.2 (2026-12-04)

### 原始图标拟合与主题资产修正

- 撤掉上一版位置不准确的浅色图标拟合，改为以原始 `nexaudio-icon-primary.png` 为几何基准，拟合三块耳机轮廓和两个实际节点坐标。
- 浅色图标只交换原图的近黑背景与暖白波形，橙色节点保持原色；不再对整张图做 RGB 全量反色，因此不会变成冷白和蓝色节点。
- 清理深浅 PNG、favicon、Android 启动图标和生成预览的透明边缘，移除原图四周的白色哑边。
- 新增 `scripts/generate_brand_icons.py`，后续从原始 PNG 可重复生成 SVG、网站图标和 Android 图标。

## v4.7.3-brand.1 (2026-11-29)

### NexAudio｜声域品牌升级

- 产品对外名称统一为 **NexAudio｜声域**，新增品牌配置、Logo 源稿、Android/网站图标和品牌盘点文档。
- Android 显示身份、通知、诊断报告、Flutter 标题和设置页统一使用 NexAudio；`applicationId`、Kotlin namespace、Flutter module identifier、MethodChannel 和更新 URL 保持稳定，保证旧版本升级与运行时契约不被破坏。
- 网站改为内容优先的 NexAudio 深浅主题单页，使用正式图标的深色/浅色变体、单一暖橙强调色和响应式布局；旧仓库地址只作为更新 fallback。
- 法律与隐私文档、英文文档、README 和当前状态入口同步到多厂商耳机定位；历史日志和第三方研究快照保留原始事实。
- 本轮没有新增 Flutter 依赖或引入额外运行时库。APK 包体是否变化以本分支 GitHub Actions 产物为准，不能用文档或图标源稿大小推断最终包体。
- 上一阶段性复核构建为 GitHub Actions [46233216278](https://github.com/ct-yx/nexaudio/actions/runs/46233216278)，对应提交 `9315c3e`；该记录仅用于历史对照，当前最新证据以本节的 `47364694929` 为准。

## v4.7.3-ui.2 (2026-11-29)

### Flutter prism_ui UI 收口与云端验收

- `codex/nexaudio-rebrand` 已在云端构建通过后成为 GitHub 默认分支；旧的 `refactor/v2-alpha` 分支保留。
- 修复 `SectionHeader` 的 Flutter 语法错误，提交 `e446014` 已推送。
- 修复所有页面底部大块空白的布局链路：`PrismScaffold` 将 `NavigationBar.height` 传入 `footInset`，`PageScroll` 使用 prism_ui 的 `contentTopPadding` 和 `bottomInset`，不再把顶部安全区当作底部导航栏高度。
- 新增统一 `EarbudIcon` 自绘图标，首页、设备页、扫描页、保存设备列表和设置页共用双耳机/充电盒图形。
- 阶段性构建 GitHub Actions [46161073269](https://github.com/ct-yx/nexaudio/actions/runs/46161073269) 已通过 `git diff --check`、`flutter pub get`、`flutter analyze`、UI contract、Gradle 测试以及 Debug/Release APK 构建；该记录保留作历史对照。
- Release APK SHA-256=`6781a5f300f70b7752dc839606d56a781405b2daf5954cb969ef4f2b2b788ab0`；Debug APK SHA-256=`64ea52912b9f16ff8399599ff4404c3e1e9a1ba501d21940e78fd0a06529e410`。
- 构建和静态检查不等于真机 UI 或蓝牙验收；底部安全区、耳机图标、扫描连接、后台重连和无障碍仍需设备实测。

### 文档状态整理

- 新增 [`docs/UI_REWRITE_STATUS.md`](docs/UI_REWRITE_STATUS.md) 作为当前 UI 架构、阶段和证据的单一入口。
- README、英文 README、版本管理、重构计划、Pages 首页和更新清单已同步到当前分支、默认分支和稳定版本事实。
- 旧 Compose UI、Haze 和壁纸玻璃记录已移至 [`docs/DEVELOPMENT_LOG_LEGACY.md`](docs/DEVELOPMENT_LOG_LEGACY.md)，不再在当前日志页面展示。
- 清理公开文档中的本地绝对路径、JDK 路径、APK 本地路径和设备备份文件名；QQ 交流群作为公开反馈渠道保留在项目简介中。

### OpenFreebuds 新型号能力迁移

- 上游参考快照固定在 `249cf68a0fe4`，纳入 FreeBuds 3、HONOR Earbuds S2、FreeBuds Pro 5、FreeClip 2 的型号资料、端口和 Handler 组合。
- Android 适配器新增独立型号能力表：FreeBuds 3 使用上游专用双击动作码，HONOR Earbuds S2 使用 RFCOMM channel 1 且不注册手势/自动暂停，FreeClip 2 不注册 ANC 并启用额外长按动作，Pro 5 复用 Pro 3 能力组合。
- 型号识别和能力注册已接入原生 API；这些型号仍只有协议迁移证据，尚未升级为 Android 真机验证通过。

## v4.7.3-ui.1 (2026-11-28)

### prism_ui 重构工具链与运行时契约

- 删除旧 Compose 页面后，新增 `EarbudRuntime` / `RuntimeCommand` 作为 Flutter、前台服务和 Quick Settings Tile 共用的原生命令与快照入口；页面层不再直接持有 `EarbudConnectionManager` 或 `DeviceControlApi` 实例。
- 将宿主工具链对齐 Flutter 3.47 的兼容范围；Actions 继续负责云端编译。
- Actions `45002552667` 曾通过 Flutter 分析和 UI contract，但旧 Gradle 工具链在 AGP 9.1 阶段因 `BaseVariant` 失败；后续工具链修复后重新完成 Debug/Release APK 验收。

### 分支起点后的上游同步

- 上游参考快照更新到 `249cf68a0fe4`，新增型号能力迁移保持独立能力表，不把上游 Python 链路直接暴露给 UI。
- UI 只依赖类型化快照和语义命令，连接、协议和型号适配继续留在原生层。

## v4.7.3-ui.0 (2026-11-22)

### 新 UI 重构起点

- 提交 `7273f2e` 建立 Flutter Add-to-App + `prism_ui` 页面层，删除旧 Compose 页面生产入口。
- 新增 `NativeUiBridge`、`NativeUiController`、`EarbudRuntime`、`RuntimeCommand` 和 `RuntimeSnapshot`，把连接运行时与页面交互固定在类型化 API 边界。
- Flutter 页面覆盖首页、扫描、设备、手势、听音统计和设置；页面不读取蓝牙对象、原始 property key、协议 command id 或 Android 设置存储。
- GitHub Actions 继续作为 Android/Flutter 构建入口；本地只做不依赖 SDK 的静态检查。

### 当前验收边界

- 云端构建和静态契约只能证明源码可分析、测试可运行和 APK 可打包。
- 真机 UI 首帧、底部安全区、扫描连接、后台重连、设置读回和无障碍仍需单独验收。
- 单 APK 包含 Flutter Engine、Dart AOT 和多 ABI 原生库，包体优化另开任务，不在本轮日志中伪装为已完成。
