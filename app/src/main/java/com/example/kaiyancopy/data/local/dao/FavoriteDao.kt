package com.example.kaiyancopy.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.kaiyancopy.data.local.entity.FavoriteEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface FavoriteDao {

    @Query("SELECT * FROM favorite_videos")
    fun observeFavorites(): Flow<List<FavoriteEntity>>

    @Query("SELECT EXISTS(SELECT 1 FROM favorite_videos WHERE id = :videoId)")
    fun observeIsFavorite(videoId: Long): Flow<Boolean>

    @Query("SELECT * FROM favorite_videos WHERE id = :videoId LIMIT 1")
    suspend fun getFavoriteById(videoId: Long): FavoriteEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertFavorite(video: FavoriteEntity)

    @Query("DELETE FROM favorite_videos WHERE id = :videoId")
    suspend fun deleteFavoriteById(videoId: Long)
}
