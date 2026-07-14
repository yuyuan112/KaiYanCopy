package com.example.kaiyancopy.ui.component

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import com.example.kaiyancopy.R
import com.example.kaiyancopy.data.remote.dto.HomeItemDto

@Composable
fun DiscoverImageCard(
    item: HomeItemDto,
    modifier: Modifier = Modifier.fillMaxWidth(),
    onClick: (() -> Unit)? = null
) {
    val imageUrl = item.data.image.orEmpty()
        .ifBlank { item.data.cover?.detail.orEmpty() }
        .ifBlank { item.data.cover?.feed.orEmpty() }
        .ifBlank { item.data.icon.orEmpty() }
        .toKaiYanImageUrl()

    if (imageUrl.isBlank()) return

    Box(
        modifier = modifier
            .height(180.dp)
            .clickableIfNotNull(onClick)
            .padding(horizontal = 16.dp, vertical = 6.dp)
    ) {
        AsyncImage(
            model = imageUrl,
            contentDescription = item.data.title.orEmpty(),
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop,
            placeholder = painterResource(R.drawable.cover_mountain),
            error = painterResource(R.drawable.cover_mountain)
        )

        val title = item.data.title.orEmpty().ifBlank { item.data.text.orEmpty() }
        val desc = item.data.description.orEmpty().ifBlank { item.data.subTitle.orEmpty() }
        if (title.isNotBlank() || desc.isNotBlank()) {
            Column(
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .fillMaxWidth()
                    .background(Color.Black.copy(alpha = 0.35f))
                    .padding(12.dp)
            ) {
                if (title.isNotBlank()) {
                    Text(text = title, color = Color.White)
                }
                if (desc.isNotBlank()) {
                    Text(text = desc, color = Color.White)
                }
            }
        }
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
