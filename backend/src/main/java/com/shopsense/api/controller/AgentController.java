package com.shopsense.api.controller;

import com.shopsense.api.dto.AgentDtos.*;
import com.shopsense.api.service.AgentService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/ai")
public class AgentController {
    private final AgentService agent;

    public AgentController(AgentService agent) {
        this.agent = agent;
    }

    @PostMapping("/agent")
    public AgentResponse run(@Valid @RequestBody AgentRequest request, Authentication authentication) {
        return agent.run(request.conversationId(), request.query(), email(authentication));
    }

    @GetMapping("/conversations")
    public List<ConversationResponse> conversations(Authentication authentication) {
        return agent.listConversations(requireEmail(authentication));
    }

    @GetMapping("/conversations/{id}")
    public ConversationDetailResponse conversation(@PathVariable UUID id, Authentication authentication) {
        return agent.getConversation(id, requireEmail(authentication));
    }

    @DeleteMapping("/conversations/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteConversation(@PathVariable UUID id, Authentication authentication) {
        agent.deleteConversation(id, requireEmail(authentication));
    }

    private String requireEmail(Authentication authentication) {
        String email = email(authentication);
        if (email == null) throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Authentication required");
        return email;
    }

    private String email(Authentication authentication) {
        return authentication == null || !authentication.isAuthenticated() ? null : authentication.getName();
    }
}
