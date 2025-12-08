package com.gustavoallves.peercodelive.controller;

import com.gustavoallves.peercodelive.dto.MessageDTO;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.stereotype.Controller;

@Controller
public class ChatController
{
    @MessageMapping("/chat.sendMessage")
    @SendTo("/topic/public")
    public MessageDTO sendMessage(MessageDTO messageDTO)
    {
        return messageDTO;
    }
}
