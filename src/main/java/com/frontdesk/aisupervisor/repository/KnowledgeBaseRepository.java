package com.frontdesk.aisupervisor.repository;

import com.frontdesk.aisupervisor.model.KnowledgeBase;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface KnowledgeBaseRepository extends JpaRepository<KnowledgeBase, Long> {
    Optional<KnowledgeBase> findByQuestionIgnoreCase(String question);
}
