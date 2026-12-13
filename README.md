# 广州地铁装饰方块模组（Guangzhou Metro Deco）

Fabric 1.20.1 / Java 17 / 适配 MTR 4.0.x 的装饰方块模组。

## 三分钟拿到 jar（不用装任何软件）

1. 在 GitHub 上新建一个**空仓库**（不要勾 README / .gitignore / LICENSE）
2. 把本压缩包里的**全部内容**（含 `.github` 这个隐藏文件夹，别漏）拖进仓库根目录，提交
3. 打开仓库的 `Actions` 标签页 → 左侧点「构建广州地铁模组」→ 右侧「Run workflow」→ 绿色按钮
4. 等 3～6 分钟，构建完成后点进那次运行，页面最下方 `Artifacts` 里下载 **广州地铁模组-jar**
5. 解压得到 `gzmetro-1.0.0.jar`，丢进 `.minecraft/mods/` 启动游戏

> 也可以在本地按 `workflow_dispatch` 之外的触发方式：推送到 main/master 分支会自动构建一次。

## 内容一览（16 个方块）

| 类别 | 数量 | 说明 |
|---|---|---|
| 线路色墙砖 | 7 | 1/2/3/5/8/18/22 号线，灰白底 + 顶部线路色带 |
| 站名牌 | 7 | 白底 + 左侧线路色条 + 深色站名文字块 |
| 站台屏蔽门 | 1 | 金属框 + 玻璃 + 底部黄色警示线 |
| 导向箭头牌 | 1 | 顶部蓝条 + 蓝色右向箭头 |

线路色采用广州地铁真实配色：1 号线明黄、2 号线深蓝、3 号线橙、5 号线红、8 号线青绿、18 号线湾区蓝、22 号线活力橙。

创造模式在「建筑材料」页签里，搜索栏打「广州地铁」即可全部列出。

## 合成

每个方块用 8 个产出：铁块（或玻璃）围一圈 + 中心 1 个铁锭。
三种配方轮换使用铁块 / 玻璃，避免全部撞同一材料。方块可用镐挖掘。

## 关于 MTR

- MTR 是**软依赖**。装了 MTR 4.0.5 时模组会打印检测到；没装也**不会崩溃**，降级成纯装饰方块使用。
- 主类里的 `Class.forName("org.mtr.MTR")` 就是这道保险，避免 `NoClassDefFoundError`。
- 版本锁定：MTR 4.x 和 3.x 的 API 不通用，不要拿这个 jar 配 MTR 3.x。

## 自己改

| 想改什么 | 改哪里 |
|---|---|
| 贴图外观 | `src/main/resources/assets/gzmetro/textures/block/*.png`（16×16） |
| 加新方块 | 编辑 `gen_all.py` 里的 `ALL` 列表后重跑，再改 `ModBlocks.java` |
| 合成配方 | `src/main/resources/data/gzmetro/recipes/*.json` |
| 中文名 | `src/main/resources/assets/gzmetro/lang/zh_cn.json` |

## 构建环境说明

Actions 用的是 `ubuntu-22.04` + `actions/setup-java@v4` 的 Microsoft JDK 17，
和你客户端的 Java 17.0.15 大版本一致，编译目标锁死 `release = 17`。
Gradle 8.7 + Fabric Loom 1.6，依赖从 Fabric Maven / Maven Central / Modrinth Maven 拉取。
