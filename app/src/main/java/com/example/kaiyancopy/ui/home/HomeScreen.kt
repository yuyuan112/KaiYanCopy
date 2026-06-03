package com.example.kaiyancopy.ui.home

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.kaiyancopy.ui.component.VideoItem

@Composable
fun HomeScreen(
    viewModel: HomeViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsState()
    when {
        uiState.isLoading -> {
            Text(text = "加载中...")
        }
        uiState.errorMessage != null -> {
            val message = uiState.errorMessage ?: ""
            Text(text = message)
        }


        uiState.videos.isEmpty() -> {
            Text(text = "暂无内容")
        }

        else ->

            LazyColumn(contentPadding = PaddingValues(12.dp)) {
                items(uiState.videos) { video ->
                    VideoItem(
                        video = video,
                        modifier = Modifier.padding(bottom = 12.dp)
                    )
                }
            }
    }
}
