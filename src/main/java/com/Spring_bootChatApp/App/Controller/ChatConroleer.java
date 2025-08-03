package com.Spring_bootChatApp.App.Controller;

import com.Spring_bootChatApp.App.Config.Model.ChatMessage;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ChatConroleer {
    @MessageMapping("sendMessage")
    @SendTo("/topic/messages")
    public ChatMessage sendMessage(ChatMessage message){
       return  message;
    }
    @GetMapping("chat")
    public String chat(){
        return "chat";
    }
}
