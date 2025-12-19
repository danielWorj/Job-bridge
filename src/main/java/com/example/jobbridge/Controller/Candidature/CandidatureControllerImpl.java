package com.example.jobbridge.Controller.Candidature;


import com.example.jobbridge.Dto.CandidatureDTO;
import com.example.jobbridge.Entity.Candidature.Candidature;
import com.example.jobbridge.Entity.Candidature.StatusCandidature;
import com.example.jobbridge.Entity.Offre.Offre;
import com.example.jobbridge.Entity.Response.ServerResponse;
import com.example.jobbridge.Entity.User.Candidat;
import com.example.jobbridge.Repository.CandidatRepository;
import com.example.jobbridge.Repository.CandidatureRepository;
import com.example.jobbridge.Repository.OffreRepository;
import com.example.jobbridge.Repository.StatusCandidatureRepository;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;

import java.time.LocalDate;
import java.util.List;

@Controller
public class CandidatureControllerImpl implements CandidatureControllerInt{

    @Autowired
    private CandidatRepository candidatRepository;
    @Autowired
    private CandidatureRepository candidatureRepository;
    @Autowired
    private OffreRepository offreRepository;
    @Autowired
    private StatusCandidatureRepository statusCandidatureRepository;

    @Override
    public ResponseEntity<List<Candidature>> findAllCandidature() {
        return ResponseEntity.ok(
                this.candidatureRepository.findAll()
        );
    }

    @Override
    public ResponseEntity<List<Candidature>> findAllCandidatureByCandidat(Integer id) {
        Candidat candidat = this.candidatRepository.findById(id).orElse(null);
        return new ResponseEntity<>(this.candidatureRepository.findByCandidat(candidat), HttpStatus.OK);
    }



    @Override
    public ResponseEntity<List<Candidature>> findAllCandidatureByOffre(Integer id) {
        return ResponseEntity.ok(
                this.candidatureRepository.findByOffre(
                        this.offreRepository.findById(id).orElse(null)
                )
        );
    }

    @Override
    public ResponseEntity<ServerResponse> createCandidaturePlatform(String candidature) throws JsonProcessingException {
        ServerResponse serverResponse = new ServerResponse();

        CandidatureDTO candidatureDTO = new ObjectMapper().readValue(candidature, CandidatureDTO.class);

        Candidat candidat = this.candidatRepository.findById(candidatureDTO.getCandidat()).orElse(null);
        Offre offre = this.offreRepository.findById((candidatureDTO.getOffre())).orElse(null);
        StatusCandidature statusCandidature = this.statusCandidatureRepository.findById(candidatureDTO.getStatus()).orElse(null);

        Candidature candidatureDB = new Candidature();

        candidatureDB.setCandidat(candidat);
        candidatureDB.setOffre(offre);
        candidatureDB.setLocalDate(LocalDate.now());
        candidatureDB.setStatus(statusCandidature);
        candidatureDB.setLettreMotivation(candidatureDTO.getLettreMotivation());

        this.candidatureRepository.save(candidatureDB);

        serverResponse.setStatus(true);

        return new ResponseEntity<>(serverResponse,HttpStatus.CREATED);
    }

    @Override
    public ResponseEntity<Integer> getCountCandidature() {
        Integer c = this.candidatureRepository.countCandidature();
        return new  ResponseEntity(c, HttpStatus.OK);
    }

    @Override
    public ResponseEntity<Integer> getCountCandidatureByCandidat(Integer id) {
        return ResponseEntity.ok(
                this.candidatureRepository.countCandidatureByCandidat(
                        this.candidatRepository.findById(id).orElse(null)
                )
        );
    }

    @Override
    public ResponseEntity<Integer> getCountCandidatureByOffre(Integer id) {
        return ResponseEntity.ok(
                this.candidatureRepository.countCandidatureByOffre(
                        this.offreRepository.findById(id).orElse(null)
                )
        );
    }

    @Override
    public ResponseEntity<ServerResponse> createCandidatureMobile(CandidatureDTO candidatureDTO) {
        ServerResponse serverResponse = new ServerResponse();

        Candidat candidat = this.candidatRepository.findById(candidatureDTO.getCandidat()).orElse(null);
        Offre offre = this.offreRepository.findById((candidatureDTO.getOffre())).orElse(null);
        StatusCandidature statusCandidature = this.statusCandidatureRepository.findById(candidatureDTO.getStatus()).orElse(null);

        Candidature candidatureDB = new Candidature();

        candidatureDB.setCandidat(candidat);
        candidatureDB.setOffre(offre);
        candidatureDB.setLocalDate(LocalDate.now());
        candidatureDB.setStatus(statusCandidature);

        this.candidatureRepository.save(candidatureDB);

        serverResponse.setStatus(true);

        return new ResponseEntity<>(serverResponse,HttpStatus.CREATED);
    }
}
