package com.frontdesk.aisupervisor.service;

import com.frontdesk.aisupervisor.model.KnowledgeBase;
import com.frontdesk.aisupervisor.repository.KnowledgeBaseRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class KnowledgeBaseService {
    private final KnowledgeBaseRepository knowledgeBaseRepository;

    public List<KnowledgeBase> getAll() {
        return knowledgeBaseRepository.findAll();
    }
    
    public KnowledgeBase addEntry(KnowledgeBase knowledgeBase) {
        return knowledgeBaseRepository.save(knowledgeBase);
    }
}
