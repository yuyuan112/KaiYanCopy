package com.example.kaiyancopy.ui.community

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.example.kaiyancopy.ui.component.ErrorContent
import com.example.kaiyancopy.ui.component.LoadingContent

@Composable
fun CommunityScreen (
    onVideoClick:(Long)-> Unit,
    viewModel: CommunityViewModel= hiltViewModel()
){
    val uiState by viewModel.uiState.collectAsState()
    when {
        uiState.isLoading -> {
            LoadingContent()
        }

        uiState.errorMessage != null -> {
            ErrorContent(
                message = uiState.errorMessage ?: "",
                onRetry = viewModel::refresh
            )
        }

        else -> {
            val listState = rememberLazyListState()
            val reachedBottom by remember {
                derivedStateOf {
                    val lastVisibleItem = listState.layoutInfo.visibleItemsInfo.lastOrNull()
                    lastVisibleItem != null &&
                        lastVisibleItem.index >= listState.layoutInfo.totalItemsCount - 2
                }
            }

            LaunchedEffect(reachedBottom) {
                if (reachedBottom) {
                    viewModel.loadMoreCommunityVideos()
                }
            }

            LazyColumn(
                state = listState,
                contentPadding = PaddingValues(12.dp)
            ) {
                items(uiState.videos) { video ->
                    CommunityVideoCard(
                        video = video,
                        modifier = Modifier.padding(bottom = 12.dp),
                        onClick = { onVideoClick(video.id) }
                    )
                }
            }
        }
    }
}
