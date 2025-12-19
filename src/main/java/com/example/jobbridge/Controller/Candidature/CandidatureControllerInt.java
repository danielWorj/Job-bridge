package com.example.jobbridge.Controller.Candidature;


import com.example.jobbridge.Dto.CandidatureDTO;
import com.example.jobbridge.Entity.Candidature.Candidature;
import com.example.jobbridge.Entity.Response.ServerResponse;
import com.fasterxml.jackson.core.JsonProcessingException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/api/rhassistant/candidature")
@CrossOrigin("*")
public interface CandidatureControllerInt {

    @GetMapping("/all")
    ResponseEntity<List<Candidature>> findAllCandidature();

    @GetMapping("/all/bycandidat/{id}")
    ResponseEntity<List<Candidature>> findAllCandidatureByCandidat(@PathVariable Integer id);


    @GetMapping("/all/byoffre/{id}")
    ResponseEntity<List<Candidature>> findAllCandidatureByOffre(@PathVariable Integer id);

    @PostMapping("/create/platform")
    ResponseEntity<ServerResponse> createCandidaturePlatform(@RequestParam("candidature") String candidature) throws JsonProcessingException;

    @GetMapping("/count")
    ResponseEntity<Integer> getCountCandidature();

    @GetMapping("/count/bycandidat/{id}")
    ResponseEntity<Integer> getCountCandidatureByCandidat(@PathVariable Integer id);
    @GetMapping("/count/byoffre/{id}")
    ResponseEntity<Integer> getCountCandidatureByOffre(@PathVariable Integer id);
    @PostMapping("/create/mobile")
    ResponseEntity<ServerResponse> createCandidatureMobile(CandidatureDTO candidatureDTO);
}
