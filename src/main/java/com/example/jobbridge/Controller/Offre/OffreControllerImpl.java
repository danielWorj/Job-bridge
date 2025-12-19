package com.example.jobbridge.Controller.Offre;

import com.example.jobbridge.Dto.*;
import com.example.jobbridge.Entity.Offre.*;
import com.example.jobbridge.Entity.Response.ServerResponse;
import com.example.jobbridge.Entity.User.Candidat;
import com.example.jobbridge.Entity.User.CompetenceCandidat;
import com.example.jobbridge.Repository.*;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Controller
public class OffreControllerImpl implements  OffreControllerInt{
    @Autowired
    private OffreRepository offreRepository;
    @Autowired
    private SecteurRepository secteurRepository;
    @Autowired
    private TypeContratRepository typeContratRepository;
    @Autowired
    private CandidatRepository candidatRepository ;
    @Autowired
    private CompetenceRepository competenceRepository;
    @Autowired
    private AvantageRepository avantageRepository;
    @Autowired
    private TechnologieRepository technologieRepository ;
    @Autowired
    private CompetenceCandidatRepository competenceCandidatRepository;
    @Autowired
    private CompetenceGeneralRepository competenceGeneralRepository;

    @Override
    public ResponseEntity<List<Offre>> getAllOffre() {
        return ResponseEntity.ok(
                this.offreRepository.findAll(Sort.by(Sort.Direction.DESC , "id"))
        );
    }

    @Override
    public ResponseEntity<List<Offre>> getAllOffreIsActive() {
        return ResponseEntity.ok(
                this.offreRepository.findAllByIsActiveIsTrue()
        );
    }

    @Override
    public ResponseEntity<Offre> findOffreById(Integer id) {
        return ResponseEntity.ok(this.offreRepository.findById(id).orElse(null));
    }

    @Override
    public ResponseEntity<Integer> createOffre(String offre) throws JsonProcessingException {
        ServerResponse serverResponse = new ServerResponse();

        OffreDTO offreDTO = new ObjectMapper().readValue(offre, OffreDTO.class);

        Offre offreToSave = new Offre();

        offreToSave.setIntitule(offreDTO.getIntitule());
        offreToSave.setDescription(offreDTO.getDescription());
        offreToSave.setLocalisation(offreDTO.getLocalisation());
        offreToSave.setEntreprise(offreDTO.getEntreprise());
        offreToSave.setDate(LocalDate.now());
        offreToSave.setSalaireMin(offreDTO.getSalaireMin());
        offreToSave.setSalaireMax(offreDTO.getSalaireMax());
        offreToSave.setIsActive(false);

        offreToSave.setTypeContrat(
                this.typeContratRepository.findById(offreDTO.getTypeContrat()).orElse(null)
        );

        offreToSave.setSecteur(
                this.secteurRepository.findById(offreDTO.getSecteur()).orElse(null)
        );
        System.out.println("Offre pour creation :"+offreToSave);

        serverResponse.setMessage("L'offre a bien ete cree");
        serverResponse.setStatus(true);

        this.offreRepository.save(offreToSave);
        //Recuperation du dernier offer id qu'on va renvoyer
        Offre lastOffre = this.offreRepository.findTopByOrderByIdDesc();


        Integer id = lastOffre.getId();
        return ResponseEntity.ok(id);
    }

    @Override
    public ResponseEntity<ServerResponse> changeState(Integer id) {
        Offre offre = this.offreRepository.findById(id).orElse(null);

        if (offre.getIsActive() ){
            offre.setIsActive(false);
        }else{
            offre.setIsActive(true);
        }
        System.out.println("Voici l'etat de l'offre :"+ offre.getIsActive());
        this.offreRepository.save(offre);

        ServerResponse serverResponse = new ServerResponse();

        serverResponse.setStatus(true);

        return  ResponseEntity.ok(serverResponse);
    }

    @Override
    public ResponseEntity<ServerResponse> deleteOffre(Integer id) {
        ServerResponse serverResponse = new ServerResponse();

        serverResponse.setMessage("L'offre a bien ete supprime");
        serverResponse.setStatus(true);

        this.offreRepository.deleteById(id);

        return ResponseEntity.ok(serverResponse);
    }

    @Override
    public ResponseEntity<Integer> countNumberOfOffre() {
        return ResponseEntity.ok(
                this.offreRepository.countOffre()
        );
    }

    @Override
    public ResponseEntity<List<Secteur>> findAllSecteur() {
        return ResponseEntity.ok(
                this.secteurRepository.findAll(
                        Sort.by(Sort.Direction.DESC , "id")
                )
        );
    }

    @Override
    public ResponseEntity<ServerResponse> createSecteur(String secteur) throws JsonProcessingException {
        ServerResponse serverResponse=  new ServerResponse();

        Secteur secteur1 = new ObjectMapper().readValue(secteur, Secteur.class);
        Secteur secteurDB = new Secteur();

        secteurDB.setIntitule(secteur1.getIntitule());
        secteurDB.setDesription(secteur1.getDesription());

        this.secteurRepository.save(secteurDB);

        serverResponse.setMessage("Un nouveau secteur a ete cree");
        serverResponse.setStatus(true);
        return new ResponseEntity<>(serverResponse, HttpStatus.CREATED);
    }

    @Override
    public ResponseEntity<ServerResponse> deteleSecteur(Integer id) {
        ServerResponse serverResponse = new ServerResponse();
        this.secteurRepository.deleteById(id);
        serverResponse.setMessage("Un nouveau secteur a ete supprime");
        serverResponse.setStatus(true);
        return new ResponseEntity<>(serverResponse,HttpStatus.OK);
    }

    @Override
    public ResponseEntity<List<TypeContrat>> findAllTypeContrat() {
        return ResponseEntity.ok(
                this.typeContratRepository.findAll(Sort.by(Sort.Direction.DESC , "id"))
        );
    }

    @Override
    public ResponseEntity<ServerResponse> createTypeContrat(String typecontrat) throws JsonProcessingException {
        ServerResponse serverResponse =new ServerResponse();
        TypeContrat typeContrat = new ObjectMapper().readValue(typecontrat, TypeContrat.class);

        System.out.println(typeContrat);

        this.typeContratRepository.save(typeContrat);

        serverResponse.setStatus(true);

        return ResponseEntity.ok(serverResponse);
    }

    @Override
    public ResponseEntity<ServerResponse> deleteTypeContrat(Integer id) {
        ServerResponse serverResponse = new ServerResponse();
        this.typeContratRepository.deleteById(id);
        serverResponse.setStatus(true);

        return ResponseEntity.ok(serverResponse);
    }


    @Override
    public ResponseEntity<List<Competence>> findAllCompetence(Integer id) {
        return ResponseEntity.ok(
                this.competenceRepository.findAllByOffre(
                        this.offreRepository.findById(id).orElse(null)
                )
        );
    }

    @Override
    public ResponseEntity<ServerResponse> createCompetence(String competence) throws JsonProcessingException {
        ServerResponse serverResponse = new ServerResponse();

        CompetenceDTO competenceDTO = new ObjectMapper().readValue(competence, CompetenceDTO.class);

        Competence competenceDB = new Competence();

        competenceDB.setOffre(
                this.offreRepository.findById(competenceDTO.getOffre()).orElse(null)
        );

        competenceDB.setIntitule(competenceDTO.getIntitule());

        this.competenceRepository.save(competenceDB);

        serverResponse.setStatus(true);

        return ResponseEntity.ok(serverResponse);
    }

    @Override
    public ResponseEntity<ServerResponse> deteleCompetence(Integer id) {
        ServerResponse serverResponse = new ServerResponse();
        this.competenceRepository.deleteById(id);
        serverResponse.setStatus(true);
        return ResponseEntity.ok(serverResponse);
    }

    @Override
    public ResponseEntity<List<CompetenceGeneral>> findAllCompetenceGeneral() {
        return ResponseEntity.ok(this.competenceGeneralRepository.findAll());
    }

    @Override
    public ResponseEntity<List<CompetenceGeneral>> findAllCompetenceGeneralBySecteur(Integer id) {
        return ResponseEntity.ok(
                this.competenceGeneralRepository.findBySecteur(
                        this.secteurRepository.findById(id).orElse(null)
                )
        );
    }

    @Override
    public ResponseEntity<ServerResponse> createCompetenceGeneral(String competenceGeneral) throws JsonProcessingException {

        ServerResponse serverResponse = new ServerResponse();

        CompetenceGeneralDTo competenceGeneralDTo = new ObjectMapper().readValue(competenceGeneral,CompetenceGeneralDTo.class);

        CompetenceGeneral competenceGeneralDB = new CompetenceGeneral();

        competenceGeneralDB.setIntitule(competenceGeneralDTo.getIntitule());
        competenceGeneralDB.setSecteur(
                this.secteurRepository.findById(competenceGeneralDTo.getSecteur()).orElse(null)
        );

        this.competenceGeneralRepository.save(competenceGeneralDB);

        serverResponse.setStatus(true);

        return new ResponseEntity<>(serverResponse,HttpStatus.CREATED);
    }

    @Override
    public ResponseEntity<List<CompetenceCandidat>> findAllCompetenceCandidatById(Integer id) {
        return ResponseEntity.ok(
                this.competenceCandidatRepository.findByCandidat(
                        this.candidatRepository.findById(id).orElse(null)
                )
        );
    }

    @Override
    public ResponseEntity<ServerResponse> createCompetenceCandidat(String competenceCandidat) throws JsonProcessingException {
        ServerResponse serverResponse = new ServerResponse() ;

        CompetenceCandidatDTO competenceCandidatDTO = new ObjectMapper().readValue(competenceCandidat,CompetenceCandidatDTO.class);

        CompetenceCandidat competenceCandidatDB = new CompetenceCandidat();

        competenceCandidatDB.setCompetenceGeneral(
                this.competenceGeneralRepository.findById(competenceCandidatDTO.getCompetenceGeneral()).orElse(null)
        );

        competenceCandidatDB.setCandidat(
                this.candidatRepository.findById(competenceCandidatDTO.getCandidat()).orElse(null)
        );

        this.competenceCandidatRepository.save(competenceCandidatDB);

        serverResponse.setStatus(true);

        return ResponseEntity.ok(serverResponse);
    }

    @Override
    public ResponseEntity<ServerResponse> deleteCompetenceCandidat(Integer id) {
        ServerResponse serverResponse = new ServerResponse();
        this.competenceCandidatRepository.deleteById(id);
        serverResponse.setMessage("Competence candidat supprime ");
        serverResponse.setStatus(true);
        return ResponseEntity.ok(serverResponse);
    }

    @Override
    public ResponseEntity<List<Avantage>> findAllAvantage(Integer id) {
        return ResponseEntity.ok(
            this.avantageRepository.findAllByOffre(
                    this.offreRepository.findById(id).orElse(null)
            )
        );
    }

    @Override
    public ResponseEntity<ServerResponse> createAvantage(String avantage) throws JsonProcessingException {
        ServerResponse serverResponse = new ServerResponse();
        AvantageDTO avantageDTO = new ObjectMapper().readValue(avantage, AvantageDTO.class);

        Avantage avantageDB = new Avantage();

        avantageDB.setIntitule(avantageDTO.getIntitule());

        avantageDB.setOffre(
                this.offreRepository.findById(avantageDTO.getOffre()).orElse(null)
        );

        this.avantageRepository.save(avantageDB);

        serverResponse.setStatus(true);

        return ResponseEntity.ok(
                serverResponse
        );
    }

    @Override
    public ResponseEntity<ServerResponse> deteleAvantage(Integer id) {
        ServerResponse serverResponse = new ServerResponse();
        this.avantageRepository.deleteById(id);
        serverResponse.setStatus(true);
        return ResponseEntity.ok(serverResponse);
    }

    @Override
    public ResponseEntity<List<Technologie>> findAllTechnologie(Integer id) {
        return ResponseEntity.ok(
                this.technologieRepository.findAllByOffre(
                        this.offreRepository.findById(id).orElse(null)
                )
        );
    }

    @Override
    public ResponseEntity<ServerResponse> createTechnologie(String technologie) throws JsonProcessingException {
        ServerResponse serverResponse = new ServerResponse();
        TechnologieDTO technologieDTO = new ObjectMapper().readValue(technologie , TechnologieDTO.class);

        Technologie technologieDB = new Technologie();

        technologieDB.setIntitule(technologieDTO.getIntitule());
        technologieDB.setOffre(
                this.offreRepository.findById(technologieDTO.getOffre()).orElse(null)
        );

        technologieRepository.save(technologieDB);
        serverResponse.setStatus(true);
        return ResponseEntity.ok(serverResponse);
    }

    @Override
    public ResponseEntity<ServerResponse> deteleTechnologie(Integer id) {
        ServerResponse serverResponse = new ServerResponse();
        this.technologieRepository.deleteById(id);
        serverResponse.setStatus(true);
        return ResponseEntity.ok(serverResponse);
    }

    @Override
    public ResponseEntity<List<Integer>> allNumberOfOffreBySecteur() {
        return  ResponseEntity.ok(
                this.offreRepository.listNumberOffreCroupSecteur()
        );
    }

    @Override
    public ResponseEntity<List<Integer>> allNumberOfPotentielCandidatForAllOffre() {
        List<Offre> offreList = this.offreRepository.findAll( Sort.by(Sort.Direction.DESC , "id"));

        System.out.println("Liste des offres ");

        System.out.println(offreList);
        List<Integer> listnumberofCandidat = new ArrayList<>();

        for (int i = 0; i < offreList.size(); i++) {
            //List<Candidat> candidats = this.offreRepository.listPotentielCandidatForOffre(offreList.get(i).getId());

            List<Candidat> candidats = this.candidatRepository.findBySecteur(offreList.get(i).getSecteur());

            System.out.println("Liste des candidats d'un secteur  "+ i);
            System.out.println(candidats);
            int number = candidats.size();

            System.out.println(number);

            listnumberofCandidat.add(number);
        }

        System.out.println(listnumberofCandidat);
        return ResponseEntity.ok(listnumberofCandidat);
    }
}
