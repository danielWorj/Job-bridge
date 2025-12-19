package com.example.jobbridge.Controller.Offre;


import com.example.jobbridge.Entity.Offre.*;
import com.example.jobbridge.Entity.Response.ServerResponse;
import com.example.jobbridge.Entity.User.CompetenceCandidat;
import com.fasterxml.jackson.core.JsonProcessingException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/api/rhassistant/offre")
@CrossOrigin("*")
public interface OffreControllerInt {

    @GetMapping("/all")
    ResponseEntity<List<Offre>> getAllOffre();
    @GetMapping("/all/active")
    ResponseEntity<List<Offre>> getAllOffreIsActive();
    @GetMapping("/byid/{id}")
    ResponseEntity<Offre> findOffreById(@PathVariable Integer id);
    @PostMapping("/create")
    ResponseEntity<Integer> createOffre(@RequestParam("offre") String offre) throws JsonProcessingException;
    @GetMapping("/change/state/{id}")
    ResponseEntity<ServerResponse> changeState(@PathVariable Integer id );
    @GetMapping("/delete/{id}")
    ResponseEntity<ServerResponse> deleteOffre(@PathVariable Integer id);
    @GetMapping("/count")
    ResponseEntity<Integer> countNumberOfOffre();
    @GetMapping("/number/secteur")
    ResponseEntity<List<Integer>> allNumberOfOffreBySecteur();
    @GetMapping("/number/potentiel-candidat")
    ResponseEntity<List<Integer>> allNumberOfPotentielCandidatForAllOffre();

    @GetMapping("/secteur/all")
    ResponseEntity<List<Secteur>> findAllSecteur();
    @PostMapping("/secteur/create")
    ResponseEntity<ServerResponse> createSecteur(@RequestParam("secteur") String secteur) throws JsonProcessingException;
    @GetMapping("/secteur/delete/{id}")
    ResponseEntity<ServerResponse> deteleSecteur(@PathVariable Integer id);

    //TypeContrat
    @GetMapping("/typecontrat/all")
    ResponseEntity<List<TypeContrat>> findAllTypeContrat();

    @GetMapping("/typecontrat/create")
    ResponseEntity<ServerResponse> createTypeContrat(@RequestParam("typecontrat") String typecontrat) throws JsonProcessingException;

    @GetMapping("/typecontrat/delete/{id}")
    ResponseEntity<ServerResponse> deleteTypeContrat(@PathVariable Integer id);
    //Comptence

    @GetMapping("/competence/all/byoffre/{id}")
    ResponseEntity<List<Competence>> findAllCompetence(@PathVariable Integer id);
    @PostMapping("/competence/create")
    ResponseEntity<ServerResponse> createCompetence(@RequestParam("competence") String competence) throws JsonProcessingException;
    @GetMapping("/competence/delete/{id}")
    ResponseEntity<ServerResponse> deteleCompetence(@PathVariable Integer id);

    //Competence General

    @GetMapping("/competence-general/all")
    ResponseEntity<List<CompetenceGeneral>> findAllCompetenceGeneral();
    @GetMapping("/competence-general/all/bysecteur/{id}")
    ResponseEntity<List<CompetenceGeneral>> findAllCompetenceGeneralBySecteur(@PathVariable Integer id);
    @PostMapping("/competence-general/create")
    ResponseEntity<ServerResponse> createCompetenceGeneral(@RequestParam("competence-general") String competenceGeneral) throws JsonProcessingException;

    @GetMapping("/competence-candidat/all/bycandidat/{id}")
    ResponseEntity<List<CompetenceCandidat>> findAllCompetenceCandidatById(@PathVariable Integer id);

    @PostMapping("/competence-candidat/create")
    ResponseEntity<ServerResponse> createCompetenceCandidat(@RequestParam("competence-candidat") String competenceCandidat) throws JsonProcessingException;

    @PostMapping("/competence-candidat/delete/{id}")
    ResponseEntity<ServerResponse> deleteCompetenceCandidat(@PathVariable Integer id);

    //Avantage

    @GetMapping("/avantage/all/byoffre/{id}")
    ResponseEntity<List<Avantage>> findAllAvantage(@PathVariable Integer id);
    @PostMapping("/avantage/create")
    ResponseEntity<ServerResponse> createAvantage(@RequestParam("avantage") String avantage) throws JsonProcessingException;
    @GetMapping("/avantage/delete/{id}")
    ResponseEntity<ServerResponse> deteleAvantage(@PathVariable Integer id);



    //Technologie

    @GetMapping("/technologie/all/byoffre/{id}")
    ResponseEntity<List<Technologie>> findAllTechnologie(@PathVariable Integer id);
    @PostMapping("/technologie/create")
    ResponseEntity<ServerResponse> createTechnologie(@RequestParam("technologie") String technologie) throws JsonProcessingException;
    @GetMapping("/technologie/delete/{id}")
    ResponseEntity<ServerResponse> deteleTechnologie(@PathVariable Integer id);

}
