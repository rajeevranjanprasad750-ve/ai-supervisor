package com.frontdesk.aisupervisor.service;

import com.frontdesk.aisupervisor.model.HelpRequest;
import com.frontdesk.aisupervisor.model.KnowledgeBase;
import com.frontdesk.aisupervisor.repository.HelpRequestRepository;
import com.frontdesk.aisupervisor.repository.KnowledgeBaseRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class HelpRequestService {
    private final HelpRequestRepository helpRequestRepository;
    private final KnowledgeBaseRepository knowledgeBaseRepository;

    public List<HelpRequest> getPendingRequests() {
        return helpRequestRepository.findByStatus("PENDING");
    }

    public HelpRequest respondToRequest(Long id, String answer) {
        HelpRequest req = helpRequestRepository.findById(id).orElseThrow();
        req.setAnswer(answer);
        req.setStatus("RESOLVED");
        req.setResolvedAt(LocalDateTime.now());
        helpRequestRepository.save(req);

        // Save to knowledge base
        knowledgeBaseRepository.save(KnowledgeBase.builder()
                .question(req.getQuestion())
                .answer(answer)
                .build());

        System.out.println("AI: Thanks Supervisor! I’ll reply to customer: " + answer);
        return req;
    }
    public HelpRequest createRequest(String question) {
    HelpRequest req = HelpRequest.builder()
            .question(question)
            .status("PENDING")
            .createdAt(LocalDateTime.now())
            .build();

    System.out.println("AI: I couldn’t find the answer. Forwarding to supervisor...");
    return helpRequestRepository.save(req);
}

}
