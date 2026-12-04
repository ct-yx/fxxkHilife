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
- 图标取色：近黑 `#121110`、暖白 `#F9F1E6`、橙色节点 `#C87F52`，均来自原始 PNG 的主色；应用界面强调色仍使用独立的暖橙主题令牌。
- 交互强调色使用单一橙色系；状态颜色继续使用语义色，不把品牌色当作错误或成功色。
- Flutter 使用 `brandAccentLight = #D9894A` 和 `brandAccentDark = #F2B37E` 作为主题种子；Android 原生主题同步使用同一组主色和近黑系统栏。
- 资源必须同时适用于深色和浅色背景；图形在 24dp、48dp、192px 和 1024px 尺寸下保持清晰。
- 网站采用内容优先、少装饰、低动画的布局；不使用多色极光、噪点或持续旋转作为主要视觉层。

## 资产

- Logo 源稿：[`docs/brand/nexaudio-mark.svg`](./brand/nexaudio-mark.svg)
- 深色主图标：[`docs/brand/nexaudio-icon-dark.png`](./brand/nexaudio-icon-dark.png)
- 浅色主图标：[`docs/brand/nexaudio-icon-light.png`](./brand/nexaudio-icon-light.png)，依据原始 PNG 拟合生成；背景和耳机波形交换近黑与暖白，橙色节点保持不变
- Logo 浅色 SVG：[`docs/brand/nexaudio-mark-light.svg`](./brand/nexaudio-mark-light.svg) 使用原始 PNG 拟合的三块耳机轮廓和节点坐标，不重新手动画位置
- 网站图标：`docs/icon-dark.png`、`docs/icon-light.png`、`docs/favicon-dark.png`、`docs/favicon-light.png`；均由清理透明边缘后的主图标按同一主题规则导出
- 图标生成脚本：[`scripts/generate_brand_icons.py`](../scripts/generate_brand_icons.py)，保留原始 PNG 的几何基准、暖白/近黑色调和橙色节点
- 测试群宣传主图：[`docs/brand/nexaudio-social-cover.png`](./brand/nexaudio-social-cover.png)（1200×630）
- Android 图标：`app/src/main/res/mipmap-*/ic_launcher.png`
- 生成图标预览：`generated_icons/ic_launcher_*.png`

## 发布和法律

- 许可证仍为 GPL-3.0-or-later。
- 所有厂商名称只用于兼容性说明，不表示授权、赞助、隶属或官方支持。
- 协议研究、日志分享、第三方许可证和设备风险以 [`docs/LEGAL.md`](./LEGAL.md) 为准。
- QQ 交流群 `1158933825` 用于使用交流、崩溃报告、兼容性反馈和功能建议。
