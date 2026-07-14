package com.example.kaiyancopy.ui.home

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.SecondaryTabRow
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.kaiyancopy.ui.component.VideoItem
import androidx.compose.runtime.setValue
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.example.kaiyancopy.ui.component.ErrorContent
import com.example.kaiyancopy.ui.component.LoadingContent
import dagger.hilt.android.lifecycle.HiltViewModel

@Composable
fun HomeScreen(
    onVideoClick:(Long)-> Unit,
    onUrlClick: (String) -> Unit = {},
    viewModel: HomeViewModel =hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()
    var selectedTab by remember { mutableIntStateOf(0) }
    val tabs=listOf("发现","推荐","日报")
    when {
        uiState.isLoading -> {
            LoadingContent()
        }
        uiState.errorMessage != null -> {
            ErrorContent(message=uiState.errorMessage ?: "", onRetry = viewModel::refresh)
        }

        else ->
            Column {
                SecondaryTabRow(selectedTabIndex = selectedTab)  {
                    tabs.forEachIndexed { index, title ->
                        Tab(selected = selectedTab==index,
                            onClick = {selectedTab=index},
                            text = {Text(text =title )})

                    }
                }
                when(selectedTab){
                    0->DiscoverScreen(
                        items=uiState.discoverItem,
                        onVideoClick = onVideoClick,
                        onUrlClick = onUrlClick,
                        onLoadMore = {}
                    )
                    1-> NominateScreen(videos = uiState.nominateVideos,onVideoClick,viewModel::loadMoreNominateVideos)
                    2->HomeDailyScreen(videos = uiState.dailyVideos,onVideoClick, viewModel::loadMoreDailyVideos)

                }

            }
    }
}
