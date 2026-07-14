package com.example.kaiyancopy.ui.mine

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.kaiyancopy.data.model.VideoUiModel
import com.example.kaiyancopy.data.repository.FavoriteRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn

@HiltViewModel
class FavoriteViewModel @Inject constructor(
    favoriteRepository: FavoriteRepository
) : ViewModel() {

    val favoriteVideos: StateFlow<List<VideoUiModel>> =
        favoriteRepository.observeFavorites()
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(5_000),
                initialValue = emptyList()
            )
}
