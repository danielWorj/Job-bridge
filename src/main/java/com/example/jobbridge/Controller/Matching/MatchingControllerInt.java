package com.example.jobbridge.Controller.Matching;

import com.example.jobbridge.Dto.ScoreID;
import com.example.jobbridge.Entity.Macthing.MatchingArchive;
import com.example.jobbridge.Entity.Macthing.MatchingModel;
import com.example.jobbridge.Entity.Response.ServerResponse;
import com.fasterxml.jackson.core.JsonProcessingException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/api/rhassistant/macthing")
@CrossOrigin("*")
public interface MatchingControllerInt {

    //cet api c'est pour les matching singulier du candidat et de l'offre
    @PostMapping("/save")
    ResponseEntity<ServerResponse> saveMatching(@RequestParam("matching") String matching) throws JsonProcessingException;
    @GetMapping("/delete/{id}")
    ResponseEntity<ServerResponse> deleteMatching(@PathVariable Integer id);
    //cet api c'est pour sauvegarde un macthing global
    @PostMapping("/matching-archive/create")
    ResponseEntity<Integer> archiveMatchingGlobal(@RequestParam("matchingglobal") String matching) throws JsonProcessingException;
    @PostMapping("/matching-archive/validationCandidature")
    ResponseEntity<ServerResponse> validationdeCandidature(@RequestBody List<ScoreID> scoreIDS);
    @GetMapping("/archivage/all")
    ResponseEntity<List<MatchingArchive>> getAllMatchingArchive();
    @GetMapping("/archivage/all/byoffer/{id}")
    ResponseEntity<MatchingArchive> getAllMatchingArchive(@PathVariable Integer id);
    @GetMapping("/archivage/findbyId/{id}")
    ResponseEntity<MatchingArchive> getMatchingArchiveById(@PathVariable Integer id);

    //Matching model
    @GetMapping("/matching-model/bymacthingarchive/{id}")
    ResponseEntity<List<MatchingModel>> findAllMacthingModelByMatchingArchive(@PathVariable Integer id);
    @PostMapping("/matching-model/save")
    ResponseEntity<ServerResponse> createMatchingModel(@RequestParam("matching") String matchingModel) throws JsonProcessingException;
    @GetMapping("/matching-model/byid/{id}")
    ResponseEntity<MatchingModel> findMatchingModelById(@PathVariable Integer id);
    @GetMapping("/matching-model/bycandidat/{id}")
    ResponseEntity<MatchingModel> findMatchingModelByCandidat(@PathVariable Integer id);


}
