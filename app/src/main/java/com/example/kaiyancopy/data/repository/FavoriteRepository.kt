package com.example.kaiyancopy.data.repository

import com.example.kaiyancopy.data.local.dao.FavoriteDao
import com.example.kaiyancopy.data.local.entity.FavoriteEntity
import com.example.kaiyancopy.data.model.VideoUiModel
import javax.inject.Inject
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class FavoriteRepository @Inject constructor(
    private val favoriteDao: FavoriteDao
) {

    fun observeFavorites(): Flow<List<VideoUiModel>> {
        return favoriteDao.observeFavorites()
            .map { entities ->
                entities.map { entity ->
                    entity.toVideoUiModel()
                }
            }
    }

    fun observeIsFavorite(videoId: Long): Flow<Boolean> {
        return favoriteDao.observeIsFavorite(videoId)
    }

    suspend fun getFavoriteById(videoId: Long): VideoUiModel? {
        return favoriteDao.getFavoriteById(videoId)?.toVideoUiModel()
    }

    suspend fun addFavorite(video: VideoUiModel) {
        favoriteDao.insertFavorite(video.toFavoriteEntity())
    }

    suspend fun removeFavorite(videoId: Long) {
        favoriteDao.deleteFavoriteById(videoId)
    }
}

private fun FavoriteEntity.toVideoUiModel(): VideoUiModel {
    return VideoUiModel(
        id = id,
        title = title,
        description = description,
        coverUrl = coverUrl,
        coverRes = coverRes,
        authorName = authorName,
        authorAvatar = authorAvatar,
        category = category,
        duration = duration,
        playUrl = playUrl
    )
}

private fun VideoUiModel.toFavoriteEntity(): FavoriteEntity {
    return FavoriteEntity(
        id = id,
        title = title,
        description = description,
        coverUrl = coverUrl,
        coverRes = coverRes,
        authorName = authorName,
        authorAvatar = authorAvatar,
        category = category,
        duration = duration,
        playUrl = playUrl
    )
}
