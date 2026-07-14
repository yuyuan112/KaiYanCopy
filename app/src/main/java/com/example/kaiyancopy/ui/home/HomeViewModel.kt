package com.example.kaiyancopy.ui.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.kaiyancopy.data.model.VideoUiModel
import com.example.kaiyancopy.data.repository.HomeRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

@HiltViewModel
class HomeViewModel @Inject constructor(private  val repository: HomeRepository) : ViewModel() {

    private val _uiState = MutableStateFlow(HomeUiState(isLoading = true))
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()

    init {
        loadHomeVideos()
    }

    fun refresh(){
        loadHomeVideos()
    }
    fun loadMoreNominateVideos(){
        if (_uiState.value.isLoadingMore) return
        _uiState.value=_uiState.value.copy(isLoadingMore = true)
        viewModelScope.launch {
            val moreVideo=repository.getMoreNominateVideos()
            _uiState.value=_uiState.value.copy(isLoadingMore = false,
                nominateVideos = _uiState.value.nominateVideos+moreVideo)

        }
    }
    fun loadMoreDailyVideos(){
        if (_uiState.value.isLoadingMore) return
        _uiState.value=_uiState.value.copy(isLoadingMore = true)
        viewModelScope.launch {
            val moreVideo=repository.getMoreDailyVideos()
            _uiState.value=_uiState.value.copy(isLoadingMore = false,
                dailyVideos = _uiState.value.dailyVideos+moreVideo)

        }
    }

    private fun loadHomeVideos() {
        viewModelScope.launch {
            _uiState.value = HomeUiState(isLoading = true)

            runCatching {
                Triple(
                    repository.getDiscoverItem(),
                    repository.getNominateVideos(),
                    repository.getDailyVideos()
                )
            }.onSuccess { (discoverItem, nominateVideos, dailyVideos) ->
                _uiState.value = HomeUiState(
                    isLoading = false,
                    discoverItem =discoverItem ,
                    nominateVideos = nominateVideos,
                    dailyVideos = dailyVideos
                )
            }.onFailure { throwable ->
                _uiState.value = HomeUiState(
                    isLoading = false,
                    errorMessage = throwable.message ?: "加载失败"
                )
            }
        }
    }

}
