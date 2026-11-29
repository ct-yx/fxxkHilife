# 多厂商耳机开源实现与逆向成果调研

> 调研日期：2026-11-29
>
> 目的：为 Android 多厂商耳机控制路线筛选已有软件实现和逆向成果。本文只记录公开仓库、协议文档和维护者明确的实测信息，不把“型号表存在”当成真机支持，也不把桌面端代码直接当成 Android 已适配。

## 项目形态和兼容判断

本次筛选同时纳入已经做成软件的仓库，按下面三类记录，避免把“有协议资料”和“能直接接入本项目”混为一谈：

| 形态 | 例子 | 可以提供什么 | 不能直接证明什么 |
| --- | --- | --- | --- |
| 可运行客户端 | Android、Windows、Linux 或 macOS 应用 | 连接流程、协议实现、设备识别、能力过滤和真实设备反馈 | 不能证明同一代码可直接放进本项目的 Android 架构；桌面传输层仍需重写或移植 |
| 协议库/驱动 | 独立 Rust/Go/C++/Kotlin 协议库、Bluetooth transport | 帧格式、命令、状态解析和测试向量 | 不能证明 UI、权限、后台连接和目标 Android 版本已经可用 |
| 逆向资料/单机工具 | 抓包笔记、无许可证代码、单型号脚本 | 研究协议和寻找测试设备的线索 | 不能作为可复制代码、通用型号支持或已发布适配器 |

兼容范围按证据排序：可运行 Android 客户端 + 明确许可证 + 真机回读最高；可运行桌面客户端可以进入候选，但必须单独验证 Android transport；只有逆向资料的项目先进入研究卡，不在 UI 中显示为“已支持”。

## 结论摘要

当前最适合介入的厂商顺序：

1. **P0：Samsung Galaxy Buds、Soundcore、QCY**
2. **P1：SOUNDPEATS、OPPO/一加/realme、Sony、AirPods/Beats、漫步者**
3. **P2：Rose Technics（弱水时砂）、Baseus、JBL、Bose、Nothing/CMF、Pixel Buds、Sennheiser、Jabra、vivo/iQOO、小米/Redmi、Haylou、魅族**

P0 的共同点是有可运行软件、协议资料和相对清晰的传输方式。P1 已有 Android 或成熟桌面软件，可以在取得设备后介入，但仍需把型号能力和写后回读做成门禁。P2 目前适合建立研究卡片和招募设备，不适合马上承诺“已支持”。

## 调研快照（用于复核来源）

下表记录本次调研读取到的默认分支 HEAD。实施前应重新核对，因为上游会继续变化。

| 项目 | 形态 | 分支 HEAD | 许可证事实 | 一手入口 |
| --- | --- | --- | --- | --- |
| GalaxyBudsClient | Android/桌面客户端 | [`85dfc8b`](https://github.com/timschneeb/GalaxyBudsClient/commit/85dfc8bb39fc45d3c30ecf71ab2c663fb1d41729) | GPL-3.0 | [仓库](https://github.com/timschneeb/GalaxyBudsClient) |
| OpenSCQ30 | Android/桌面客户端 | [`c941bc4`](https://github.com/Oppzippy/OpenSCQ30/commit/c941bc465786e8ec8d66367efb263e3df62ed9d4) | GPL-3.0 | [仓库](https://github.com/Oppzippy/OpenSCQ30) |
| OpenQCY | Android Flutter 客户端 | [`4e09a38`](https://github.com/HttpKiwi/OpenQCY/commit/4e09a38d828f3065fe8d905955f6ee15f91898d1) | GitHub API 为 `NOASSERTION`；仓库 `LICENSE` 和 README 声明 MIT；Quicky 无许可证 | [OpenQCY](https://github.com/HttpKiwi/OpenQCY) / [Quicky](https://github.com/hui1601/Quicky) |
| OpenPeats | Android/桌面客户端 + 协议实现 | [`3d029db`](https://github.com/Wasabules/OpenPeats/commit/3d029db5cfc3c5ba86aaf18653fd27cfc94d40af) | MIT | [仓库](https://github.com/Wasabules/OpenPeats) |
| EncoDeck | Windows 客户端 | [`f439895`](https://github.com/TIANLI0/EncoDeck/commit/f4398957f437079a0db2a18bc7759ce507590669) | GPL-3.0 | [仓库](https://github.com/TIANLI0/EncoDeck) |
| QuickBuds | Android/Windows/Linux 客户端 | [`352f268`](https://github.com/spizganed/QuickBuds/commit/352f26831d94e5d26943af4d8bd8d69e7d538a83) | GPL-3.0 | [仓库](https://github.com/spizganed/QuickBuds) |
| EdifierCtrl | Android/桌面客户端 + Rust 协议核心 | [`46311a2`](https://github.com/azazo1/EdifierCtrl/commit/46311a244fb8149708079b253fd04b1aeef66c8c) | MIT | [仓库](https://github.com/azazo1/EdifierCtrl) |
| Quicky | 协议资料/Go 工具 | [`d13c68f`](https://github.com/hui1601/Quicky/commit/d13c68f08a6c8b031083eede968fb443824c7af0) | 无 LICENSE | [仓库](https://github.com/hui1601/Quicky) |
| Enn（弱水时砂） | Android 客户端/协议参考 | [`c14b348`](https://github.com/wg2038/enn/commit/c14b3485448644f255878a7e6da1af060b02284b) | 无 LICENSE | [仓库](https://github.com/wg2038/enn) |
| RosePods（弱水时砂） | Android LSPosed/HyperOS 模块 | [`ac28d98`](https://github.com/shiwushuifeng/RosePods/commit/ac28d98f4edbfbf4dd4b2851cde56e99a2c975bb) | README/LICENSE 声明 GPL-3.0 | [仓库](https://github.com/shiwushuifeng/RosePods) |
| PairFree | Android/Windows 客户端 | [`643a992`](https://github.com/Omega-Destroyer/PairFree/commit/643a992a3025d393d800dba4c6dc2008077f05c6) | GPL-3.0-or-later | [仓库](https://github.com/Omega-Destroyer/PairFree) |
| OpenPods | Android 客户端 | [`9cd8008`](https://github.com/adolfintel/OpenPods/commit/9cd800875f594fa6eb7325dd33d9216c476a5782) | GPL-3.0 | [仓库](https://github.com/adolfintel/OpenPods) |
| PodTide | Android 客户端 | [`5e95385`](https://github.com/Stormlyd/PodTide/commit/5e9538519a2a0b9f2ce0a3863461c06f89d7d492) | GPL-3.0 | [仓库](https://github.com/Stormlyd/PodTide) |
| bosectl | Linux CLI/协议实现 | [`d712d95`](https://github.com/aaronsb/bosectl/commit/d712d959030cb283b15459878fdf49427c96b400) | MIT | [仓库](https://github.com/aaronsb/bosectl) |
| Haylou S30 Pro | Windows 单型号工具 | [`b87d65c`](https://github.com/revolutedigital/haylou-s30-pro-windows/commit/b87d65ca7f1699bee293ed8151c9a13054a656cf) | MIT | [仓库](https://github.com/revolutedigital/haylou-s30-pro-windows) |

## 证据等级

| 等级 | 含义 |
| --- | --- |
| A | 有可运行实现、协议/命令资料、许可证清楚，并且仓库明确记录真实设备验证 |
| B | 有可运行实现和协议资料，但 Android、型号覆盖或真实设备证据不完整 |
| C | 只有抓包、协议笔记、单型号工具或无许可证项目；可用于研究，不能直接移植 |
| D | 只有型号列表、零散线索或没有可核验的公开协议成果 |

## 首选候选

### 1. Samsung Galaxy Buds — P0 / A

- 主要项目：[GalaxyBudsClient](https://github.com/timschneeb/GalaxyBudsClient)
- 许可证：GPL-3.0；仓库约 5.4k stars，包含 `GalaxyBudsClient.Android`，README 明确列出 Windows、macOS、Linux、Android。
- 一手协议资料：仓库中的 [`GalaxyBudsRFCommProtocol.md`](https://github.com/timschneeb/GalaxyBudsClient/blob/master/GalaxyBudsRFCommProtocol.md) 和 Galaxy Buds Plus 协议笔记；README 说明协议来自 RFCOMM/SPP 分析以及官方 Android 应用分析。
- 能力证据：电量、诊断、隐藏信息、长按动作、固件相关能力等；型号覆盖从 Buds、Buds+、Live、Pro、Buds2 Pro 等持续扩展。
- Android 可移植性：高。仓库已有 Android 工程，但当前 Android 版本是独立商业发布，不能把商业 APK 当成可复用依赖；应复用 GPL 源码中许可允许的协议实现，保留归属和完整许可证。
- 风险：协议和固件能力按型号变化；固件刷写/降级属于高风险功能，本项目第一阶段只做读状态和普通控制。

### 2. Soundcore（Anker）— P0 / A

- 主要项目：[OpenSCQ30](https://github.com/Oppzippy/OpenSCQ30)
- 许可证：GPL-3.0；仓库约 600 stars，活跃维护，README 明确标注 Android、Windows、Linux 已支持。
- 覆盖证据：README 列出大量型号和内部型号号，包括 Q20i、Q30、Q35、Space Q45、Liberty 系列、P40i、Liberty 5、Sleep A30 等。
- 能力证据：项目目标是控制耳机和耳塞设置，Android 工程包含连接、设置、通知、Widget 和测试；仓库有 Android instrumentation tests。具体能力按型号表开放，不能由品牌名推断。
- Android 可移植性：高。实现使用 Kotlin/Android，且协议核心与 UI 已有分层；适合抽取为本项目的第二协议适配器。
- 风险：GPL-3.0 与本项目 GPL-3.0-or-later 兼容性需要逐文件记录；不能直接复制生成表或图标而不保留第三方声明。优先只移植协议核心和测试向量。

### 3. QCY — P0 / B+

- 协议资料：[Quicky](https://github.com/hui1601/Quicky)
- Android 实现：[OpenQCY](https://github.com/HttpKiwi/OpenQCY)
- 许可证：GitHub API 对 OpenQCY 返回 `NOASSERTION`，但仓库自身 `LICENSE` 和 README 声明 MIT；Quicky 仓库没有 `LICENSE`，因此 Quicky 的 Go 源码默认仍受版权保护，不能直接复制。OpenQCY 明确只复用其公开协议说明，并提醒这一点。
- 传输和能力：BLE GATT；Quicky README 明确记录厂商 ID `0x521c`、199 个型号、40+ 命令，包含电量、ANC、EQ、按键、佩戴、游戏模式、双设备等。OpenQCY 是 Flutter Android 客户端，支持 MeloBuds Pro 及匹配厂商 ID 的设备。
- Android 可移植性：高。建议以 OpenQCY 的 MIT 客户端结构和 Quicky 的协议文档为基础，重新实现 Kotlin/Dart 协议层；不得把无许可证的 Quicky 源码当作可复制代码。
- 风险：QCY 型号和芯片平台差异很大，厂商 ID 只能用于发现，不能保证命令兼容。

## P1 候选

### 4. AirPods / Beats — P1 / A-

- Android 项目：[OpenPods](https://github.com/adolfintel/OpenPods)、[PodTide](https://github.com/Stormlyd/PodTide)；跨厂商入口：[PairFree](https://github.com/Omega-Destroyer/PairFree)。
- 许可证：OpenPods、PodTide 为 GPL-3.0；PairFree 为 GPL-3.0-or-later。AirPods 协议资料还来自 PairFree credits 中列出的 LibrePods（GPL-3.0-or-later）和 MagicPodsCore（GPL-3.0）。
- 能力证据：OpenPods README 明确支持多代 AirPods、AirPods Pro/Max、Beats，并提供 Android 通知、电量、佩戴等能力；PodTide README 明确记录 AAP 协议、ANC/通透/自适应、EQ、手势、佩戴、头部手势等更深功能，但 Android 版本和权限要求很高，必须按实际系统版本复测。
- Android 可移植性：高，但 Apple Accessory Protocol 和系统蓝牙权限受 Android 版本约束。PairFree README 明确写出 AirPods 需要 Android 17，或少量已开放设置通道的 Android 16 设备；不能按旧 API19/26 经验承诺兼容。
- 风险：不要将 Apple 的厂商名称、固件或密钥当作项目资产；只复用许可证允许的独立协议实现，并把 AirPods 的通道可用性作为设备门禁。

### 5. SOUNDPEATS — P1 / A-

- 主要项目：[OpenPeats](https://github.com/Wasabules/OpenPeats)
- 许可证：MIT；仓库同时提供 Go 桌面端、Kotlin Android 客户端和命令行 probe。
- 真实验证：README 明确写明在 SOUNDPEATS H3、固件 `S5_20250605_V0.4.9` 上验证，并随后在 Windows 和 Android 验证。
- 协议和能力：Bluetooth Classic RFCOMM/SPP；协议单独写在 `PROTOCOL.md`，实现包含 ANC/通透及子模式、5/8/10 段参数 EQ、LDAC/多点、三路电量、游戏模式、LE Audio、触控锁定、语音提示等。功能按设备响应动态降级。
- Android 可移植性：高。Kotlin 协议实现可以直接作为实现参考，但仍应改造成本项目的 `EarbudAdapter`，不要把 Compose 页面带入新 UI。
- 风险：目前完整验证设备集中在 H3；其他型号属于协议推断或待反馈。

### 6. OPPO / OnePlus / realme — P1 / B

- 主要资料：[OppoPods](https://github.com/Leaf-lsgtky/OppoPods)、[OppoPodsManager](https://github.com/Zhaoyi-ya/OppoPodsManager)、[QuickBuds](https://github.com/spizganed/QuickBuds)、[EncoDeck](https://github.com/TIANLI0/EncoDeck)。
- 许可证：OppoPods/QuickBuds/EncoDeck 标注 GPL-3.0；OppoPodsManager 的 GitHub API 未识别标准许可证，不能直接复制其代码，需单独核对仓库声明。
- 能力和验证：EncoDeck 是 Windows WinUI 3，多品牌但以 OPPO Enco X4 为主要真机设备；README 明确记录电量、佩戴、ANC/档位、EQ、空间音频、手势、双设备，以及大量 OPPO/一加/realme 型号配置。QuickBuds 目标是 Android、Windows、Linux，并明确支持 OPPO/一加/realme 和 Soundcore，但具体型号仍需真机确认。
- Android 可移植性：中高。协议资料和型号表较完整，但 EncoDeck 的 WinRT/Windows Bluetooth 传输不能直接复用；应优先从 OppoPods 的 Android/Xposed 代码和 QuickBuds 的 Android transport 提炼协议边界。
- 风险：部分项目把厂商协议接入系统或 Xposed，不能把系统注入逻辑当作普通 Android App 依赖。

### 7. Sony — P1 / B

- 主参考：[mos9527/SonyHeadphonesClient](https://github.com/mos9527/SonyHeadphonesClient)
- 许可证：MIT；约 350 stars，仓库仍在更新，定位是跨平台 Sony Sound Connect 实现。
- 补充参考：[Plutoberth/SonyHeadphonesClient](https://github.com/Plutoberth/SonyHeadphonesClient)，MIT，但已归档；其 README 记录 WH-1000XM3、部分 XM4、MDR-XB950BT 的协议和抓包方法。
- Android 可移植性：中。当前主仓库是 C++ 跨平台库，协议可参考，Android RFCOMM/BLE transport 需要自行实现。Sony 的不同产品线可能使用 Classic RFCOMM 或 BLE 控制通道。
- 能力：ANC/环境声、VPT/声场等在旧项目中有明确实现；电量、EQ 和更多新型号能力应以主仓库和真实报告为准。
- 风险：归档项目只能作为历史协议资料；不要把其“支持更多型号”的 fork 当成已审核事实。

### 8. 漫步者（Edifier）— P1 / B+

- 主要项目：[EdifierCtrl](https://github.com/azazo1/EdifierCtrl)，MIT；仓库包含 Rust 协议核心、Android Bluetooth 层、JNI/FFI，以及 Android Jetpack Compose、Windows、Linux、macOS 客户端。
- 当前快照：`main` HEAD 为 [`46311a2`](https://github.com/azazo1/EdifierCtrl/commit/46311a244fb8149708079b253fd04b1aeef66c8c)；README 说明首批档案包含 `W820NB`、`W820NB Double Gold`、`W200BT Plus` 和 `Generic Device`。
- 能力证据：[`docs/protocol.md`](https://github.com/azazo1/EdifierCtrl/blob/46311a244fb8149708079b253fd04b1aeef66c8c/docs/protocol.md) 明确包含标准/降噪/通透模式、通透音量、音效、LDAC、游戏模式、提示音量、定时关机、电量、固件和名称查询；[`profile.rs`](https://github.com/azazo1/EdifierCtrl/blob/46311a244fb8149708079b253fd04b1aeef66c8c/crates/edifier-protocol/src/profile.rs) 的设备档案会隐藏不支持能力，例如 `W200BT Plus` 隐藏降噪、通透、LDAC、游戏模式等，`W820NB` 隐藏音效和控制设置。这正是本项目需要采用的“按型号能力过滤”方式。
- Android 可移植性：高于单纯桌面项目；[`docs/android.md`](https://github.com/azazo1/EdifierCtrl/blob/46311a244fb8149708079b253fd04b1aeef66c8c/docs/android.md) 说明其 Android 控制通道使用经典蓝牙，适合研究 Bluetooth transport、JNI 边界和能力模型。但其 Rust 核心、Android 会话和 Compose 页面仍需按本项目的 `VendorAdapter`/`DeviceControlApi` 重写接入，不能把页面直接带入新 UI。
- 证据边界：仓库有可运行 Android 工程和协议实现，但当前公开资料只覆盖首批档案，其他漫步者型号不能由品牌名或型号表自动推断。进入生产前仍需至少一台真实设备完成连接、状态读取和一个控制项写后回读。
- 补充资料：[EncoDeck](https://github.com/TIANLI0/EncoDeck) 的漫步者配置可作为型号线索；[BudsLink-Windows](https://github.com/Wang2035/BudsLink-Windows) 无标准许可证，不能作为代码依赖。

## P2 候选和资料型项目

### Rose Technics / 弱水时砂 — P2（研究）/ C+

> **弱水时砂不是 Shokz。** 本调研确认的英文对应是 **Rose Technics / RoseLink / ROSE Ceramics**；没有证据表明它属于 Shokz，也不能按 Shokz 的协议或品牌归类。

- 主要项目：[wg2038/enn](https://github.com/wg2038/enn)
- 许可证：GitHub 未识别许可证，仓库没有 `LICENSE`。README 说可以参考协议，但这不等于授予代码复制或衍生分发权。
- 实测和覆盖：作者明确只在 **琉璃 U（CERAMICS-U）** 完整验证；README 声称降噪档位、10 段 EQ、手势、提示音、推力增益可用，其他 Earfree、琉璃 X、Astro 只是理论通用、未验证。项目 v0.1，作者表示可能不再维护。
- 协议：Classic SPP 优先，尝试 RFCOMM channel 6，备用 UUID `0cf12d31-fac3-4553-bd80-d6832e7b3931` 和标准 SPP UUID；BLE 备用特征包含 `00f1`/`1001`。README 给出 FF/DD 帧、模块 ID、ANC、EQ、电量、手势、低延迟、LDAC、双设备等资料。
- 相关项目：[RosePods](https://github.com/shiwushuifeng/RosePods) 是 GPL-3.0 的 LSPosed/HyperOS 系统集成模块，目标同样是 CERAMICS-U；[openbuds-battery](https://github.com/YLXYH/openbuds-battery) 是 MIT 的电量工具，仅在 Furina 和 BudsFeel MK2 测试，并明确没有后续维护计划。
- Android 可移植性：协议层中等，但 `RosePods` 的系统集成需要 LSPosed/HyperOS/Xposed，不能作为普通 Android 控制器直接接入；`enn` 的本地 SPP/BLE 代码更适合作为协议参考。
- 介入建议：先取得 `enn` 作者对代码复用的明确许可，或只按公开协议资料独立重写；第一目标限定为 CERAMICS-U 读状态、ANC 和 EQ，不能宣称全系列支持。

### Baseus

- [baseus-desktop](https://github.com/elaxptr/baseus-desktop)（MIT）是 Windows/Linux BLE 客户端，BP1 Pro 与 BP1 Ultra 已验证，提供 L/R/盒电量、ANC 模式和强度、EQ、游戏模式；协议文档和 Frida 捕获脚本齐全。
- [bp1pro-linux](https://github.com/ryann-g/bp1pro-linux)（MIT）针对 BP1 Pro 的 Classic SPP，README 给出逐帧来源、ANC、EQ、8D、佩戴、手势、电量和低延迟。
- Android 可移植性：中。BLE/SPP 协议证据强，但当前没有成熟 Android 客户端；适合先做 BP1 Pro/Ultra 适配器原型。

### 小米 / Redmi

- 目前没有找到许可证清楚、维护活跃且面向 Android 的通用小米耳机协议实现。
- [RedmiBudsControl](https://github.com/killsng/RedmiBudsControl) 是 macOS 项目，只有约 1 star，GitHub 未识别许可证，不能直接移植。
- EncoDeck 的兼容性表列出小米/Redmi 协议和型号配置，但它是 Windows GPL-3.0 项目，且 README 明确大部分型号未真机验证。可作为研究线索，不作为现成 Android 适配器。

### vivo / iQOO

- EncoDeck 的兼容性表列出约 43 款 vivo/iQOO 型号，部分使用 BLE，并称 TWS 3e/TWS 5 有社区真机记录；EncoDeck 自身未完成这些型号的真机验证。
- 没有找到许可证清楚、独立且可直接移植的 Android 协议库。当前应标为 **协议线索 / 待设备**。

### JBL

- PairFree 的 GPL-3.0 README 记录 JBL 支持，并引用 [JblTray](https://github.com/emperorbug46/JblTray)（MIT）的 Tune Flex 2 抓包资料和 [JBL-Headphones-App](https://github.com/FajkPes/JBL-Headphones-App) 的 Tune 720BT 回复记录。
- 这些资料覆盖噪声模式、电量等，但没有成熟独立 Android 适配器；先按 P2 协议研究处理。

### Bose

- [bosectl](https://github.com/aaronsb/bosectl)（MIT）明确记录 Bose QC Ultra 2 的逆向 BMAP 协议；PairFree 的 Bose 页面和代码进一步记录多个型号。
- 现有成熟实现主要是 Linux/桌面端，Android transport 和型号覆盖仍需自行验证，暂列 P2。

### Nothing / CMF、Pixel Buds、Sennheiser、Jabra

- PairFree（GPL-3.0-or-later）提供这些厂商的统一 Android/Windows 实现和设备页面，是当前最完整的资料入口。
- 其 README 的 credits 明确列出：Nothing 使用 `nada`/`nadamas`（MIT）资料，Pixel Buds 使用 `pbpctrl`（MIT）和 OpenControl（AGPL-3.0）资料，Sony 使用 Gadgetbridge 资料，Bose 使用 `bosectl`，JBL 使用 `JblTray`。
- 结论：PairFree 适合作为协议和能力矩阵参考；若直接移植其代码，必须按 GPL-3.0-or-later 处理，并逐项保留第三方许可证。当前没有必要在本项目同时启动这几条线。

### Haylou

- [haylou-s30-pro-windows](https://github.com/revolutedigital/haylou-s30-pro-windows)（MIT）是针对 Haylou S30 Pro 的 Windows BLE 逆向工具，覆盖 ANC/通透、游戏模式、电量和媒体控制。
- 没有发现成熟 Android 实现或跨型号协议库，暂列 P2 单型号研究。

### 魅族

- 本次 GitHub 一手检索没有找到许可证清楚、维护活跃、包含耳机 BLE/SPP 协议实现的项目。
- 当前应标为 **暂无可直接复用基础**。后续如有具体型号，先收集官方 App 的 BLE GATT 服务、特征 UUID、读写帧和设备报告，再决定是否介入。

## 能力粒度矩阵

符号说明：`yes` = 项目明确实现或文档明确支持；`model` = 型号/固件决定；`unknown` = 有资料但当前证据不足；`unsupported` = 该项目明确不提供或当前协议未覆盖；`—` = 没有足够资料，不应推断。矩阵只做摘要，进入适配器时还必须把每个域的 `read`、`write`、`readback` 分开记录。

| 厂商/协议入口 | noiseControlModes | noiseCancellationLevel | transparencyLevel | adaptive / wind / voice | battery | wear | gesture | EQ | lowLatency | multipoint | Android 可移植性 / 证据 |
| --- | --- | --- | --- | --- | --- | --- | --- | --- | --- | --- | --- |
| Samsung Galaxy Buds / GalaxyBudsClient | yes（off/ANC/ambient，model） | model | model | model；adaptive/voice unknown | yes | model | yes（touch/hold） | yes（preset） | yes（model/game） | yes（model） | 高；GPL-3.0，Android 工程 + RFCOMM 协议笔记，A |
| Soundcore / OpenSCQ30 | model | model | model | model | yes | model | model | yes | yes（game） | model | 高；GPL-3.0，Android 工程和测试，A |
| AirPods/Beats / OpenPods、PodTide、PairFree | yes（off/ANC/transparency/adaptive，model） | model | model | adaptive/voice/head gestures model；wind unknown | yes | yes | yes | yes（preset/custom，model） | unknown | model | 高但受 Android 版本/系统通道限制；GPL-3.0 系列，A- |
| QCY / Quicky + OpenQCY | yes（ANC/ambient/off，model） | model | model | adaptive/wind/voice unknown | yes | yes（model） | yes | yes（preset/parametric） | yes（game） | yes（model） | 高；BLE GATT，OpenQCY MIT；Quicky 无许可证，B+ |
| SOUNDPEATS / OpenPeats | yes（off/ANC/transparency/submodes） | model | yes（levels） | adaptive model；wind/voice unknown | yes | unknown | yes（touch） | yes（parametric） | yes（game） | yes | 高；SPP，MIT，H3 Android 实测，A- |
| OPPO/OnePlus/realme / OppoPods、QuickBuds、EncoDeck | yes | yes（model） | yes（model） | yes（adaptive/voice，model） | yes | yes（model） | yes | yes | yes（game） | yes（model） | 中高；SPP/BLE，桌面/部分 Android，B |
| Sony / mos9527、Gadgetbridge 资料 | yes（ANC/ambient/off） | model | model | model；adaptive/voice model | model | model | model | yes（preset/custom，model） | unknown | yes（model） | 中；MIT 主库，Android transport 待做，B |
| Rose Technics / enn | yes（7 类模式，CERAMICS-U） | yes（3 levels） | yes（3 levels） | yes（adaptive/wind/voice fields，model） | yes | unknown | yes | yes（10-band） | yes | yes | 中；SPP/BLE，v0.1 无许可证，单机实测，C+ |
| Baseus / baseus-desktop、bp1pro-linux | yes（off/ANC/transparency） | yes（model） | yes | wind/spatial model；voice unknown | yes | yes（BP1 Pro） | yes（BP1 Pro） | yes | yes | unknown | 中；BLE/SPP，MIT，桌面真机，B |
| JBL / PairFree + JblTray | model | model | model | adaptive/wind/voice model | yes | model | model | model | model | model | 中低；资料和桌面实现，P2 |
| Bose / bosectl + PairFree | yes（quiet/aware） | unknown | unknown | model | yes | unknown | unknown | model | unknown | yes（model） | 中低；MIT BMAP + GPL 资料，P2 |
| Xiaomi/Redmi | unknown | unknown | unknown | unknown | unknown | unknown | unknown | unknown | unknown | unknown | 低；仅桌面/零散线索，无成熟 Android 基础 |
| vivo/iQOO | model（EncoDeck） | unknown | unknown | unknown | yes（部分） | model | model | model | model | model | 低中；协议移植/社区记录，未由 EncoDeck 真机验证 |
| Edifier / EdifierCtrl | yes（normal/reduction/ambient，profile） | unknown/unsupported（当前协议未定义通用等级） | unknown；通透音量是独立域 | unknown（profile） | yes（profile） | model | model | yes（sound effect，profile） | yes（game，profile） | unknown | 中高；MIT，多平台软件 + Rust 协议核心，Android Classic Bluetooth，B+ |
| Nothing/CMF | model（PairFree） | model | model | model | yes | model | model | yes | model | model | 中；PairFree GPL 代码，需单独移植 |
| Pixel Buds | model（PairFree） | model | model | unknown | yes | model | model | yes（model） | unknown | model | 中；pbpctrl MIT/OpenControl AGPL 资料，P2 |
| Sennheiser | model（PairFree） | model | model | model | yes | model | model | yes | model | yes（model） | 中；主要由 PairFree/资料支撑，P2 |
| Jabra | model（PairFree） | model | model | unknown | yes | model | model | model | unknown | model | 中低；PairFree 和少量 BLE 资料，P2 |
| Haylou S30 Pro | yes（ANC/transparency） | unknown | unknown | unknown | yes | unknown | unknown | unknown | yes（game） | unknown | 低；MIT Windows BLE 单型号，P2 |
| 魅族 | unknown | unknown | unknown | unknown | unknown | unknown | unknown | unknown | unknown | unknown | 低；本次未找到可复用公开成果 |

## ANC、通透和环境声的能力粒度

“支持 ANC”不能作为一个总开关来表示所有耳机。每个型号的能力卡至少拆成以下独立域，并分别记录 `read`、`write`、`readback`：

```yaml
noiseControlModes:       # off / cancellation / awareness / normal 等模式
noiseCancellationLevel:  # 只属于 cancellation 模式
transparencyLevel:       # 只属于 awareness / ambient 模式
adaptiveMode:             # 自适应降噪或自适应环境声
windNoiseMode:            # 风噪抑制
voiceBoostMode:           # 人声增强
```

能力域本身使用 `unsupported`、`unknown` 或已确认支持三种状态；已确认支持的域再分别记录 `read`、`write`、`readback`。模式存在不代表该模式有等级；有降噪模式也不代表存在降噪等级；通透等级和降噪等级不能共用同一个选项列表。设备没有对应域时，适配器返回 `unsupported`，UI 隐藏该控件；证据为 `unknown` 时显示未验证状态且不发送猜测命令。只有写入后收到设备回报，`write` 才能升级为 `readback: yes`。

例如只有通透模式的耳机可以是：

```yaml
noiseControlModes: { values: [normal, awareness], read: yes, write: yes, readback: yes }
noiseCancellationLevel: { status: unsupported }
transparencyLevel: { values: [low, high], read: yes, write: yes, readback: yes }
```

没有降噪或环境声控制的型号不应伪造 `off`、`ANC` 或“降噪强度”选项。漫步者 `W200BT Plus` 在 `EdifierCtrl` 的档案中隐藏 `Noise` 和 `AmbientSound`，就是这种能力过滤的直接例子。

## 许可证和复用边界

1. **GPL-3.0/GPL-3.0-or-later 项目**（GalaxyBudsClient、OpenSCQ30、PairFree、OpenPeats 以外的 GPL 项目、OppoPods、EncoDeck、RosePods）可以作为源码研究或在满足 GPL 义务的前提下移植；必须保留版权、许可证、修改标记和对应源码提供方式。
2. **MIT 项目**（Sony 主库、OpenPeats、OpenQCY、Baseus Desktop、bosectl、openbuds-battery 等）允许较宽松复用，但仍需保留版权和许可证文本。
3. **无 LICENSE 的项目**（Quicky、enn、OppoPodsManager 等）只能把公开协议描述作为研究输入；没有作者明确许可前，不复制其代码、表格、图片或测试资产。
4. **Xposed/LSPosed 项目**（RosePods、部分 OppoPods/FIIL 模块）依赖系统注入和特定 ROM，不能当普通 Android App 的通用后端。
5. 官方 APK、反编译代码、固件、密钥和用户抓包中含有的个人数据不进入本项目；新适配器只保留独立实现、协议事实、脱敏测试向量和许可证信息。

## 建议的介入顺序

### P0：先做可落地的第二批适配器

1. **Galaxy Buds**：优先提炼 RFCOMM/SPP transport、帧编解码、型号和能力表。
2. **Soundcore**：优先提炼 OpenSCQ30 的 Android 连接层、设备识别和能力过滤。
3. **QCY**：用 OpenQCY 的 MIT Android 实现搭 BLE GATT transport；Quicky 只引用协议资料，先从 MeloBuds Pro 做真实设备门禁。

### P1：协议已足够，但需要移植或设备

1. **SOUNDPEATS H3**：OpenPeats 已有 Android 和真机证据，适合直接建立第二类 BLE/SPP 适配器。
2. **OPPO/一加/realme**：先研究 OppoPods/QuickBuds 的 Android 路径，再从 EncoDeck 的型号表挑一台有设备的型号。
3. **Sony**：以 MIT 的 mos9527 主库为事实来源，单独实现 Android RFCOMM/BLE transport；先选一个明确有真机的 XM 型号。
4. **漫步者**：以 `EdifierCtrl` 的 MIT Rust 协议核心和 Android transport 为参考，先选择 W820NB 或 W200BT Plus 之一，验证“有/无噪声控制域”的 UI 过滤和写后回读。

### P2：先建立研究卡片，不承诺支持

- **Rose Technics/弱水时砂**：先取得 `enn` 代码复用许可；若无许可，独立重写 CERAMICS-U 协议。补充 Furina/BudsFeel 只读电量适配。
- **Baseus**：从 BP1 Pro/Ultra 的 MIT 桌面协议开始，等待 Android 真机。
- **JBL、Bose、Nothing/CMF、Pixel Buds、Sennheiser、Jabra**：以 PairFree 和各自协议资料为基线，等测试者和 Android transport 证据。
- **小米/Redmi、vivo/iQOO、Haylou、魅族**：优先收集具体型号和官方 App 的脱敏协议报告；目前不足以做通用厂商适配器。

## 下一步验证门禁

每个厂商先创建独立 `VendorAdapter` 研究卡，只有满足以下条件才进入生产代码：

```text
协议传输已确认（SPP/RFCOMM 或 BLE GATT）
型号识别可重复
至少 battery + 一个控制项完成读回
至少一台真实 Android 设备通过连接/断开/重连
许可证和第三方归属已登记
危险写操作（OTA/刷写/恢复出厂）默认关闭
```

来源均为公开一手仓库和其 README/协议文档；仓库 star 数、更新时间和型号覆盖会变化，实施前应再次核对当前提交、许可证文件和真实设备报告。
