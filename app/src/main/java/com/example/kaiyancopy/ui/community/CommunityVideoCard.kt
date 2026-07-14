package com.example.kaiyancopy.ui.community

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import com.example.kaiyancopy.R
import com.example.kaiyancopy.data.model.VideoUiModel

@Composable
fun CommunityVideoCard(
    video: VideoUiModel,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .clickable { onClick() }
    ) {
        Column {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                AsyncImage(
                    model = video.authorAvatar,
                    contentDescription = video.authorName,
                    modifier = Modifier
                        .size(38.dp)
                        .clip(CircleShape),
                    contentScale = ContentScale.Crop,
                    placeholder = painterResource(R.drawable.cover_mountain),
                    error = painterResource(R.drawable.cover_mountain)
                )

                Column(modifier = Modifier.padding(start = 10.dp)) {
                    Text(
                        text = video.authorName.ifBlank { "开眼用户" },
                        style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.SemiBold)
                    )
                    Text(
                        text = "${video.category} / ${video.duration}",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            val contentText = video.description.ifBlank { video.title }
            if (contentText.isNotBlank()) {
                Text(
                    text = contentText,
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp),
                    style = MaterialTheme.typography.bodyMedium
                )
            }

            AsyncImage(
                model = video.coverUrl ?: video.coverRes,
                contentDescription = video.title,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(220.dp)
                    .padding(top = 8.dp),
                contentScale = ContentScale.Crop,
                placeholder = painterResource(R.drawable.cover_mountain),
                error = painterResource(R.drawable.cover_mountain)
            )
        }
    }
}
