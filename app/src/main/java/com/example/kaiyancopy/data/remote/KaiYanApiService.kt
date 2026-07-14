package com.example.kaiyancopy.data.remote

import com.example.kaiyancopy.data.remote.dto.HomeResponseDto
import retrofit2.http.GET
import retrofit2.http.Query
import retrofit2.http.Url

interface KaiYanApiService {
    @GET("v5/index/tab/allRec")
    suspend fun getHomeRecommend(): HomeResponseDto
    @GET
    suspend fun getHomeRecommendMore(@Url url: String): HomeResponseDto
    @GET("v5/index/tab/feed")
    suspend fun getDaily(): HomeResponseDto

    @GET
    suspend fun getDailyMore(@Url url: String): HomeResponseDto
    @GET("v7/index/tab/discovery")
    suspend fun getDiscover(
        @Query("udid") udid: String="fa53872206ed42e3857755c2756ab683fc22d64a",
        @Query("vc") vc: String="591",
        @Query("vn") vn: String="6.2.1"
    ): HomeResponseDto

    @GET("v7/community/tab/rec")
    suspend fun getCommunityRecommend(): HomeResponseDto

    @GET
    suspend fun getCommunityRecommendMore(@Url url: String): HomeResponseDto
    @GET("v4/video/related")
    suspend fun getRelatedVideos(@Query("id") videoId: Long): HomeResponseDto
}
