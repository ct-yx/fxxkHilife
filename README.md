<p align="center">
  <img src="./docs/icon.png" alt="NexAudio Icon" width="128" height="128">
</p>

<h1 align="center">NexAudio｜声域</h1>

<p align="center">
  <b>面向多厂商耳机的开源离线控制 App</b><br>
  <sub>无需华为账号 · 无广告 · 不依赖云服务 · 通过 Bluetooth SPP 直接控制耳机</sub>
</p>

<p align="center">
  <a href="https://ct-yx.github.io/fxxkHilife/"><b>项目主页</b></a> ·
  <a href="./README_EN.md">English</a> ·
  <a href="https://github.com/ct-yx/fxxkHilife/releases/latest">下载最新版</a> ·
  <a href="https://github.com/ct-yx/fxxkHilife/issues">反馈问题 / 参与测试</a>
</p>

<p align="center">
  <b>QQ 交流群：1158933825</b><br>
  <sub>交流使用 · 提交崩溃报告 · 反馈问题 · 提出新功能需求</sub>
</p>

> **当前开发分支：`codex/nexaudio-rebrand`**
> 旧 Compose 页面已从生产代码删除，新的界面使用 Flutter Add-to-App + `prism_ui` 完全重写。
> 连接服务、RFCOMM/SPP 协议和型号适配器保留在原生层，并通过类型化快照与语义命令提供给新 UI。

---

## 项目主页

完整介绍、下载入口、演示素材和开发日志见 GitHub Pages：

<https://ct-yx.github.io/fxxkHilife/>

当前分支更新记录：[`DEVELOPMENT_LOG.md`](./DEVELOPMENT_LOG.md) · 旧版本历史：[`docs/DEVELOPMENT_LOG_LEGACY.md`](./docs/DEVELOPMENT_LOG_LEGACY.md)

## 交流与反馈

QQ 交流群：**1158933825**

这里用于交流软件使用、提交崩溃报告、反馈兼容性问题，以及提出新功能需求。提交报告时请尽量附上耳机型号、固件版本、手机系统和 App 版本。


---

## 当前开发阶段

- Flutter 页面、原生 UI 接口和统一 `EarbudRuntime` 命令入口已建立。
- GitHub Actions [46161073269](https://github.com/ct-yx/fxxkHilife/actions/runs/46161073269) 已通过 `flutter pub get`、`flutter analyze`、UI contract、Gradle 测试和 Debug/Release APK 构建。
- 品牌升级分支的云端构建 [46231064738](https://github.com/ct-yx/fxxkHilife/actions/runs/46231064738) 已通过，Debug/Release 产物已统一使用 `NexAudio-` 前缀。
- 当前工具链为 Flutter 3.47.0、AGP 9.1.0、Gradle 9.3.1、Kotlin 2.4.0；`prism_ui v0.1.3` 已固定到仓库内并补齐 Flutter 3.47 导入。Debug APK SHA-256 为 `64ea52912b9f16ff8399599ff4404c3e1e9a1ba501d21940e78fd0a06529e410`，Release APK SHA-256 为 `6781a5f300f70b7752dc839606d56a781405b2daf5954cb969ef4f2b2b788ab0`。
- 真机启动、扫描、连接、设置读回和后台重连仍需用 Actions artifact 在 Android 设备上验收；当前本机没有连接设备。
- GitHub 默认分支已经切换为 `codex/nexaudio-rebrand`；旧分支保留。

---

## 这是什么？

NexAudio｜声域是一个第三方、开源、离线的多厂商耳机控制面板，目标是让不同厂商耳机用户在不登录账号、不接入厂商生态、不上传数据的情况下，依然能控制耳机的常用功能。

它直接使用经典蓝牙 **SPP / RFCOMM** 与耳机通信，协议实现参考了 [OpenFreebuds](https://github.com/melianmiko/OpenFreebuds) 的逆向工作。界面由 Flutter `prism_ui` 独立实现，原生层只负责连接、设备状态和系统服务。

这个项目仍在快速迭代中。现在我正在招募更多型号的测试者，帮助确认不同耳机型号上的协议兼容性。

---

## 主要能力

- **UI 重构**：Flutter `prism_ui` 新界面将连接状态、设备控制、手势、听音统计、设置和诊断日志分区展示。

- **设备连接与自动连接**：扫描 HUAWEI / HONOR 耳机，自动保存设备；常驻服务检测到已保存耳机与手机系统蓝牙连接后，会按退避策略自动建立 App SPP 控制连接。
- **ANC / 透传 / 关闭**：应用内长条胶囊滑块、Quick Settings Tile、常驻通知三按钮均可切换 ANC 模式；在第三方 Android 手机上也可以不打开应用，通过系统快捷开关直接循环切换 ANC。
- **低延迟 / 游戏模式**：支持手动开关；也可在设置中启用自动低延迟，耳机控制通道建立后即优先写入，随后回读确认；失败仅在 10 秒窗口内有限重试，适合游戏/视频场景。
- **电量与佩戴状态**：左右耳 / 充电盒电量、充电状态、佩戴检测、摘下自动暂停。
- **手势与音频偏好**：双击、三击、长按、滑动手势配置；音质优先 / 连接优先；EQ 调音预设读取、展示、写入和回读同步；语音提示语言读取与写入能力。
- **双设备连接 MVP**：读取耳机侧双连开关与已配对设备列表，展示首选、播放中、连接和自动连接状态；支持切换双连开关、首选设备、连接/断开与自动连接标记。Android 侧仍保持单 SPP 控制通道，并在 UI 中清晰显示系统蓝牙连接与控制通道连接状态。
- **常驻通知与日志**：通知显示 ANC、低延迟、音质、电量、听音时长；调试终端可查看 SPP 原始日志、导出日志、写入属性。
- **界面体验**：Flutter `prism_ui` 页面与原生连接运行时分离，主题和导航由新 UI 自己管理。

---

## 功能展示

> 以下素材为 FreeBuds 6i 实机录制，更多展示见 [项目主页](https://ct-yx.github.io/fxxkHilife/)。

| 展示 | 文件 |
|------|------|
| 初次进入应用：权限引导、扫描与主界面 | [`docs/demo_first_launch.mp4`](./docs/demo_first_launch.mp4) |
| 常驻通知信息显示：ANC、低延迟、音质、电量、听音时长 | [`docs/notification_status.jpg`](./docs/notification_status.jpg) |
| 重新连接手机后自动开启低延迟 / 游戏模式 | [`docs/demo_auto_low_latency.mp4`](./docs/demo_auto_low_latency.mp4) |
| 不打开应用切换 ANC 模式 | [`docs/demo_anc_without_app.mp4`](./docs/demo_anc_without_app.mp4) |

---

## 已支持 / 计划验证的设备

> “支持”表示项目中已有型号识别与能力表，实际功能会因耳机固件、地区版本、系统蓝牙栈而有差异。
> **目前实测重点：FreeBuds 6i。其他型号非常需要测试者反馈。**

| 设备 | 当前状态 | 说明 |
|------|----------|------|
| HUAWEI FreeBuds 6i | 已实测 | 主要开发与验证设备，ANC/手势/电量/低延迟/音质偏好等功能持续调优中 |
| HUAWEI FreeBuds 7i | 临时保守适配，待完整适配 | 保留保守能力表以降低初始化压力，并隐藏未确认可用的自动暂停选项；完整适配需要更多实机日志 |
| HUAWEI FreeBuds 5i | 已适配能力表，待更多实测 | 支持 ANC、ANC 强度、手势、音质偏好、低延迟等能力 |
| HUAWEI FreeBuds 3 | 已迁移上游能力表，待 Android 实测 | 电量、佩戴状态、双击动作、语音语言；SPP channel 1 |
| HONOR Earbuds S2 | 已迁移上游能力表，待 Android 实测 | 设备信息、电量、佩戴状态、ANC 强度、语音语言；不支持手势/自动暂停配置 |
| HUAWEI FreeBuds Pro 5 | 已迁移上游能力表，待 Android 实测 | 复用 Pro 3 的 ANC、EQ、双设备、佩戴、手势和低延迟组合 |
| HUAWEI FreeClip 2 | 已迁移上游能力表，待 Android 实测 | 无传统 ANC；支持手势、EQ、双设备、低延迟、自动暂停和佩戴检测 |
| HUAWEI FreeBuds 4i / HONOR Earbuds 2 / 2 Lite / SE | 已适配能力表，待更多实测 | 偏基础能力：ANC、电量、佩戴检测、双击/长按、自动暂停等 |
| HUAWEI FreeBuds Pro | 已适配能力表，待更多实测 | ANC、语音增强、滑动/长按、双设备等能力存在型号差异 |
| HUAWEI FreeBuds Pro 2 | 已适配能力表，待更多实测 | ANC、手势、音质偏好、EQ、双设备等能力待验证 |
| HUAWEI FreeBuds Pro 3 / Pro 4 / FreeClip | 已适配能力表，待更多实测 | 新型号能力较多，尤其需要测试反馈 |
| HUAWEI FreeBuds SE / SE 2 / SE 4 | 已适配能力表，待更多实测 | 不同 SE 型号能力差异较大 |
| HUAWEI FreeBuds Studio | 已适配能力表，待更多实测 | 头戴式设备，电量与佩戴能力和 TWS 不同 |
| HUAWEI FreeLace Pro / Pro 2 | 已适配能力表，待更多实测 | 颈挂式设备，部分 TWS 能力不适用 |
| 其他 HUAWEI / HONOR Earbuds | 可尝试扫描 | 未知型号不会强行注册全部 Handler；欢迎提交型号识别、能力和连接日志 |

---

## 正在招募测试者

如果你有上表中的任意型号，尤其是 **FreeBuds 5i / Pro 系列 / SE 系列 / FreeClip / FreeLace**，欢迎参与测试。

反馈时请尽量提供：

1. 耳机型号与固件版本
2. 手机型号、Android 版本 / ROM
3. App 版本号（v4.2.0 起日志会自动显示）
4. 哪些功能正常，哪些功能异常
5. 从应用内“分享日志”导出的日志文件
6. 如果是连接问题，请说明系统蓝牙里是否已经显示耳机已连接

反馈入口：

- GitHub Issues：<https://github.com/ct-yx/fxxkHilife/issues>
- Release 页面：<https://github.com/ct-yx/fxxkHilife/releases>

---

## 已知限制

- 目前底层控制依赖经典蓝牙 SPP；部分手机 ROM 可能限制后台蓝牙行为。
- 不同耳机固件对同一命令的响应可能不同；未实测型号会按保守能力表处理，部分功能需要单独验证。
- 电池、ANC、手势等能力会按型号过滤，但能力表仍需要更多真实设备校准。
- EQ Preset 已支持状态读取、选项展示、内置/已验证兼容预设写入和回读同步；Custom EQ 目前只展示耳机回报的自定义频段和保存状态，不写入未知自定义 payload。
- 双设备连接为 MVP：耳机侧双连状态可读写，但 Android 控制通道仍以单 active SPP session 为稳定路径；如手机蓝牙栈不允许同时稳定维护多个 SPP，应用会降级为系统连接状态展示 + 当前设备控制。
- 新 UI 使用 Flutter Engine、Dart AOT 和多 ABI 原生库；当前单 APK 体积会明显高于旧原生 UI，ABI 分包或按 ABI 发布仍是独立优化任务。
- 本项目不是官方 App，不保证覆盖官方 App 的所有功能。

---

## 构建

```bash
git clone https://github.com/ct-yx/fxxkHilife.git
cd fxxkHilife
cd flutter_ui && flutter pub get && cd ..
./gradlew :app:assembleDebug
```

分支和标签构建由 GitHub Actions 执行；开发构建从 Actions artifact 获取，正式版本从 Releases 获取。

---

## 法律、隐私与免责声明

项目原创代码按 [GPL-3.0-or-later](./LICENSE) 发布。完整的项目身份、许可证、逆向研究边界、设备和固件风险、更新下载、日志隐私、QQ 群规则、反馈授权、无担保和责任限制见 [`docs/LEGAL.md`](./docs/LEGAL.md)，英文版见 [`docs/LEGAL_EN.md`](./docs/LEGAL_EN.md)。

项目与 HUAWEI / HONOR 官方无关。分享诊断日志前请先检查并脱敏，其中可能包含耳机名称、固件、Bluetooth 地址、连接信息、异常堆栈以及用户主动开启原始帧调试后产生的协议十六进制数据。
