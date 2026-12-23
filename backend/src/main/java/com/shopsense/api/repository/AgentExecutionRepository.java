package com.shopsense.api.repository;

import com.shopsense.api.entity.AgentExecution;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.UUID;

public interface AgentExecutionRepository extends JpaRepository<AgentExecution, UUID> {
}
