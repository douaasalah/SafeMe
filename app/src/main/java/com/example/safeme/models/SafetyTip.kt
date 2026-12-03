package com.example.safeme.models

data class SafetyTip(
    val title: String,
    val category: String,
    val summary: String,
    val steps: List<String>,
    val iconResId: Int,
    val isUrgent: Boolean = false
)
