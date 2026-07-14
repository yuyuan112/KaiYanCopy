# KaiYanCopy

KaiYanCopy 是一个基于 Jetpack Compose 开发的仿开眼视频 App 练习项目，主要用于 Android 实习项目展示。项目重点练习 Compose 页面开发、MVVM 状态管理、Navigation3 页面导航、Retrofit 网络请求、Hilt 依赖注入、Room 本地收藏和视频播放等常见 Android 开发能力。

本项目采用单模块结构，功能和架构以学习、展示和稳定运行为主，没有强制拆分多模块。

## 功能模块

- 首页
  - 发现、推荐、日报三个 Tab
  - 发现页支持轮播卡片、栏目卡片和 WebView 跳转
  - 推荐页使用小图列表样式展示视频
  - 日报页支持视频列表和分页加载
- 社区页
  - 展示社区推荐视频内容
  - 支持列表分页加载
- 视频详情页
  - 展示视频标题、作者、分类、时长和描述
  - 支持视频播放
  - 支持收藏和取消收藏
  - 支持相关推荐视频
- 我的页面
  - 个人中心入口
  - 我的收藏页面
- 收藏功能
  - 使用 Room 保存收藏视频
  - 收藏状态可在详情页实时同步
  - 收藏列表支持点击进入详情
- WebView
  - 支持发现页部分 H5 链接跳转
  - 处理 JavaScript、DomStorage、混合内容等基础设置

## 技术栈

- Kotlin
- Jetpack Compose
- Material3
- Navigation3
- MVVM
- Kotlin Coroutines / StateFlow
- Hilt
- Retrofit
- OkHttp
- Gson
- Coil
- Media3 / ExoPlayer
- Room
- KSP

## 项目架构

项目整体采用 MVVM 思路：

```text
UI(Screen/Component)
        |
        v
ViewModel
        |
        v
Repository
        |
        +-- Remote(ApiService)
        |
        +-- Local(Room Dao)
```

各层职责：

- UI 层：使用 Compose 编写页面和组件，只负责展示状态和触发事件。
- ViewModel 层：负责页面状态管理、调用 Repository、处理加载/错误/成功状态。
- Repository 层：统一管理网络数据、本地数据和缓存数据。
- Remote 层：使用 Retrofit 请求开眼相关接口。
- Local 层：使用 Room 保存收藏数据。
- DI 层：使用 Hilt 提供 Retrofit、数据库、Dao 等依赖。

## 主要目录

```text
app/src/main/java/com/example/kaiyancopy
├─ data
│  ├─ local          # Room 数据库、Dao、Entity
│  ├─ model          # UI 层使用的数据模型
│  ├─ remote         # Retrofit 接口、DTO、Mapper
│  └─ repository     # 数据仓库
├─ di                # Hilt 依赖注入模块
├─ navigation        # Navigation3 路由
├─ ui
│  ├─ component      # 通用 Compose 组件
│  ├─ community      # 社区页
│  ├─ Detail         # 视频详情页
│  ├─ home           # 首页、发现、推荐、日报
│  ├─ mine           # 我的页面、收藏页
│  └─ web            # WebView 页面
├─ KaiYanApplication.kt
└─ MainActivity.kt
```

## 核心流程

首页数据加载：

```text
HomeScreen
-> HomeViewModel
-> HomeRepository
-> KaiYanApiService
-> HomeUiState
-> Compose 页面刷新
```

视频详情：

```text
点击视频卡片
-> AppNavHost 添加 Detail 路由
-> DetailScreen
-> DetailViewModel.loadVideo(videoId)
-> Repository 查找视频和相关推荐
-> UIState 驱动页面展示
```

收藏功能：

```text
点击收藏按钮
-> DetailViewModel.toggleFavorite()
-> FavoriteRepository
-> FavoriteDao
-> Room 数据库
-> observeIsFavorite() 同步收藏状态
```

## 项目亮点

- 使用 Jetpack Compose 完成主要页面搭建。
- 使用 Navigation3 管理首页、社区、我的、详情、收藏和 WebView 页面。
- 使用 Hilt 管理 Retrofit、Room、Repository 等依赖。
- 使用 StateFlow 管理页面状态，实现加载、错误、成功状态切换。
- 使用 Retrofit 请求真实网络数据，并通过 Mapper 转换为 UI 模型。
- 使用 Room 实现本地收藏，收藏状态可实时观察。
- 视频详情页支持播放、收藏和相关推荐。
- 页面组件有一定复用，例如视频列表、加载页、错误页、图片卡片等。

## 运行环境

- Android Studio
- JDK 17
- Android Gradle Plugin 9.1.1
- Kotlin 2.2.10
- compileSdk 36
- minSdk 24

运行前请确认本地 `local.properties` 中配置了 Android SDK 路径。

常用命令：

```bash
./gradlew assembleDebug
```

Windows 下：

```bash
gradlew.bat assembleDebug
```

## 已知限制

- 项目主要用于学习和实习展示，当前采用单模块架构，没有拆分多模块。
- 部分开眼 WebView 页面依赖原 App 的原生环境或 JSBridge，可能无法完整显示。
- 登录模块未实现。由于公开接口不提供稳定登录能力，收藏功能采用本地 Room 存储实现。
- 社区页当前以视频内容展示为主，未完全还原原项目中的所有卡片类型。
- 部分页面 UI 仍可继续打磨，例如社区页完整卡片、作者详情页、搜索页等。

## 后续优化方向

- 统一包名风格，例如将 `ui/Detail` 调整为 `ui/detail`。
- 修复和清理页面中残留的乱码文案。
- 补充搜索页。
- 补充浏览历史。
- 完善社区页原始卡片展示。
- 增加 README 截图和项目演示图。
- 增加单元测试或关键逻辑测试。

## 项目说明

本项目是个人 Android 学习项目，参考开眼 App 的页面结构和交互方式进行练习。项目重点不在完整复刻商业 App，而在展示 Android 常见技术栈的组合使用、页面状态管理、网络和本地数据处理能力。
