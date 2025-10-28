package com.frontdesk.aisupervisor.controller;

import com.frontdesk.aisupervisor.service.AIService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/ai")
@RequiredArgsConstructor
@CrossOrigin
public class AIController {
    private final AIService aiService;

    @PostMapping("/query")
    public String askAI(@RequestParam String question) {
        return aiService.handleCustomerQuery(question);
    }
}
