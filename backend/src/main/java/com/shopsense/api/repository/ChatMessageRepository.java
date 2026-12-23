package com.shopsense.api.repository;

import com.shopsense.api.entity.ChatMessage;
import com.shopsense.api.entity.Conversation;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.UUID;

public interface ChatMessageRepository extends JpaRepository<ChatMessage, UUID> {
    List<ChatMessage> findTop20ByConversationOrderByCreatedAtDesc(Conversation conversation);
}
