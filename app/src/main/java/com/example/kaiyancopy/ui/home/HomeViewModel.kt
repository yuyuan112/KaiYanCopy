package com.example.kaiyancopy.ui.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.kaiyancopy.data.model.VideoUiModel
import com.example.kaiyancopy.data.repository.HomeRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class HomeViewModel : ViewModel() {
    private val repository= HomeRepository()

    private val _uiState = MutableStateFlow(HomeUiState(isLoading = true))
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()

    init {
        loadHomeVideos()
    }

    private fun loadHomeVideos() {
        viewModelScope.launch {
            _uiState.value = HomeUiState(
                isLoading = false
            )
            val videos=repository.getHomeVideos()
            _uiState.value= HomeUiState(isLoading = true, videos = videos)
        }
    }

}
