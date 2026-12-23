package com.shopsense.api.service;

import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;

@Service
public class NotificationService {
    private final SimpMessagingTemplate messaging;

    public NotificationService(SimpMessagingTemplate messaging) {
        this.messaging = messaging;
    }

    public void sendUserNotification(String email, String type, String message) {
        messaging.convertAndSendToUser(email, "/queue/notifications", new Notification(type, message));
    }

    public void sendAgentProgress(String email, String toolName, String status) {
        messaging.convertAndSendToUser(email, "/queue/agent", new AgentProgress(toolName, status));
    }

    public record Notification(String type, String message) {}
    public record AgentProgress(String toolName, String status) {}
}
