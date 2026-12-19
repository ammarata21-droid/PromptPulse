
package com.novastack.promptpulse.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.novastack.promptpulse.model.UsageLog;
import com.novastack.promptpulse.repository.UsageLogRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.novastack.promptpulse.dto.UsageRequest;
import com.novastack.promptpulse.service.UsageService;
@RestController
@RequestMapping("/api/usages")
public class UsageController {
	private final UsageService usageService;
    private final UsageLogRepository usageLogRepository;
    public UsageController(UsageLogRepository usageLogRepository,
            UsageService usageService) {
    	this.usageLogRepository = usageLogRepository;
    	this.usageService = usageService;
}
    @GetMapping
    public List<UsageLog> getAllUsages() {
        return usageLogRepository.findAll();
    }
    @PostMapping
    public ResponseEntity<?> createUsage(@RequestBody UsageRequest request) {

        var usage = usageService.recordUsage(
            request.getEngineerId(),
            request.getModelId(),
            request.getInputTokens(),
            request.getOutputTokens(),
            request.getPurpose()
        );

        return ResponseEntity.status(HttpStatus.CREATED).body(usage);
    }
}
