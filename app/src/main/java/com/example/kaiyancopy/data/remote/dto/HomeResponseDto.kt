package com.example.kaiyancopy.data.remote.dto

data class HomeResponseDto(
    val itemList: List<HomeItemDto> = emptyList(),
    val nextPageUrl: String?=null
)

data class HomeItemDto(
    val type: String="",
    val data: HomeItemDataDto =HomeItemDataDto()
)

data class HomeItemDataDto(
    val id: Long = 0,
    val title: String = "",
    val description: String = "",
    val category: String = "",
    val duration: Long = 0,
    val author: AuthorDto? = null,
    val owner: OwnerDto? = null,
    val cover: CoverDto? = null,
    val content: HomeItemDto?=null,
    val itemList: List<HomeItemDto>? =null,
    val type: String = "",
    val image: String = "",
    val actionUrl: String = "",
    val text: String = "",
    val rightText: String = "",
    val icon: String = "",
    val iconType: String = "",
    val shade: Boolean = false,
    val urls: List<String>? = null,
    val subTitle: String? = null,
    val bgPicture: String? = null,
    val dataType: String? = null,
    val header: HeaderDto? = null,
    val playUrl: String? = null,
    val playInfo: List<PlayInfoDto>? = null

)

data class PlayInfoDto(
    val name: String = "",
    val type: String = "",
    val url: String = ""
)

data class HeaderDto(
    val title: String? = null,
    val rightText: String? = null,
    val icon: String? = null,
    val description: String? = null,
    val actionUrl: String? = null,
    val issuerName: String? = null
)
data class AuthorDto(
    val name: String = "",
    val icon: String = "",
    val description: String = ""
)

data class OwnerDto(
    val nickname: String = "",
    val avatar: String = "",
    val description: String? = null
)

data class CoverDto(
    val feed: String = "",
    val detail: String="",
    val blurred: String=""
)
