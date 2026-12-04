# 品牌迁移盘点

> 盘点日期：2026-12-04
> 分支：`codex/nexaudio-rebrand`

## 仓库规模

| 范围 | 文件数 | 说明 |
| --- | ---: | --- |
| Git 跟踪文件 | 708 | 包含应用、Flutter、文档、测试和固定研究快照 |
| 工作区文件 | 714 | `find` 统计，含 6 个被忽略文件；本地诊断/对话附件不进入提交 |
| 项目自有跟踪文件（排除研究快照和固定 UI 依赖） | 199 | 本轮品牌迁移的主要范围 |
| `reference/openfreebuds/` | 313 | GPL 研究快照，保持上游名称和版权边界 |
| `flutter_ui/vendor/prism_ui/` | 196 | 固定 UI 依赖，保持上游名称和许可证 |

工作区盘点发现的 `default.profraw`（LLVM 性能分析输出）、`对话历史记录.md`（含本地路径和历史隐私信息）、旧品牌社交封面和未用于正式发布的图标概念稿均已移出仓库工作区，不进入 Git。

## 品牌触点

| 区域 | 文件或入口 | 迁移策略 |
| --- | --- | --- |
| Android 显示身份 | `strings.xml`、通知、Quick Settings | 改为 NexAudio；包名保持不变 |
| Flutter 显示身份 | `brand.dart`、App 标题、设置页、法律页 | 使用统一品牌常量 |
| Android 工程身份 | `applicationId`、namespace、Kotlin package | 首轮保留，避免升级断裂 |
| 图标 | `docs/brand/`、`docs/icon-*.png`、`mipmap-*`、`generated_icons/` | 使用深色/浅色 NexAudio 图标；Android 默认沿用深色版本 |
| 网站 | `docs/index.html`、SEO、favicon、sitemap | 全新单页结构；支持深浅主题切换；旧 Pages URL 由 GitHub 重定向兼容 |
| 文档 | README、法律、第三方声明、当前开发日志 | 更新公开品牌，历史日志保留历史事实 |
| 发布 | `.github/workflows/build.yml`、脚本、artifact 名称 | 新产物使用 NexAudio；旧 Release URL 继续可访问 |
| 更新 | `UpdateRepository`、`docs/update.json` | 新仓库地址为主入口，旧仓库 Pages/Release 地址保留 fallback |
| GitHub 元数据 | 仓库名、描述、首页、Topics | 仓库已迁移到 `ct-yx/nexaudio`；默认分支保持不变 |

## 明确不替换

- `reference/openfreebuds/` 内的 OpenFreebuds、Huawei 和上游历史文本。
- `flutter_ui/vendor/prism_ui/` 内的上游包名、许可证和来源说明。
- `com.freebuds.controller`、Kotlin package 和 Flutter module identifiers。
- 旧版本历史日志中的历史发布文件名和旧仓库 URL；这些用于追溯，不代表当前品牌。

## 验收清单

```text
[x] 当前应用、通知、Flutter 标题显示 NexAudio
[x] 深色/浅色图标覆盖网站导航、favicon 和文档资产；Android 启动图标保留深色默认版本
[x] README、法律、第三方声明和当前日志不再把旧名当作当前产品名
[x] CI 配置的新产物使用 NexAudio 前缀
[x] 旧包名通过本分支云端构建；新仓库更新 URL 与旧地址 fallback 均已保留
[x] 旧名残留只存在于兼容 URL、通道标识、迁移配置、历史日志或第三方说明
[x] GitHub Actions 通过本分支 Flutter、静态契约、Gradle 测试和 APK 构建
```
