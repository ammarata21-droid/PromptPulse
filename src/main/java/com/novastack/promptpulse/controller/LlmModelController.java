package com.novastack.promptpulse.controller;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.novastack.promptpulse.model.LlmModel;
import com.novastack.promptpulse.repository.LlmModelRepository;
@RestController
@RequestMapping("/api/models")
public class LlmModelController {

    private final LlmModelRepository llmModelRepository;

    public LlmModelController(LlmModelRepository llmModelRepository) {
        this.llmModelRepository = llmModelRepository;
    }

    @GetMapping
    public List<LlmModel> getAllModels() {
        return llmModelRepository.findAll();
    }
}

