package com.example.kaiyancopy.data.remote.mapper

import com.example.kaiyancopy.R
import com.example.kaiyancopy.data.model.VideoUiModel
import com.example.kaiyancopy.data.remote.dto.HomeItemDataDto


fun HomeItemDataDto.toVideoUiModel(): VideoUiModel {
    val displayTitle = title
        .ifBlank { description }
        .ifBlank { text }
        .ifBlank { subTitle.orEmpty() }

    return VideoUiModel(
        id = id,
        title = displayTitle,
        description = description,
        coverRes = R.drawable.cover_mountain,
        coverUrl = cover?.detail
            ?.takeIf { it.isNotBlank() }
            ?: cover?.feed?.takeIf { it.isNotBlank() }
            ?: image.takeIf { it.isNotBlank() }?.toKaiYanImageUrl(),
        authorName = author?.name ?: owner?.nickname.orEmpty(),
        authorAvatar = author?.icon ?: owner?.avatar,
        category = category.ifBlank { "社区" },
        duration = formatDuration(duration),
        playUrl = playUrl ?: playInfo?.firstOrNull { it.url.isNotBlank() }?.url
    )
}

private fun String.toKaiYanImageUrl(): String {
    return trim()
        .replace("http://img.kaiyanapp.com/", "https://ali-img.kaiyanapp.com/")
        .replace("https://img.kaiyanapp.com/", "https://ali-img.kaiyanapp.com/")
        .replace("http://ali-img.kaiyanapp.com/", "https://ali-img.kaiyanapp.com/")
}

private fun formatDuration(seconds: Long): String {
    val minute = seconds / 60
    val second = seconds % 60
    return "%02d:%02d".format(minute, second)
}
