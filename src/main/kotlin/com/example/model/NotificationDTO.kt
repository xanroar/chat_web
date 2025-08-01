package com.example.model

data class NotificationDTO(
    val id: Long,
    val userId: Long,
    val type: String,
    val content: String,
    val isRead: Boolean = false
)