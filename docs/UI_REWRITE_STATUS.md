# NexAudio 新 UI 当前状态

> 更新时间：2026-11-29
> 当前分支：`codex/nexaudio-rebrand`
> GitHub 默认分支：`codex/nexaudio-rebrand`

这是当前 UI 重写的唯一状态入口。旧 Compose、玻璃渲染和壁纸路线只在
[`DEVELOPMENT_LOG_LEGACY.md`](./DEVELOPMENT_LOG_LEGACY.md)、[`docs/UI_BASELINE.md`](./UI_BASELINE.md)
和 [`docs/UI_ERROR_REPORT.md`](./UI_ERROR_REPORT.md) 中作为历史记录保留。

## 当前架构

```text
Flutter prism_ui 页面
    ↓ 类型化快照 / 语义命令
NativeUiBridge
    ↓
NativeUiController
    ↓
EarbudRuntime
    ↓
DeviceRepository / SettingsRepository / UpdateRepository
    ↓
EarbudConnectionManager / RFCOMM-SPP / 型号适配器
```

- `flutter_ui/lib/src/` 只负责页面、导航、主题和用户意图。
- `app/src/main/java/com/freebuds/controller/nativeui/` 负责 Flutter 通道适配。
- `app/src/main/java/com/freebuds/controller/runtime/` 是 Flutter、前台服务和 Quick Settings Tile 共用的语义命令入口。
- 页面不读取蓝牙对象、原始 property key、协议 command id 或 Android 设置存储。
- `reference/openfreebuds/` 只作为固定 commit 的协议和型号研究快照，不进入 APK。

## 已完成

| 项目 | 证据 |
| --- | --- |
| 旧 Compose 页面从生产图删除 | `scripts/validate_ui_contract.py` 阻止旧 UI 文件、Compose import 和旧测试目录回流 |
| Flutter `prism_ui` 页面接入 | `flutter_ui/lib/src/pages/` 覆盖首页、扫描、设备、手势、统计和设置 |
| 原生连接 API 规范化 | `EarbudRuntime`、`RuntimeCommand`、`RuntimeSnapshot` 和 `NativeUiController` 已建立 |
| 上游新型号能力迁移 | FreeBuds 3、HONOR Earbuds S2、FreeBuds Pro 5、FreeClip 2 已进入原生能力表；仍待各型号 Android 实测 |
| 底部空白布局修复 | `PrismScaffold.footInset` 使用导航栏高度；`PageScroll` 使用 `contentTopPadding` 和 `bottomInset` |
| 耳机图标回归 | `flutter_ui/lib/src/widgets/ui.dart` 的 `EarbudIcon` 统一绘制双耳机和充电盒 |
| 默认分支切换 | `gh repo view` 已确认默认分支为 `codex/nexaudio-rebrand` |

## 云端构建证据

品牌升级分支最新构建：Run [`46233216278`](https://github.com/ct-yx/fxxkHilife/actions/runs/46233216278)，提交 `9315c3e`，Flutter 分析、UI contract、Gradle 测试和 Debug/Release APK 全部成功。产物名称为：

```text
NexAudio-UI_GLASS_BITMAP_FIX_V1-v4.7.3-107
NexAudio-debug-UI_GLASS_BITMAP_FIX_V1-v4.7.3-107
automated-test-report-UI_GLASS_BITMAP_FIX_V1-v4.7.3-107
```

Run 46233216278 的 Release APK 为 22,443,055 bytes，Debug APK 为 67,452,210 bytes。当前构建没有新增 Flutter 运行时依赖；包体主要来自 Flutter Engine、Dart AOT 和多 ABI 原生库。

以下是重构起点提交的历史构建证据，保留用于对照：

Run [`46161073269`](https://github.com/ct-yx/fxxkHilife/actions/runs/46161073269)
对应提交 [`e446014`](https://github.com/ct-yx/fxxkHilife/commit/e446014e690b43b4d5dfe2f025ee1026c06a7ab3)，以下步骤均通过：

```text
git diff --check
flutter pub get
flutter analyze
python3 scripts/validate_ui_contract.py
./gradlew --no-daemon clean test assembleDebug assembleRelease
```

产物：

- Release APK：[`fxxkHilife-UI_GLASS_BITMAP_FIX_V1-v4.7.3-107`](https://github.com/ct-yx/fxxkHilife/actions/runs/46161073269/artifacts/15269473167)，SHA-256 `6781a5f300f70b7752dc839606d56a781405b2daf5954cb969ef4f2b2b788ab0`
- Debug APK：[`fxxkHilife-debug-UI_GLASS_BITMAP_FIX_V1-v4.7.3-107`](https://github.com/ct-yx/fxxkHilife/actions/runs/46161073269/artifacts/15269782117)，SHA-256 `64ea52912b9f16ff8399599ff4404c3e1e9a1ba501d21940e78fd0a06529e410`
- 自动化报告：[`automated-test-report`](https://github.com/ct-yx/fxxkHilife/actions/runs/46161073269/artifacts/15269896723)

云端构建证明源码能通过 Flutter 分析、静态契约、JVM 测试和 Android 打包。它不证明真实设备上的首帧布局、底部空白、蓝牙连接、后台重连或无障碍体验已经验收。

## 待完成

1. 在至少一台真实 Android 设备上安装 Debug APK，检查所有页面的底部安全区和耳机图标。
2. 使用 FreeBuds 6i 完成扫描、连接、断开、后台重连、ANC/音频/手势读回和日志导出路径。
3. 对新增型号分别收集 Android 连接与能力实测日志。
4. 单 APK 当前包含 Flutter Engine、Dart AOT 和多 ABI 原生库；包体优化（ABI 分包或按 ABI 发布）另开任务处理，本轮没有把它误记为已完成。

## 文档使用规则

- 当前架构、阶段和验收边界：看本文件和 [`docs/REFACTOR_PLAN_UI_AND_BLUETOOTH.md`](./REFACTOR_PLAN_UI_AND_BLUETOOTH.md)。
- 版本号、稳定更新清单和 Release 基线：看 [`VERSION_MANAGEMENT.md`](../VERSION_MANAGEMENT.md) 与 [`docs/update.json`](./update.json)。
- 当前分支逐次变更：看 [`DEVELOPMENT_LOG.md`](../DEVELOPMENT_LOG.md)；旧提交、失败尝试和历史 UI 路线：看 [`DEVELOPMENT_LOG_LEGACY.md`](./DEVELOPMENT_LOG_LEGACY.md)。
- 上游协议与型号来源：看 [`docs/UPSTREAM_OPENFREEBUDS.md`](./UPSTREAM_OPENFREEBUDS.md)。
