# KaiYanCopy 项目开发记录

## 项目目标

这是一个仿写 `Android-Compose-MVVM-APP` 的 Android Compose 练习项目，目标是做成可以展示给实习面试看的项目。

当前采用单模块架构，不强制拆多模块。核心目标是先把 Compose、Navigation3、MVVM、Repository、详情页、状态管理、图片展示跑通，再逐步加入 Hilt、网络请求、视频播放和本地存储。

## 当前进度记录

更新时间：2026-06-05

当前项目已经接近基础可运行版本，完整实习项目进度约 25% - 35%，基础骨架完成度约 50%。

已完成或基本完成：

- `MainActivity -> AppNavHost` 项目入口。
- Navigation3 基础导航。
- 底部导航：首页、社区、日报。
- 首页顶部 Tab：发现、推荐、日报。
- 首页三个 Tab 已拆出子页面：
  - `DiscoverScreen`
  - `NominateScreen`
  - `HomeDailyScreen`
- `VideoUiModel` 数据模型。
- `VideoCard` / `VideoItem` 视频卡片组件。
- `VideoList` 通用视频列表组件。
- `HomeUiState` 页面状态。
- `HomeViewModel` 管理首页状态。
- `HomeRepository` 提供首页假数据。
- 首页三组不同数据：发现、推荐、日报。
- `LoadingContent`、`ErrorContent` 等通用状态组件。
- 详情页路由 `AppRoute.Detail(videoId)`。
- 首页点击视频进入详情页。
- `DetailUiState`、`DetailViewModel`、`DetailScreen`。
- 详情页可根据 `videoId` 显示对应视频信息。
- 详情页已开始加入封面/图片展示。
- 详情页隐藏底部导航的思路已确定。

## 当前主要代码位置

```text
app/src/main/java/com/example/kaiyancopy/MainActivity.kt
app/src/main/java/com/example/kaiyancopy/navigation/AppNavHost.kt
app/src/main/java/com/example/kaiyancopy/data/model/VideoUiModel.kt
app/src/main/java/com/example/kaiyancopy/data/repository/HomeRepository.kt
app/src/main/java/com/example/kaiyancopy/ui/component/VideoCard.kt
app/src/main/java/com/example/kaiyancopy/ui/component/VideoList.kt
app/src/main/java/com/example/kaiyancopy/ui/component/LoadingContent.kt
app/src/main/java/com/example/kaiyancopy/ui/component/ErrorContent.kt
app/src/main/java/com/example/kaiyancopy/ui/home/HomeScreen.kt
app/src/main/java/com/example/kaiyancopy/ui/home/HomeUiState.kt
app/src/main/java/com/example/kaiyancopy/ui/home/HomeViewModel.kt
app/src/main/java/com/example/kaiyancopy/ui/home/DiscoverScreen.kt
app/src/main/java/com/example/kaiyancopy/ui/home/NominateScreen.kt
app/src/main/java/com/example/kaiyancopy/ui/home/HomeDailyScreen.kt
app/src/main/java/com/example/kaiyancopy/ui/Detail/DetailScreen.kt
app/src/main/java/com/example/kaiyancopy/ui/Detail/DetailUiState.kt
app/src/main/java/com/example/kaiyancopy/ui/Detail/DetailViewModel.kt
```

注意：当前详情页包名/目录似乎是 `ui/Detail`，建议后续统一改成小写 `ui/detail`，更符合 Kotlin/Android 包命名习惯。

## 当前架构理解

当前数据流：

```text
HomeScreen -> HomeViewModel -> HomeRepository -> fake data
```

当前状态流：

```text
HomeRepository -> HomeViewModel -> HomeUiState -> HomeScreen
```

当前导航流：

```text
VideoItem 点击
-> HomeScreen onVideoClick(video.id)
-> AppNavHost backStack.add(AppRoute.Detail(videoId))
-> DetailScreen(videoId)
-> DetailViewModel 从 Repository 找数据
```

Navigation3 角色理解：

```text
AppRoute：页面钥匙
backStack：导航历史
NavDisplay：根据当前 route 显示页面
entryProvider：route 到页面的映射表
entry：具体一条 route -> screen 映射
```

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

## 接下来优先事项

建议继续把首页做完整，再做社区页。

下一步推荐顺序：

1. 统一详情页包名：`ui/Detail` 改为 `ui/detail`。
2. 确认详情页隐藏底部导航已经实现。
3. 完善详情页 UI：封面、标题、作者、分类、时长、描述。
4. 确认首页三个 Tab 的空状态和错误状态显示正常。
5. 如已实现加载更多，检查 `isLoadingMore` 和底部加载提示。
6. 视情况加入简单刷新按钮或下拉刷新。
7. 开始接 Hilt，把 `HomeRepository()` 手动创建改成依赖注入。
8. Hilt 稳定后再接 Retrofit/OkHttp 网络请求。
9. 网络稳定后再接 Coil 网络图片。
10. 后续加入 Media3/ExoPlayer 视频播放。
11. 后续加入 Room 收藏/历史记录。
12. 后续加入 DataStore 保存设置。
13. 最后补 README、架构图、截图和 GitHub 展示。

## Hilt 后续目标

当前 ViewModel 可能还是手动创建 Repository：

```kotlin
private val repository = HomeRepository()
```

接 Hilt 后目标变成：

```kotlin
@HiltViewModel
class HomeViewModel @Inject constructor(
    private val repository: HomeRepository
) : ViewModel()
```

Screen 中使用：

```kotlin
val viewModel: HomeViewModel = hiltViewModel()
```

## 项目完整路线

```text
1. 导航壳子
2. 首页假数据列表
3. VideoCard / VideoList 组件
4. HomeViewModel + HomeUiState
5. HomeRepository
6. 详情页跳转
7. 详情页显示视频信息
8. 首页顶部 Tab 三组数据
9. Loading / Error / Empty 状态组件
10. 详情页 UI 完善
11. Hilt 依赖注入
12. Retrofit + OkHttp 真实网络
13. Coil 网络图片
14. 分页 / 刷新
15. 社区页
16. 底部日报页
17. Media3/ExoPlayer 视频播放
18. Room 收藏 / 历史记录
19. DataStore 设置
20. README + GitHub 展示
```

## 不需要优先加入的内容

当前项目是 Compose 项目，目前不需要 Fragment。

当前也没有使用 BroadcastReceiver。广播不是开眼仿写项目核心功能，除非以后要监听网络变化、下载完成、系统事件等，否则可以不加。

## 下次继续时可以这样对 Codex 说

```text
先读一下 PROJECT_NOTES.md，然后继续从当前进度往下做。
```

或者：

```text
根据 PROJECT_NOTES.md，下一步帮我继续完善首页/详情页/Hilt。
```
