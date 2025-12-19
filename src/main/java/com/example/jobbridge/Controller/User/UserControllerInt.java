package com.example.jobbridge.Controller.User;

import com.example.jobbridge.Entity.Response.ServerResponse;
import com.example.jobbridge.Entity.User.Candidat;
import com.fasterxml.jackson.core.JsonProcessingException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@RequestMapping("/api/rhassistant/user")
@CrossOrigin("*")
public interface UserControllerInt {

    @GetMapping("/candidat/all")
    ResponseEntity<List<Candidat>> allCandidat();

    @GetMapping("/candidat/byid/{id}")
    ResponseEntity<Candidat> findCandidatById(@PathVariable Integer id);

    @GetMapping("/candidat/bysecteur/{id}")
    ResponseEntity<List<Candidat>> allCandidatBySecteur(@PathVariable Integer id);
    @PostMapping("/candidat/create")
    ResponseEntity<Integer> createCandidat(@RequestParam("candidat") String candidat , @RequestParam("cv")MultipartFile file) throws IOException;
    @PostMapping("/candidat/update")
    ResponseEntity<ServerResponse> updateCandidat(@RequestParam("candidat") String candidat) throws JsonProcessingException;
    @GetMapping("/candidat/delete/{id}")
    ResponseEntity<ServerResponse> deleteCandidat(@PathVariable Integer id);
    @GetMapping("/candidat/count")
    ResponseEntity<Integer> countCandidat();
    @GetMapping("/candidat/bycvname/{cvname}")
    ResponseEntity<Candidat> findCandidatByCvName(@PathVariable String cvname);

    @GetMapping("/candidat/number/bysecteur")
    ResponseEntity<List<Integer>> numberCandidatBySecteur();


}
