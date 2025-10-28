package com.frontdesk.aisupervisor.service;

import com.frontdesk.aisupervisor.model.HelpRequest;
import com.frontdesk.aisupervisor.model.KnowledgeBase;
import com.frontdesk.aisupervisor.repository.HelpRequestRepository;
import com.frontdesk.aisupervisor.repository.KnowledgeBaseRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class AIService {

    private final KnowledgeBaseRepository knowledgeBaseRepository;
    private final HelpRequestRepository helpRequestRepository;

    public String handleCustomerQuery(String question) {
        return knowledgeBaseRepository.findByQuestionIgnoreCase(question)
                .map(KnowledgeBase::getAnswer)
                .orElseGet(() -> escalateToHuman(question));
    }

    private String escalateToHuman(String question) {
        HelpRequest helpRequest = HelpRequest.builder()
                .question(question)
                .status("PENDING")
                .createdAt(LocalDateTime.now())
                .build();
        helpRequestRepository.save(helpRequest);

        System.out.println("AI: I don't know the answer. Escalating to supervisor...");
        System.out.println("Supervisor Notification: Need help answering -> " + question);

        return "Let me check with my supervisor and get back to you.";
    }
}
