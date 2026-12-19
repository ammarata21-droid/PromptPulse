package com.novastack.promptpulse.controller;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.novastack.promptpulse.model.Engineer;
import com.novastack.promptpulse.repository.EngineerRepository;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import com.novastack.promptpulse.dto.QuotaResponse;
import com.novastack.promptpulse.service.UsageService;
import org.springframework.web.bind.annotation.PathVariable;
@RestController
@RequestMapping("/api/engineers")
public class EngineerController {
    private final EngineerRepository engineerRepository;
    private final UsageService usageService;
    public EngineerController(EngineerRepository engineerRepository,
            UsageService usageService) {
    	this.engineerRepository = engineerRepository;
    	this.usageService = usageService;
}
    @GetMapping
    public List<Engineer> getAllEngineers() {
        return engineerRepository.findAll();
    }
    @GetMapping("/{id}/quota")
    public QuotaResponse getEngineerQuota(@PathVariable Long id) {
        try {
            return usageService.getEngineerQuota(id);
        } catch (RuntimeException e) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "Engineer not found");
        }
    }
}

