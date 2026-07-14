package com.example.kaiyancopy.ui.component

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable

@Composable
fun ErrorContent(message: String,onRetry:()-> Unit) {
    Column {
        Text(text = message)
        Button(onClick = onRetry) {
            Text(text = "重试")
        }
    }
}