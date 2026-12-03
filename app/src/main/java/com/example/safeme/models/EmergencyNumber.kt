package com.example.safeme.models

data class EmergencyNumber(
    val title: String,
    val number: String,
    val description: String,
    val iconResId: Int,
    val category: String,
    val badgeColorResId: Int
)
