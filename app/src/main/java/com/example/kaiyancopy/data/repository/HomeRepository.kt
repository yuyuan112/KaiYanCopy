package com.example.kaiyancopy.data.repository

import androidx.lifecycle.ViewModel
import com.example.kaiyancopy.data.model.VideoUiModel

class HomeRepository {
  suspend  fun getHomeVideos(): List<VideoUiModel>{
        return fakeVideos
    }
    private val fakeVideos = listOf(
        VideoUiModel(
            id = 1,
            title = "城市清晨的一分钟",
            description = "用镜头记录城市刚醒来的样子。",
            coverUrl = "",
            authorName = "KaiYan",
            category = "生活",
            duration = "03:24"
        ),
        VideoUiModel(
            id = 2,
            title = "山野之间的风",
            description = "一次短暂但自由的旅行记录。",
            coverUrl = "",
            authorName = "旅行者",
            category = "旅行",
            duration = "04:12"
        )
    )
}