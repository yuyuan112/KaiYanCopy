package com.example.kaiyancopy.ui.Detail

import com.example.kaiyancopy.data.model.VideoUiModel

data class DetailUiState (
    val isLoading: Boolean=false,
    val video: VideoUiModel?=null,
    val recommendVideos: List<VideoUiModel> = emptyList(),
    val isFavorite: Boolean=false,
    val errorMessage: String?=null

)
