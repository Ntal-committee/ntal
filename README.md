# 新界与古域（Ntal）

[![Build](https://github.com/Ntal-committee/ntal/actions/workflows/build.yml/badge.svg?branch=26.1.2neo)](https://github.com/Ntal-committee/ntal/actions/workflows/build.yml)

一个面向 Minecraft Java 版 **26.1.2** 的 **NeoForge** 模组。

Ntal（新界与古域）为游戏加入新的矿石、建材、植物、食物、装备与工具，以及围绕血银、韧铁、钢镁石英等材料展开的玩法。

## 主要内容

- **矿石与建材**：血银矿石、深层血银矿石、叠层岩、沉密岩、钢镁石英、硝青石、熔渣、钢化玻璃、痕迹化石等；叠层石砖 / 沉密岩石砖的砖块、台阶、楼梯、墙与磨制、雕刻变种。
- **青桐木与植物**：青桐原木、青桐木板、青桐树叶、开花树叶、树苗、门、活板门、栅栏、栅栏门、按钮、压力板；虚空荨麻。
- **装备与工具**：血银全套工具（剑、镐、斧、铲、锄、长矛、鞭）与血银盔甲；韧性防护盔甲；血银 / 韧性升级锻造模板；皮鞭、石鞭、铁鞭、金鞭、钻石鞭、下界合金鞭；钢镁石英长矛（刚镁镗）；硝青爆破锤。
- **食物**：青蟹肉、熟青蟹肉、刺柑酿青蟹、刺柑、血瓶、氯凝胶瓶等。
- **实体**：末地浮空滑板、硝青爆破锤（投掷物）。
- **系统**：3 个创造模式物品栏（新界与古域 / 物品 / 方块）、进度、大量合成、熔炼、锻造与切石配方；自定义数据组件与 `DataCapability` API；中英文语言文件。

（以上根据 `ModItems`、`ModBlocks`、`ModEntities`、`ModCreativeTabs` 以及 `zh_cn.json` 整理，可能未覆盖全部内容。）

## 环境要求

| 项目 | 版本 |
|---|---|
| Minecraft | 26.1.2 |
| NeoForge | 26.1.2.93 及以上 |
| Java | 25（构建时另需 JDK 21，见下） |
| Gradle | 9.6.1（wrapper 自动下载） |

## 构建

```bash
./gradlew build
```

- 产物：`build/libs/Ntal-26.1.2-neoforge-1.0-Alpha1.jar`
- Windows 上使用 `gradlew.bat build`。
- `libs/` 里的第三方模组 jar（JEI、Jade、Xaero 地图等）在构建时作为本地依赖引入，不会打包进最终 jar。
- 构建中的 `downloadAssets` 步骤需要 **JDK 21**（ModDevGradle 的要求），编译目标是 **JDK 25**。
- 已针对国内网络配置镜像：NeoForge 依赖走官方 ForgeCDN（`neoforged.forgecdn.net`），Gradle 分发包走华为云镜像，插件走阿里云镜像。

如果 `gradlew` 没有执行权限，可以运行 `sh gradlew build`。


## 持续集成

推送到 `26.1.2neo`、提交 Pull Request 或手动触发时，GitHub Actions 会自动执行
`sh gradlew build`，并把构建产物上传为 `ntal-mod` 工件，可在
[Actions 页面](https://github.com/Ntal-committee/ntal/actions)下载。
工作流文件位于 `.github/workflows/build.yml`。

## 数据生成

```bash
./gradlew runData
```

输出到 `src/generated/resources/`，**会覆盖**旧文件。运行后请检查 `git diff` 再提交。
详细写法见 `src/main/java/net/ntal/ntal/init/data/provider/Provider.md`。

## 目录结构

- `src/main/java` — Java 源码
- `src/main/resources` — 手工维护的资源
- `src/generated/resources` — 数据生成输出
- `libs/` — 第三方模组依赖 jar
- `ntal.mcreator`、`mcreator.gradle` — MCreator 工作区文件

## 开发约定

- 默认分支 `26.1.2neo` 已开启保护：禁止强制推送与删除。较大的改动建议先开分支，再提交 Pull Request。
- 项目同时使用 MCreator 与手写代码：在 MCreator 里重新生成代码前请先提交或备份，避免覆盖手写改动；改完看一遍 `git diff`。
- 接手仓库时的存档 tag：`handover-2026-12-30`。

## 贡献者

- `mods.toml` 作者：嘎吱、说谎冰
- 组织成员：`lying_ice`、`p1anjt`、`somewitch-es`

## 许可

本项目采用 [MIT License](LICENSE) 许可。
