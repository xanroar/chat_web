package com.example.webSocketConfig

import com.example.model.ChatMessageDTO
import com.example.model.MarkAsReadRequestDTO
import com.example.model.NotificationDTO
import org.springframework.messaging.handler.annotation.MessageMapping
import org.springframework.messaging.handler.annotation.Payload
import org.springframework.messaging.simp.SimpMessagingTemplate
import org.springframework.messaging.simp.annotation.SendToUser
import org.springframework.stereotype.Controller
import java.security.Principal

@Controller
class WebSocketController(
    private val messagingTemplate: SimpMessagingTemplate
) {
    @MessageMapping("/chat.send")
    fun sendMessage(
        @Payload message: ChatMessageDTO,
        principal: Principal
    ) {
        // Сохраняем сообщение в БД (ваша логика)
        // saveMessage(message)

        // Отправляем сообщение получателю
        messagingTemplate.convertAndSendToUser(
            message.recipientId.toString(),
            "/topic/messages",
            message
        )

        // Можно также отправить копию себе (опционально)
        messagingTemplate.convertAndSendToUser(
            principal.name,
            "/topic/messages",
            message.copy(isOwn = true)
        )
    }

    // Отметка сообщения как прочитанного
    @MessageMapping("/chat.read")
    fun markAsRead(
        @Payload readRequest: MarkAsReadRequestDTO,
        principal: Principal
    ) {
        // Обновляем статус сообщения в БД
        // markMessageAsRead(readRequest.messageId)

        // Уведомляем отправителя о прочтении
        messagingTemplate.convertAndSendToUser(
            readRequest.senderId.toString(),
            "/topic/messages/read",
            readRequest
        )
    }

    // Уведомления (пример)
    @MessageMapping("/notifications")
    @SendToUser("/topic/notifications")
    fun handleNotification(
        @Payload notification: NotificationDTO,
        principal: Principal
    ): NotificationDTO {
        // Обработка уведомления
        return notification
    }
}