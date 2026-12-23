package com.shopsense.api.entity;

import jakarta.persistence.*;
import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "chat_messages", indexes = @Index(name = "idx_chat_messages_conversation_created", columnList = "conversation_id,created_at"))
public class ChatMessage {
    @Id @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "conversation_id", nullable = false)
    private Conversation conversation;

    @Column(nullable = false, length = 20)
    private String role;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String content;

    @Column(name = "tool_summary", columnDefinition = "TEXT")
    private String toolSummary;

    @Column(name = "product_refs", columnDefinition = "TEXT")
    private String productRefs;

    @Column(nullable = false, updatable = false)
    private Instant createdAt;

    @PrePersist
    void onCreate() { createdAt = Instant.now(); }

    public UUID getId() { return id; }
    public Conversation getConversation() { return conversation; }
    public void setConversation(Conversation conversation) { this.conversation = conversation; }
    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }
    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }
    public String getToolSummary() { return toolSummary; }
    public void setToolSummary(String toolSummary) { this.toolSummary = toolSummary; }
    public String getProductRefs() { return productRefs; }
    public void setProductRefs(String productRefs) { this.productRefs = productRefs; }
    public Instant getCreatedAt() { return createdAt; }
}
