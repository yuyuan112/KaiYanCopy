package com.example.kaiyancopy.ui.component

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import com.example.kaiyancopy.data.model.VideoUiModel

@Composable
fun VideoItem(
    video: VideoUiModel,
    modifier: Modifier = Modifier,
    descriptionMaxLines: Int=Int.MAX_VALUE,
    onClick:()-> Unit={},

) {
    Card(modifier = modifier.fillMaxWidth()
        .clickable{onClick()}
    ) {

        Column {
            AsyncImage(model = video.coverUrl?:video.coverRes,
                        contentDescription = video.title,
                modifier= Modifier.fillMaxWidth()
                                    .height(180.dp),
                contentScale= ContentScale.Crop
                )
        }
        Column(modifier = Modifier.padding(12.dp)) {
            Text(
                text = video.title,
                style = MaterialTheme.typography.titleMedium
            )
            Text(
                text = video.description,
                style = MaterialTheme.typography.bodyMedium,
                maxLines = descriptionMaxLines

            )
            Text(
                text = "${video.category} / ${video.duration}",
                style = MaterialTheme.typography.bodySmall
            )
        }
    }
}
