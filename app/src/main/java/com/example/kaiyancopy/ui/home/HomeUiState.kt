package com.example.kaiyancopy.ui.home

import com.example.kaiyancopy.data.model.VideoUiModel

data class HomeUiState(
    val videos: List<VideoUiModel> = emptyList(),
    val isLoading: Boolean = false,
    val errorMessage: String? = null
)
