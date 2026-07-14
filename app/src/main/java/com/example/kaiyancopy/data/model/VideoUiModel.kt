package com.example.kaiyancopy.data.model

data class VideoUiModel (
    val id: Long,
    val title: String,
    val description: String,
    val coverUrl : String?=null,
    val coverRes: Int,
    val authorName: String,
    val authorAvatar: String? = null,
    val category: String,
    val duration: String,
    val playUrl: String?=null

)

