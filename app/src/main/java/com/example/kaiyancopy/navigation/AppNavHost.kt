package com.example.kaiyancopy.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.navigation3.rememberViewModelStoreNavEntryDecorator
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.runtime.rememberSaveableStateHolderNavEntryDecorator
import androidx.navigation3.ui.NavDisplay
import com.example.kaiyancopy.ui.Detail.DetailScreen
import com.example.kaiyancopy.ui.community.CommunityScreen
import com.example.kaiyancopy.ui.home.HomeScreen
import com.example.kaiyancopy.ui.mine.FavoriteScreen
import com.example.kaiyancopy.ui.mine.MineScreen
import com.example.kaiyancopy.ui.web.WebViewScreen
import kotlinx.serialization.Serializable

@Serializable
sealed interface AppRoute : NavKey {
    @Serializable
    data object Favorite: AppRoute
    @Serializable
    data class Detail(val videoId: Long) : AppRoute

    @Serializable
    data class Web(val url: String) : AppRoute

    @Serializable
    data object Home : AppRoute

    @Serializable
    data object Community : AppRoute

    @Serializable
    data object Mine : AppRoute
}

@Composable
fun AppNavHost() {
    val backStack = rememberNavBackStack(AppRoute.Home)
    val navItems = listOf(
        BottomNavItem("首页", AppRoute.Home),
        BottomNavItem("社区", AppRoute.Community),
        BottomNavItem("我的", AppRoute.Mine)
    )
    val currentRoute = backStack.lastOrNull()
    //隐藏下面导航栏
    val showBottomBar = currentRoute in listOf(
        AppRoute.Home,
        AppRoute.Community,
        AppRoute.Mine
    )

    Scaffold(
        bottomBar = {
            if (showBottomBar) {
                NavigationBar {
                    navItems.forEach { item ->
                        val selected = backStack.lastOrNull() == item.route

                        NavigationBarItem(
                            selected = selected,
                            onClick = {
                                if (!selected) {
                                    backStack.clear()
                                    backStack.add(item.route)
                                }
                            },
                            icon = { Text(item.label.take(1)) },
                            label = { Text(item.label) }
                        )
                    }
                }
            }
        }
    ) { innerPadding ->
        NavDisplay(
                                    backStack = backStack,

                        entryDecorators = listOf(
                            rememberSaveableStateHolderNavEntryDecorator(),//保存页面状态
                            rememberViewModelStoreNavEntryDecorator() //每个view配一个单独的viewmodelstore
                        ),
                        modifier = Modifier.padding(innerPadding),
                        onBack = {
                            if (backStack.size > 1) {
                                backStack.removeAt(backStack.lastIndex)
                            }
                        },
                        entryProvider = entryProvider {
                            entry<AppRoute.Home> {
                                HomeScreen(
                                    onVideoClick = { videoId -> backStack.add(AppRoute.Detail(videoId)) },
                                    onUrlClick = { url -> backStack.add(AppRoute.Web(url)) }
                                )
                            }
                            entry<AppRoute.Community> {
                                CommunityScreen(
                                    onVideoClick = { videoId -> backStack.add(AppRoute.Detail(videoId)) }
                                )
                            }
                            entry<AppRoute.Mine> {
                                MineScreen(onFavoriteClick = {backStack.add(AppRoute.Favorite)})
                            }
                            entry <AppRoute.Favorite >{
                                FavoriteScreen(onBackClick = {
                                    if (backStack.size > 1) {
                                        backStack.removeAt(backStack.lastIndex) } },
                                    onVideoClick = { videoId ->
                                        backStack.add(AppRoute.Detail(videoId)) })
                            }
                            entry<AppRoute.Detail> { route ->
                                DetailScreen(videoId = route.videoId, onBackClick = {
                                    if (backStack.size > 1) {
                                        backStack.removeAt(backStack.lastIndex)
                                    }
                                }
                                )
                            }
                            entry<AppRoute.Web> { route ->
                                WebViewScreen(url = route.url, onBackClick = {
                                    if (backStack.size > 1) {
                                        backStack.removeAt(backStack.lastIndex)
                                    }
                        }
                    )
                }
            }
        )
    }
}

private data class BottomNavItem(
    val label: String,
    val route: AppRoute
)
