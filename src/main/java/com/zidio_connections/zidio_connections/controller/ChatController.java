package com.zidio_connections.zidio_connections.controller;

import com.zidio_connections.zidio_connections.entity.ChatSupport;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Controller;

@Controller
public class ChatController {

    private final SimpMessagingTemplate messagingTemplate;

    public ChatController(SimpMessagingTemplate messagingTemplate) {
        this.messagingTemplate = messagingTemplate;
    }

    @MessageMapping("/chat.sendMessage")
    @SendTo("/topic/public")
    public ChatSupport sendMessage(@Payload ChatSupport chatSupport) {
        return chatSupport;
    }

    @MessageMapping("/chat.sendPrivateMessage")
    public void sendPrivateMessage(@Payload ChatSupport chatSupport) {
        messagingTemplate.convertAndSendToUser(
                String.valueOf(chatSupport.getReceiverId()),
                "/topic/private",
                chatSupport
        );
    }
}
