package com.example.kaiyancopy.data.repository

import com.example.kaiyancopy.data.model.VideoUiModel
import com.example.kaiyancopy.data.remote.KaiYanApiService
import com.example.kaiyancopy.data.remote.dto.HomeItemDto
import com.example.kaiyancopy.data.remote.mapper.toVideoUiModel
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class HomeRepository @Inject constructor(private val apiService: KaiYanApiService) {
    private var cachedDiscoverVideos: List<VideoUiModel> = emptyList()
    private var cachedMoninateVideos: List<VideoUiModel> = emptyList()
    private var nextNominatePageUrl: String? = null
    private var cachedDailyVideos: List<VideoUiModel> = emptyList()
    private var nextDailyPageUrl: String? = null
    private var cachedCommunityVideos: List<VideoUiModel> = emptyList()
    private var nextCommunityPageUrl: String? = null
    private  var cachedRelatedVideos: List<VideoUiModel> = emptyList()


    suspend fun getDiscoverItem(): List<HomeItemDto> {
        val items = apiService.getDiscover().itemList
        cachedDiscoverVideos = items.toVideoList()
        return items
    }

    suspend fun getNominateVideos(): List<VideoUiModel> {
        val response = apiService.getHomeRecommend()
        nextNominatePageUrl = response.nextPageUrl
        val videos = response
            .itemList.toVideoList()
        cachedMoninateVideos = videos

        return cachedMoninateVideos
    }

    suspend fun getMoreNominateVideos(): List<VideoUiModel> {
        val url = nextNominatePageUrl ?: return emptyList()
        val response = apiService.getHomeRecommendMore(url)
        nextNominatePageUrl = response.nextPageUrl
        val videos = response.itemList.toVideoList()
        cachedMoninateVideos = cachedMoninateVideos + videos
        return videos
    }

    suspend fun getDailyVideos(): List<VideoUiModel> {
        val response = apiService.getDaily()
        nextDailyPageUrl = response.nextPageUrl
        val videos = response.itemList.toVideoList()
        cachedDailyVideos = videos
        return videos
    }

    suspend fun getMoreDailyVideos(): List<VideoUiModel> {
        val url = nextDailyPageUrl ?: return emptyList()
        val response = apiService.getDailyMore(url)
        nextDailyPageUrl = response.nextPageUrl

        val videos = response.itemList.toVideoList()
        cachedDailyVideos = cachedDailyVideos + videos
        return videos
    }


    suspend fun getVideoById(videoId: Long): VideoUiModel? {
        return (cachedDiscoverVideos + cachedMoninateVideos + cachedDailyVideos + cachedCommunityVideos+cachedRelatedVideos)
            .distinctBy { it.id }
            .find { it.id == videoId }
    }

    suspend fun getCommunityVideos(): List<VideoUiModel> {
        val response = apiService.getCommunityRecommend()
        nextCommunityPageUrl = response.nextPageUrl
        val videos = response.itemList.toVideoList()
        cachedCommunityVideos = videos
        return cachedCommunityVideos
    }

    suspend fun geCommunityVideosMore(): List<VideoUiModel> {
        val url = nextCommunityPageUrl ?: return emptyList()
        val response = apiService.getCommunityRecommendMore(url)
        nextCommunityPageUrl = response.nextPageUrl
        val videos = response.itemList.toVideoList()
        cachedCommunityVideos += videos
        return videos
    }
    suspend fun getRelatedVideos(videoId: Long): List<VideoUiModel> {
        val videos = apiService.getRelatedVideos(videoId)
            .itemList.toVideoList()
        cachedRelatedVideos = videos
        return videos
    }


    private fun List<HomeItemDto>.toVideoList(): List<VideoUiModel> {
        return flatMap { item ->
            when (item.type) {
                "videoSmallCard" -> listOf(item.data)
                "followCard" -> listOfNotNull(item.data.content?.data)
                "horizontalScrollCard" -> item.data.itemList
                    ?.flatMap { child ->
                        when (child.type) {
                            "videoSmallCard" -> listOf(child.data)
                            "followCard" -> listOfNotNull(child.data.content?.data)
                            else -> emptyList()
                        }
                    }
                    .orEmpty()
                "communityColumnsCard" -> listOfNotNull(
                    item.data.content
                        ?.takeIf { content -> content.type == "video" }
                        ?.data
                )
                "squareCardCollection" -> item.data.itemList?.map { it.data }.orEmpty()
                "columnCardList" -> item.data.itemList
                    ?.flatMap { child ->
                        when (child.type) {
                            "videoSmallCard" -> listOf(child.data)
                            "followCard" -> listOfNotNull(child.data.content?.data)
                            else -> emptyList()
                        }
                    }
                    .orEmpty()
                else -> emptyList()
            }
                .map { it.toVideoUiModel() }
                .filter { video ->
                    video.id > 0 &&
                            video.title.isNotBlank() &&
                            video.coverUrl?.isNotBlank() == true
                }
                .distinctBy { it.id }
        }
    }
}
