package com.example.model

data class ChatMessageDTO(
    val id: Long? = null,
    val senderId: Long,
    val recipientId: Long,
    val content: String,
    val timestamp: Long = System.currentTimeMillis(),
    val isRead: Boolean = false,
    val isOwn: Boolean = false
){
    //constructor(email: String, password: String, permissions: Set<Permission>) : this(email, password, setOf(), permissions)
}