# NexAudio 新 UI 当前状态

> 更新时间：2026-12-05
> 当前分支：`codex/nexaudio-rebrand`
> GitHub 默认分支：`codex/nexaudio-rebrand`

这是当前 UI 重写的唯一状态入口。旧 Compose、玻璃渲染和壁纸路线只在
[`DEVELOPMENT_LOG_LEGACY.md`](./DEVELOPMENT_LOG_LEGACY.md)、[`docs/UI_BASELINE.md`](./UI_BASELINE.md)
和 [`docs/UI_ERROR_REPORT.md`](./UI_ERROR_REPORT.md) 中作为历史记录保留。

## 当前基线

- 代码与品牌资产基线：[`cbd9c0a`](https://github.com/ct-yx/nexaudio/commit/cbd9c0a5296a49cb2ad746b535a1d90a713989fd)。
- Android 云端构建：Actions [`47407484939`](https://github.com/ct-yx/nexaudio/actions/runs/47407484939)，成功；Pages 部署：[`47407481599`](https://github.com/ct-yx/nexaudio/actions/runs/47407481599)，成功。
- Debug artifact：[`15879564267`](https://github.com/ct-yx/nexaudio/actions/runs/47407484939/artifacts/15879564267)；Release artifact：[`15879674187`](https://github.com/ct-yx/nexaudio/actions/runs/47407484939/artifacts/15879674187)；报告：[`15881470336`](https://github.com/ct-yx/nexaudio/actions/runs/47407484939/artifacts/15881470336)。记录中的大小均为 Actions artifact ZIP 大小，不能当作 APK 文件大小。
- 云端和静态门禁已通过；真机 UI、连接、读回、后台重连和无障碍尚未通过验收。当前真机基线为 HUAWEI FreeBuds 6i，本机当前没有可用 `adb` 设备。
- P1 验收路径和结果表见 [`REAL_DEVICE_ACCEPTANCE_FREEBUDS_6I.md`](./REAL_DEVICE_ACCEPTANCE_FREEBUDS_6I.md)。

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

品牌升级分支当前构建：Run [`47407484939`](https://github.com/ct-yx/nexaudio/actions/runs/47407484939)，CI 运行时升级提交 `d5e2bac`，Flutter 分析、UI contract、Gradle 测试和 Debug/Release APK 全部成功。产物名称为：

```text
NexAudio-UI_GLASS_BITMAP_FIX_V1-v4.7.3-107
NexAudio-debug-UI_GLASS_BITMAP_FIX_V1-v4.7.3-107
automated-test-report-UI_GLASS_BITMAP_FIX_V1-v4.7.3-107
```

Run 47407484939 的 Actions artifact ZIP 大小为：Release 22,438,790 bytes、Debug 67,448,015 bytes、自动化报告 63,812 bytes。当前构建没有新增 Flutter 运行时依赖；包体主要来自 Flutter Engine、Dart AOT 和多 ABI 原生库。APK 文件本身的大小和 SHA-256 尚未在本地下载复核。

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
