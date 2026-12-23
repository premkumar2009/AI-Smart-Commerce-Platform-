package com.shopsense.api.repository;

import com.shopsense.api.entity.Conversation;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface ConversationRepository extends JpaRepository<Conversation, UUID> {
    List<Conversation> findByUserEmailIgnoreCaseAndActiveTrueOrderByUpdatedAtDesc(String email);
    Optional<Conversation> findByIdAndUserEmailIgnoreCase(UUID id, String email);
}
