package com.vcube.SpringAIChatbot.Service;

import java.time.LocalDateTime;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

import com.vcube.SpringAIChatbot.Entity.ChatMessage;
import com.vcube.SpringAIChatbot.Repository.ChatRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ChatService {

    private final ChatClient chatClient;

    private final ChatRepository repository;

    public String generateResponse(String userMessage) {
    	
    	System.out.println("Service Received =[" + userMessage + "]");
    	
        String response =
                chatClient.prompt()
                        .user(userMessage)
                        .call()
                        .content();

        ChatMessage chat = new ChatMessage();

        chat.setUserMessage(userMessage);
        chat.setBotResponse(response);
        chat.setTimestamp(LocalDateTime.now());

        repository.save(chat);

        return response;
    }
}