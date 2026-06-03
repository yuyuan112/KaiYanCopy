package com.example.kaiyancopy.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import com.example.kaiyancopy.ui.home.HomeScreen
import kotlinx.serialization.Serializable

@Serializable
sealed interface AppRoute : NavKey {
    @Serializable
    data object Home : AppRoute

    @Serializable
    data object Community : AppRoute

    @Serializable
    data object Daily : AppRoute
}

@Composable
fun AppNavHost() {
    val backStack = rememberNavBackStack(AppRoute.Home)
    val navItems = listOf(
        BottomNavItem("首页", AppRoute.Home),
        BottomNavItem("社区", AppRoute.Community),
        BottomNavItem("日报", AppRoute.Daily)
    )

    Scaffold(
        bottomBar = {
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
    ) { innerPadding ->
        NavDisplay(
            backStack = backStack,
            modifier = Modifier.padding(innerPadding),
            onBack = {
                if (backStack.size > 1) {
                    backStack.removeAt(backStack.lastIndex)
                }
            },
            entryProvider = entryProvider {
                entry<AppRoute.Home> { HomeScreen() }
                entry<AppRoute.Community> { CommunityScreen() }
                entry<AppRoute.Daily> { DailyScreen() }
            }
        )
    }
}



@Composable
fun CommunityScreen() {
    Text("社区")
}

@Composable
fun DailyScreen() {
    Text("日报")
}

private data class BottomNavItem(
    val label: String,
    val route: AppRoute
)
