package com.example.jobbridge.Controller.IA;


import com.example.jobbridge.Entity.IA.ResumeResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@RequestMapping("/api/rhassistant/ia")
@CrossOrigin("*")
public interface IAControllerInt {
    @GetMapping("/resume/{id}")
    public ResponseEntity<ResumeResponse> getResumeOfferById(@PathVariable  Integer id);

    @GetMapping("/competences/byoffer/{id}")
    public ResponseEntity<?> getCompetenceForOffre(@PathVariable Integer id);

    @GetMapping("/score/cv-offre")
    public ResponseEntity<?> getScoreCvAndOffre(@RequestParam("id") Integer id,  @RequestParam("cv") String cvName) throws IOException;

    @GetMapping("/pointamelioration/cv-offre")
    public ResponseEntity<?> getPointAmeliorationCvAndOffre(@RequestParam("id") Integer id,  @RequestParam("cv") String cvName) throws IOException;

    @PostMapping("/pointamelioration/cv")
    public ResponseEntity<?> getPointAmeliorationCv(@RequestParam("cv") String cvName) throws IOException;

    @GetMapping("/lettremotivation/cv-offre")
    public ResponseEntity<?> getLettreMotivationCvAndOffre(@RequestParam("id") Integer id, @RequestParam("cv") String cvName) throws IOException;

    @GetMapping("/preparationentretien/cv-offre")
    public ResponseEntity<?> getFichePrepartionForOffre(@RequestParam("id") Integer id ,  @RequestParam("cv") String cvName) throws IOException;


}
