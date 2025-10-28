package com.frontdesk.aisupervisor.controller;

import com.frontdesk.aisupervisor.model.HelpRequest;
import com.frontdesk.aisupervisor.service.HelpRequestService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/help-requests")
@RequiredArgsConstructor
@CrossOrigin
public class HelpRequestController {

    private final HelpRequestService helpRequestService;

    
    @PostMapping
    public HelpRequest create(@RequestBody Map<String, String> body) {
        String question = body.get("question");
        return helpRequestService.createRequest(question);
    }

    
    @GetMapping("/pending")
    public List<HelpRequest> getPending() {
        return helpRequestService.getPendingRequests();
    }

    
    @PostMapping("/{id}/response")
    public HelpRequest respond(@PathVariable Long id, @RequestBody Map<String, String> body) {
        String answer = body.get("answer");
        return helpRequestService.respondToRequest(id, answer);
    }
}
