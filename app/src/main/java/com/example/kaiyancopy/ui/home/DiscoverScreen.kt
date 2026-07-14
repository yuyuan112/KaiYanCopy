package com.example.kaiyancopy.ui.home

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.graphics.Color
import kotlinx.coroutines.delay
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import com.example.kaiyancopy.R
import com.example.kaiyancopy.data.remote.dto.HomeItemDto
import com.example.kaiyancopy.ui.component.DiscoverImageCard
import com.example.kaiyancopy.ui.component.toKaiYanImageUrl
import java.net.URLDecoder

@Composable
fun DiscoverScreen(
    items: List<HomeItemDto>,
    onVideoClick: (Long) -> Unit,
    onUrlClick: (String) -> Unit,
    onLoadMore: () -> Unit
) {
    LazyColumn(
        contentPadding = PaddingValues(vertical = 8.dp)
    ) {
        items(items) { item ->
            DiscoverItem(
                item = item,
                onVideoClick = onVideoClick,
                onUrlClick = onUrlClick
            )
        }
    }
}

@Composable
private fun DiscoverItem(
    item: HomeItemDto,
    onVideoClick: (Long) -> Unit,
    onUrlClick: (String) -> Unit
) {

    when (item.type) {
//栏目
        "banner",
        "squareCardOfColumn" -> DiscoverImageCard(
            item = item,
            onClick = item.data.actionUrl.toWebViewUrl()?.let { url ->
                { onUrlClick(url) }
            }
        )
//滑动图
        "horizontalScrollCard" -> {
            HorizontalCardList(item = item, onUrlClick = onUrlClick)
        }
        //

        "columnCardList" -> {
            item.data.header?.title?.takeIf { it.isNotBlank() }?.let { title ->
                Text(text = title, modifier = Modifier.padding(16.dp))
            }
            item.data.itemList.orEmpty().forEach { child ->
                DiscoverItem(
                    item = child,
                    onVideoClick = onVideoClick,
                    onUrlClick = onUrlClick
                )
            }
        }
        "briefCard" -> BriefCard(item, onUrlClick = onUrlClick)
        "textCard" -> TextCard(item, onUrlClick = onUrlClick)
    }
}

@Composable
private fun HorizontalCardList(
    item: HomeItemDto,
    onUrlClick: (String) -> Unit
) {
    val banners = item.data.itemList.orEmpty()
    if (banners.isEmpty()) return
    //无限轮播
    val pageCount = Int.MAX_VALUE
    val initialPage = pageCount / 2 - (pageCount / 2 % banners.size)
    val pagerState = rememberPagerState(initialPage = initialPage) { pageCount }

    LaunchedEffect(pagerState, banners.size) {
        while (true) {
            delay(3000)
            pagerState.animateScrollToPage(
                page = pagerState.currentPage + 1,
                //翻页延迟
                animationSpec = tween(durationMillis = 600)
            )
        }
    }
    BoxWithConstraints(
        modifier = Modifier
            .fillMaxWidth()
            .height(180.dp)
    ) {
        val cardWidth = maxWidth - 16.dp - 40.dp
        HorizontalPager(
            state = pagerState,
            contentPadding = PaddingValues(start = 16.dp, end = 40.dp),
            pageSpacing = 10.dp,
            modifier = Modifier.fillMaxSize()
        ) { page ->
            val banner = banners[page % banners.size]
            val imageUrl = banner.data.image.orEmpty()
                .ifBlank { banner.data.cover?.detail.orEmpty() }
                .ifBlank { banner.data.cover?.feed.orEmpty() }
                .toKaiYanImageUrl()

            val webUrl = banner.data.actionUrl.toWebViewUrl()
            AsyncImage(
                model = imageUrl,
                contentDescription = banner.data.title.orEmpty(),
                modifier = Modifier
                    .width(cardWidth)
                    .fillMaxHeight()
                    .clip(MaterialTheme.shapes.large)
                    .clickableIfNotNull(webUrl?.let { url ->
                        { onUrlClick(url) }
                    }),
                contentScale = ContentScale.Crop
            )
        }

        Row(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 10.dp),
            horizontalArrangement = Arrangement.spacedBy(6.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            val currentIndex = pagerState.currentPage % banners.size

            repeat(banners.size) { index ->
                Box(
                    modifier = Modifier
                        .size(if (index == currentIndex) 8.dp else 6.dp)
                        .clip(CircleShape)
                        .background(
                            if (index == currentIndex) {
                                Color.White
                            } else {
                                Color.White.copy(alpha = 0.5f)
                            }
                        )
                )
            }
        }
    }
}

@Composable
private fun BriefCard(
    item: HomeItemDto,
    onUrlClick: (String) -> Unit
) {
    val title = item.data.title.orEmpty().ifBlank { item.data.description.orEmpty() }
    val icon = item.data.icon.orEmpty()
    if (title.isBlank() && icon.isBlank()) return
    val iconShape = if (item.data.iconType.orEmpty() == "round") {
        CircleShape
    } else {
        RoundedCornerShape(4.dp)
    }
    val webUrl = item.data.actionUrl.toWebViewUrl()
    Row(
        modifier = Modifier
            .clickableIfNotNull(webUrl?.let { url -> { onUrlClick(url) } })
            .padding(horizontal = 16.dp, vertical = 8.dp)
    ) {
        if (icon.isNotBlank()) {
            AsyncImage(
                model = icon.toKaiYanImageUrl(),
                contentDescription = item.data.title.orEmpty(),
                modifier = Modifier
                    .size(48.dp)
                    .clip(iconShape),
                contentScale = ContentScale.Crop,
                placeholder = painterResource(R.drawable.cover_mountain),
                error = painterResource(R.drawable.cover_mountain)
            )
        }

        Column(modifier = Modifier.padding(start = 12.dp)) {
            val itemTitle = item.data.title.orEmpty()
            val description = item.data.description.orEmpty()
            if (itemTitle.isNotBlank()) {
                Text(
                    text = itemTitle,
                    style = MaterialTheme.typography.titleMedium
                )
            }
            if (description.isNotBlank()) {
                Text(
                    text = description,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

@Composable
private fun TextCard(
    item: HomeItemDto,
    onUrlClick: (String) -> Unit
) {
    val text = item.data.text.orEmpty()
        .ifBlank { item.data.title.orEmpty() }
        .ifBlank { item.data.description.orEmpty() }

    if (text.isBlank()) return

    when (item.data.type.orEmpty()) {
        "footer2" -> FooterTextCard(text = text)
        "header5",
        "header7" -> SectionTitleCard(
            text = text,
            rightText = item.data.rightText.orEmpty(),
            onRightClick = item.data.actionUrl.toWebViewUrl()?.let { url ->
                { onUrlClick(url) }
            }
        )

        else -> {
            val webUrl = item.data.actionUrl.toWebViewUrl()
            Text(
                text = text,
                modifier = Modifier
                    .clickableIfNotNull(webUrl?.let { url -> { onUrlClick(url) } })
                    .padding(horizontal = 16.dp, vertical = 12.dp),
                style = MaterialTheme.typography.bodyMedium
            )
        }
    }
}

@Composable
private fun SectionTitleCard(
    text: String,
    rightText: String,
    onRightClick: (() -> Unit)? = null
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 14.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = text,
            modifier = Modifier.weight(1f),
            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold)
        )
        if (rightText.isNotBlank()) {
            Text(
                text = rightText,
                modifier = Modifier.clickableIfNotNull(onRightClick),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
private fun FooterTextCard(text: String) {
    Text(
        text = text,
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 14.dp),
        textAlign = TextAlign.Center,
        style = MaterialTheme.typography.bodyMedium,
        color = MaterialTheme.colorScheme.primary
    )
}

private fun String?.toWebViewUrl(): String? {
    val actionUrl = this ?: return null
    if (!actionUrl.startsWith("eyepetizer://webview/")) return null
    return try {
        val query = actionUrl.substringAfter("?")
        val encodedUrl = query
            .split("&")
            .firstOrNull { it.startsWith("url=") }
            ?.removePrefix("url=")
            ?: return null
        URLDecoder.decode(encodedUrl, "UTF-8")
    } catch (_: Exception) {
        null
    }
}

private fun Modifier.clickableIfNotNull(
    onClick: (() -> Unit)?
): Modifier {
    return if (onClick == null) {
        this
    } else {
        clickable(onClick = onClick)
    }
}
