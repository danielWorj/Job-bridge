package com.example.jobbridge.Controller.PromptIA;


import com.example.jobbridge.Entity.Prompt.PromptIA;
import com.example.jobbridge.Entity.Response.ServerResponse;
import com.fasterxml.jackson.core.JsonProcessingException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/api/rhassistant/prompt")
@CrossOrigin("*")
public interface PromptControllerInt {
    @GetMapping("/all")
    ResponseEntity<List<PromptIA>> getAllPromptIA();
    @GetMapping("/byid/{id}")
    ResponseEntity<PromptIA> getPromptiAByID(@PathVariable Integer id);

    @PostMapping("/create")
    ResponseEntity<ServerResponse> createPromptIA(@RequestParam("prompt") String prompt) throws JsonProcessingException;

    @GetMapping("/able/{id}")
    ResponseEntity<ServerResponse> ablePrompt(@PathVariable Integer id);

    @GetMapping("/disable/{id}")
    ResponseEntity<ServerResponse> disablePrompt(@PathVariable Integer id);
}
