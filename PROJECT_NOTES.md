# KaiYanCopy 项目开发记录

## 项目目标

这是一个仿写 `Android-Compose-MVVM-APP` 的 Android Compose 练习项目，目标是做成可以展示给实习面试看的项目。

当前不强制做多模块架构，先用单模块把 Compose、MVVM、导航、列表、详情页、网络请求和状态管理跑通。

## 当前进度

- 已创建 Android Compose 项目。
- 已完成 `AppNavHost` 的基础导航壳子。
- 当前底部导航包含：
  - 首页
  - 社区
  - 日报
- 当前项目主代码位置：
  - `app/src/main/java/com/example/kaiyancopy/MainActivity.kt`
  - `app/src/main/java/com/example/kaiyancopy/navigation/AppNavHost.kt`
  - `app/src/main/java/com/example/kaiyancopy/ui/home/HomeScreen.kt`

## 当前建议

先不要急着上多模块，也不要一开始就写复杂网络层。推荐按这个顺序推进：

1. 先用假数据写出首页列表 UI。
2. 抽出公共视频卡片组件。
3. 加 `ViewModel` 和 `UiState`。
4. 加 `Repository`，先返回假数据。
5. 再接真实网络接口。
6. 再做详情页跳转。
7. 最后补充加载中、错误态、空状态、刷新和分页。

## 推荐单模块包结构

```text
com.example.kaiyancopy
├─ navigation
├─ ui
│  ├─ home
│  ├─ community
│  ├─ daily
│  ├─ detail
│  └─ component
├─ data
│  ├─ model
│  ├─ repository
│  └─ remote
└─ util
```

## 下一步优先写的文件

优先完成这几个文件：

```text
app/src/main/java/com/example/kaiyancopy/data/model/VideoUiModel.kt
app/src/main/java/com/example/kaiyancopy/ui/component/VideoCard.kt
app/src/main/java/com/example/kaiyancopy/ui/home/HomeScreen.kt
```

## 第一个小目标：首页假数据列表

目标：不用网络，先把首页做成一个能滚动的视频列表。

建议实现内容：

- `VideoUiModel`
  - 视频 id
  - 标题
  - 描述
  - 封面图地址
  - 作者名
  - 分类
  - 时长
- `VideoCard`
  - 显示封面区域
  - 显示标题
  - 显示作者/分类/时长
- `HomeScreen`
  - 使用 `LazyColumn`
  - 使用假数据列表
  - 每一项展示一个 `VideoCard`

## Compose 学习重点

这个项目里优先练这些：

- `Scaffold`
- `NavigationBar`
- `LazyColumn`
- `Card`
- `Row`
- `Column`
- `Modifier`
- `State`
- `ViewModel`
- `StateFlow`
- `collectAsStateWithLifecycle`

## MVVM 理解

可以先这样理解：

- `Screen`：只负责画界面。
- `ViewModel`：负责准备界面需要的数据和状态。
- `Repository`：负责提供数据，先可以是假数据，后面换成网络数据。
- `ApiService`：只负责定义接口。

推荐数据流：

```text
Screen -> ViewModel -> Repository -> FakeData/ApiService
```

推荐状态流：

```text
Repository -> ViewModel -> UiState -> Screen
```

## 后续页面路线

### 首页

- 视频推荐列表
- 点击进入详情页
- 后续支持下拉刷新和分页

### 社区

- 可以先做成图文/视频动态列表
- UI 结构可以复用 `VideoCard`

### 日报

- 可以先做成每日视频列表
- 后续接日报接口

### 详情页

- 展示视频封面或播放器占位
- 展示标题、描述、作者信息
- 支持返回

## 下次继续时可以这样对 Codex 说

```text
先读一下 PROJECT_NOTES.md，然后继续帮我写首页假数据列表。
```

或者：

```text
根据 PROJECT_NOTES.md，下一步帮我实现 VideoUiModel、VideoCard 和 HomeScreen。
```
