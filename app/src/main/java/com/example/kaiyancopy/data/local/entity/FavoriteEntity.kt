package com.example.kaiyancopy.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "favorite_videos")
data class FavoriteEntity(
    @PrimaryKey val id: Long,
    val title: String,
    val description: String,
    val coverUrl: String?,
    val coverRes: Int,
    val authorName: String,
    val authorAvatar: String?,
    val category: String,
    val duration: String,
    val playUrl: String?
)
