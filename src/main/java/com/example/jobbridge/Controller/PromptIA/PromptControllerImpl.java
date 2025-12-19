package com.example.jobbridge.Controller.PromptIA;


import com.example.jobbridge.Entity.Prompt.PromptIA;
import com.example.jobbridge.Entity.Response.ServerResponse;
import com.example.jobbridge.Repository.PromptIARepository;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;

import java.util.List;

@Controller
@RequiredArgsConstructor
public class PromptControllerImpl implements  PromptControllerInt{
    private PromptIARepository promptIARepository;

    @Override
    public ResponseEntity<List<PromptIA>> getAllPromptIA() {
        return ResponseEntity.ok(
                this.promptIARepository.findAll(Sort.by(Sort.Direction.DESC , "id"))
        );
    }

    @Override
    public ResponseEntity<PromptIA> getPromptiAByID(Integer id) {
        return ResponseEntity.ok(
                this.promptIARepository.findById(id).orElse(null)
        );
    }

    @Override
    public ResponseEntity<ServerResponse> createPromptIA(String prompt) throws JsonProcessingException {
        ServerResponse serverResponse = new ServerResponse();
        PromptIA promptIA = new ObjectMapper().readValue(prompt,PromptIA.class);

        serverResponse.setStatus(true);
        serverResponse.setMessage("Prompt IA creee");

        this.promptIARepository.save(promptIA);
        return ResponseEntity.ok(serverResponse);
    }

    @Override
    public ResponseEntity<ServerResponse> ablePrompt(Integer id) {

        ServerResponse serverResponse = new ServerResponse();

        this.promptIARepository.changeStatePrompt(id,true);

        serverResponse.setMessage("Le prompt a ete active");
        serverResponse.setStatus(true);

        return ResponseEntity.ok(serverResponse);
    }

    @Override
    public ResponseEntity<ServerResponse> disablePrompt(Integer id) {
        ServerResponse serverResponse = new ServerResponse();

        this.promptIARepository.changeStatePrompt(id,false);

        serverResponse.setMessage("Le prompt a ete desactive");
        serverResponse.setStatus(true);

        return ResponseEntity.ok(serverResponse);
    }
}
