package com.example.kaiyancopy.ui.mine

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp

@Composable
fun MineScreen(
    onFavoriteClick:()-> Unit,
    modifier: Modifier = Modifier
) {
    val menuItems = listOf(
        "我的关注",
        "我的收藏",
        "视频功能声明",
        "用户协议",
        "版权声明",
        "关于作者"
    )

    Surface(
        modifier = modifier.fillMaxSize(),
        color = Color.White
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 20.dp)
            ) {
                MoreButton(
                    modifier = Modifier.align(Alignment.CenterEnd)
                )
            }

            Spacer(modifier = Modifier.height(20.dp))
            Avatar()
            Spacer(modifier = Modifier.height(18.dp))

            Text(
                text = "点击登录即可评论及发布内容",
                color = Color(0xFF666666),
                style = MaterialTheme.typography.bodyMedium
            )

            Spacer(modifier = Modifier.height(26.dp))


            menuItems.forEach { title ->
                MineMenuItem(title = title,
                    Onclick ={if(title=="我的收藏"){
                        onFavoriteClick()
                    }

                    }
                )
            }

            Spacer(modifier = Modifier.weight(1f))

        }
    }
}

@Composable
private fun MoreButton(
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .size(28.dp)
            .clip(CircleShape)
            .clickable { },
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = "...",
            color = Color(0xFF333333),
            style = MaterialTheme.typography.titleMedium,
            textAlign = TextAlign.Center
        )
    }
}

@Composable
private fun Avatar(
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .size(58.dp)
            .clip(CircleShape)
            .background(Color(0xFFE8F0E9)),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = "我",
            color = Color(0xFF2F3A33),
            fontWeight = FontWeight.Bold,
            style = MaterialTheme.typography.titleLarge
        )
    }
}


@Composable
private fun StatItem(
    text: String
) {
    Row(
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = "♡",
            color = Color(0xFFC7C7C7),
            style = MaterialTheme.typography.titleMedium
        )
        Spacer(modifier = Modifier.width(8.dp))
        Text(
            text = text,
            color = Color(0xFF9E9E9E),
            style = MaterialTheme.typography.bodyMedium
        )
    }
}

@Composable
private fun MineMenuItem(
    title: String,
    modifier: Modifier = Modifier,
    Onclick: ()-> Unit
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(48.dp)
            .clickable (onClick = Onclick),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = title,
            color = Color(0xFF222222),
            style = MaterialTheme.typography.bodyLarge
        )
    }
}
