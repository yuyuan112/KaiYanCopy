package com.example.kaiyancopy.ui.home

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.kaiyancopy.data.model.VideoUiModel
import com.example.kaiyancopy.ui.component.VideoItem
import com.example.kaiyancopy.ui.component.VideoList

@Composable
fun HomeDailyScreen(videos: List<VideoUiModel>,
                    onVideoClick:(Long)-> Unit,
                    onLoadMore:()-> Unit
){
    VideoList(
        videos = videos,
        onVideoClick = onVideoClick,
        onLoadMore=onLoadMore,
        descriptionMaxLines = 2
    )
}