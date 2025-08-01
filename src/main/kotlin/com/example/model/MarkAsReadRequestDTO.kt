package com.example.model

data class MarkAsReadRequestDTO(
    val messageId: Long,
    val senderId: Long,
    val readerId: Long
)