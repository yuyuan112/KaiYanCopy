package com.example.kaiyancopy.ui.community

import android.view.View
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.kaiyancopy.data.repository.HomeRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CommunityViewModel @Inject constructor(private val respository: HomeRepository): ViewModel(){
    private val _uiState= MutableStateFlow(CommunityUiState(isLoading = true))
    val uiState: StateFlow<CommunityUiState> =_uiState.asStateFlow()
    init {
        loadCommunityVideos()
    }
    fun refresh(){
        loadCommunityVideos()
    }

    //复用HOmereposity加载videos
    private fun loadCommunityVideos(){
        viewModelScope.launch {
            _uiState.value= CommunityUiState(isLoading = true)
            runCatching {
                respository.getCommunityVideos()
            }.onSuccess {videos->
                _uiState.value = CommunityUiState(
                    isLoading = false,
                    videos = videos)
            }.onFailure{ throwable ->
                _uiState.value = CommunityUiState(
                    isLoading = false,
                    errorMessage = throwable.message ?: "加载失败")
            }
        }
    }
    fun loadMoreCommunityVideos() {
        if (_uiState.value.isLoadingMore) return

        _uiState.value = _uiState.value.copy(isLoadingMore = true)

        viewModelScope.launch {
            val moreVideos = respository.geCommunityVideosMore()
            _uiState.value = _uiState.value.copy(
                isLoadingMore = false,
                videos = _uiState.value.videos + moreVideos
            )
        }
    }

}