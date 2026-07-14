package com.example.kaiyancopy.ui.Detail

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.kaiyancopy.data.repository.FavoriteRepository
import com.example.kaiyancopy.data.repository.HomeRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

@HiltViewModel
class DetailViewModel @Inject constructor(
    private val repository: HomeRepository,
    private val favoriteRepository: FavoriteRepository
) : ViewModel() {
    private val _uiState = MutableStateFlow(DetailUiState(isLoading = true))
    val uiState: StateFlow<DetailUiState> = _uiState.asStateFlow()
    private var favoriteJob: Job? = null

    fun loadVideo(videoId: Long) {
        viewModelScope.launch {
            val video = repository.getVideoById(videoId)
                ?: favoriteRepository.getFavoriteById(videoId)
            _uiState.value = if (video == null) {
                DetailUiState(
                    isLoading = false,
                    isFavorite = _uiState.value.isFavorite,
                    errorMessage = "视频不存在"
                )
            } else { val recommendVideos = runCatching {
                repository.getRelatedVideos(videoId) }.getOrElse {
                emptyList()
            }

                DetailUiState(
                    isLoading = false,
                    video = video,
                    recommendVideos=recommendVideos,
                    isFavorite = _uiState.value.isFavorite
                )
            }
        }

        favoriteJob?.cancel()
        favoriteJob = viewModelScope.launch {
            favoriteRepository.observeIsFavorite(videoId).collect { isFavorite ->
                _uiState.value = _uiState.value.copy(isFavorite = isFavorite)
            }
        }
    }

    fun toggleFavorite() {
        val video = _uiState.value.video ?: return
        val isFavorite = _uiState.value.isFavorite

        viewModelScope.launch {
            if (isFavorite) {
                favoriteRepository.removeFavorite(video.id)
            } else {
                favoriteRepository.addFavorite(video)
            }
        }
    }
}
