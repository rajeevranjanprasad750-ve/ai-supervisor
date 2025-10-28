package com.frontdesk.aisupervisor.controller;

import com.frontdesk.aisupervisor.model.KnowledgeBase;
import com.frontdesk.aisupervisor.service.KnowledgeBaseService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/knowledge-base")
@RequiredArgsConstructor
@CrossOrigin
public class KnowledgeBaseController {
    private final KnowledgeBaseService knowledgeBaseService;

    @GetMapping
    public List<KnowledgeBase> getAll() {
        return knowledgeBaseService.getAll();
    }

    @PostMapping
    public KnowledgeBase addEntry(@RequestBody KnowledgeBase knowledgeBase) {
        return knowledgeBaseService.addEntry(knowledgeBase);
    }
}
