package com.example.kaiyancopy.ui.component

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.kaiyancopy.data.model.VideoUiModel

@Composable
fun VideoList(
    videos: List<VideoUiModel>,
    onVideoClick: (Long) -> Unit,
    onLoadMore: () -> Unit,
    descriptionMaxLines: Int= Int.MAX_VALUE
) {
    val listState = rememberLazyListState()
    val reachedBottom by remember {
        derivedStateOf {
            val lastVisibleItem = listState.layoutInfo.visibleItemsInfo.lastOrNull()
            lastVisibleItem != null && lastVisibleItem.index >= listState.layoutInfo.totalItemsCount - 2
        }
    }

    LaunchedEffect(reachedBottom) {
        if (reachedBottom) {
            onLoadMore()
        }
    }

    LazyColumn(
        state = listState,
        contentPadding = PaddingValues(12.dp)
    ) {
        items(videos) { video ->
            VideoItem(
                video = video,
                modifier = Modifier.padding(bottom = 12.dp),
                descriptionMaxLines=descriptionMaxLines,
                onClick = { onVideoClick(video.id) }
            )
        }
    }
}
