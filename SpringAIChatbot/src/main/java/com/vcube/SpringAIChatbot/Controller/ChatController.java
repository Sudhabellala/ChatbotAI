package com.vcube.SpringAIChatbot.Controller;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.vcube.SpringAIChatbot.Dto.ChatRequest;
import com.vcube.SpringAIChatbot.Dto.ChatResponse;
import com.vcube.SpringAIChatbot.Service.ChatService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/chat")
@CrossOrigin("*")
@RequiredArgsConstructor
public class ChatController {

    private final ChatService service;

    @PostMapping
    public ChatResponse chat(@RequestBody ChatRequest request) {

        System.out.println("Received = " + request.getMessage());

        String result = service.generateResponse(request.getMessage());

        return new ChatResponse(result);
    }
}