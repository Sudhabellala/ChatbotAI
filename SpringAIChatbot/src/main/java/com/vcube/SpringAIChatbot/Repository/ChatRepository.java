package com.vcube.SpringAIChatbot.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.vcube.SpringAIChatbot.Entity.ChatMessage;

@Repository
public interface ChatRepository extends JpaRepository<ChatMessage, Long> {}
