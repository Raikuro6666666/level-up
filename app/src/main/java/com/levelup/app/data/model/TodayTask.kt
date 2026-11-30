package com.levelup.app.data.model

data class TodayTask(
    val id: String,
    val title: String,
    val category: String,
    val duration: String,
    val isComplete: Boolean = false,
)
