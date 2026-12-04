# NexAudio｜声域品牌规范

## 产品身份

```yaml
brandId: nexaudio
displayName: NexAudio
localizedName: 声域
descriptor: 开源多厂商耳机控制器
applicationId: com.freebuds.controller
repositorySlug: nexaudio
```

NexAudio 是面向多厂商耳机的开源 Android 控制器。品牌描述产品方向；兼容性必须按厂商、型号、固件和实测证据单独标注。

## 命名规则

- 对外产品名使用 `NexAudio`，中文说明使用 `声域`。
- 不把 Huawei、HONOR、FreeBuds、Buds 或其他厂商名称写进产品品牌。
- 厂商协议适配器继续使用厂商命名，例如 `HuaweiOpenFreebudsAdapter`，这是技术实现名称，不是品牌名称。
- `com.freebuds.controller` 和 `com.freebuds.controller.flutter_ui` 暂时保留，确保旧版 Android 安装可以升级。
- GitHub 仓库 slug 为 `nexaudio`；旧 `fxxkHilife` 地址保留为更新兼容 fallback。

## 视觉方向

- 主图形：抽象声波与连接节点，表达音频控制和设备连接。
- 主色：近黑表面 `#11100F`、暖白 `#FFF8E9`、橙色节点 `#D9894A`。
- 交互强调色使用单一橙色系；状态颜色继续使用语义色，不把品牌色当作错误或成功色。
- Flutter 使用 `brandAccentLight = #D9894A` 和 `brandAccentDark = #F2B37E` 作为主题种子；Android 原生主题同步使用同一组主色和近黑系统栏。
- 资源必须同时适用于深色和浅色背景；图形在 24dp、48dp、192px 和 1024px 尺寸下保持清晰。
- 网站采用内容优先、少装饰、低动画的布局；不使用多色极光、噪点或持续旋转作为主要视觉层。

## 资产

- Logo 源稿：[`docs/brand/nexaudio-mark.svg`](./brand/nexaudio-mark.svg)
- 深色主图标：[`docs/brand/nexaudio-icon-dark.png`](./brand/nexaudio-icon-dark.png)
- 浅色主图标：[`docs/brand/nexaudio-icon-light.png`](./brand/nexaudio-icon-light.png)，由深色正式图标逐像素反色生成；只反转 RGB，保留透明度
- Logo 浅色 SVG：[`docs/brand/nexaudio-mark-light.svg`](./brand/nexaudio-mark-light.svg) 使用同一套深色几何图形和 SVG 颜色反相滤镜，不单独手工改色
- 网站图标：`docs/icon-dark.png`、`docs/icon-light.png`、`docs/favicon-dark.png`、`docs/favicon-light.png`；浅色 PNG 逐像素反色对应深色 PNG，只反转 RGB 并保留透明度
- 测试群宣传主图：[`docs/brand/nexaudio-social-cover.png`](./brand/nexaudio-social-cover.png)（1200×630）
- Android 图标：`app/src/main/res/mipmap-*/ic_launcher.png`
- 生成图标预览：`generated_icons/ic_launcher_*.png`

## 发布和法律

- 许可证仍为 GPL-3.0-or-later。
- 所有厂商名称只用于兼容性说明，不表示授权、赞助、隶属或官方支持。
- 协议研究、日志分享、第三方许可证和设备风险以 [`docs/LEGAL.md`](./LEGAL.md) 为准。
- QQ 交流群 `1158933825` 用于使用交流、崩溃报告、兼容性反馈和功能建议。
