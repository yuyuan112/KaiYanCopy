package com.example.kaiyancopy.ui.community

import androidx.lifecycle.ViewModel
import com.example.kaiyancopy.data.model.VideoUiModel

data class CommunityUiState (
    val isLoading: Boolean=false,
    val videos: List<VideoUiModel> =emptyList(),
    val errorMessage: String?=null,
    val isLoadingMore: Boolean=false
)