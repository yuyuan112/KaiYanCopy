package com.example.kaiyancopy.ui.home

import com.example.kaiyancopy.data.model.VideoUiModel
import com.example.kaiyancopy.data.remote.dto.HomeItemDto

data class HomeUiState(
    //val videos: List<VideoUiModel> = emptyList(),
    val discoverVideos: List<VideoUiModel> =emptyList(),
    val discoverItem: List<HomeItemDto> =emptyList(),
    val nominateVideos: List<VideoUiModel> = emptyList(),
    val dailyVideos: List<VideoUiModel> = emptyList(),
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
    val isLoadingMore: Boolean=false
)
