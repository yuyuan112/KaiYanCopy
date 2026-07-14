package com.example.kaiyancopy.ui.component

fun String.toKaiYanImageUrl(): String {
    return trim()
        .replace("http://img.kaiyanapp.com/", "https://ali-img.kaiyanapp.com/")
        .replace("https://img.kaiyanapp.com/", "https://ali-img.kaiyanapp.com/")
        .replace("http://ali-img.kaiyanapp.com/", "https://ali-img.kaiyanapp.com/")
}
