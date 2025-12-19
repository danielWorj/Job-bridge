package com.example.jobbridge.Controller.Matching;


import com.example.jobbridge.Dto.MacthingDTO;
import com.example.jobbridge.Dto.MatchingArchiveDto;
import com.example.jobbridge.Dto.MatchingModelDTO;
import com.example.jobbridge.Dto.ScoreID;
import com.example.jobbridge.Entity.Candidature.Candidature;
import com.example.jobbridge.Entity.Macthing.MatchingArchive;
import com.example.jobbridge.Entity.Macthing.MatchingModel;
import com.example.jobbridge.Entity.Offre.Offre;
import com.example.jobbridge.Entity.Response.ServerResponse;
import com.example.jobbridge.Entity.Rh.Matching;
import com.example.jobbridge.Repository.*;
import com.example.jobbridge.Service.EmailService;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;

import java.time.LocalDate;
import java.util.List;
import java.util.Objects;

@Controller
public class MatchingControllerImpl implements MatchingControllerInt{

    @Autowired
    private MatchingRepository matchingRepository;
    @Autowired
    private CandidatRepository candidatRepository;
    @Autowired
    private CandidatureRepository candidatureRepository;
    @Autowired
    private StatusCandidatureRepository statusCandidatureRepository;
    @Autowired
    private OffreRepository offreRepository;
    @Autowired
    private MatchingArchiveRepository matchingArchiveRepository;
    @Autowired
    private MatchingModelRepository matchingModelRepository;
    @Autowired
    private EmailService emailService;


    @Override
    public ResponseEntity<ServerResponse> saveMatching(String matching) throws JsonProcessingException {
        ServerResponse serverResponse = new ServerResponse();

        MacthingDTO macthingDTO = new ObjectMapper().readValue(matching, MacthingDTO.class);
        Matching matchingDB = new Matching();
        matchingDB.setCandidat(
                this.candidatRepository.findById(macthingDTO.getCandidat()).orElse(null)
        );

        matchingDB.setOffre(
                this.offreRepository.findById(macthingDTO.getOffre()).orElse(null)
        );

        matchingDB.setScore(matchingDB.getScore());

        this.matchingRepository.save(matchingDB);

        serverResponse.setStatus(true);
        serverResponse.setMessage("Le matching a bien ete sauvegarde");

        return ResponseEntity.ok(serverResponse);
    }

    @Override
    public ResponseEntity<ServerResponse> deleteMatching(Integer id) {
        return null;
    }

    @Override
    public ResponseEntity<Integer> archiveMatchingGlobal(String matching) throws JsonProcessingException {
        //ServerResponse serverResponse = new ServerResponse();
        MatchingArchiveDto matchingArchiveDto = new  ObjectMapper().readValue(matching, MatchingArchiveDto.class);

        MatchingArchive matchingArchive = new MatchingArchive();

        matchingArchive.setOffre(
                this.offreRepository.findById(matchingArchiveDto.getOffre()).orElse(null)
        );

        matchingArchive.setNumberOfcandidat(matchingArchiveDto.getNumberOfcandidat());
        matchingArchive.setScoreMoyen(matchingArchiveDto.getScoreMoyen());
        matchingArchive.setLocalDate(LocalDate.now());

        this.matchingArchiveRepository.save(matchingArchive);
        MatchingArchive dernierMacthing = this.matchingArchiveRepository.findTopByOrderByIdDesc();
        //serverResponse.setStatus(true);
        Integer id = 0;
        if (Objects.isNull(dernierMacthing)){
            System.out.println("Le dernier id est null");
        }else{
            id = dernierMacthing.getId();
        }
            return  ResponseEntity.ok(id);
    }

    @Override
    public ResponseEntity<ServerResponse> validationdeCandidature(List<ScoreID> scoreIDS) {


        ServerResponse serverResponse = new ServerResponse();


        for (int j = 0; j < scoreIDS.size(); j++) {
            if (scoreIDS.get(j).getScore() > 75){

                Candidature candidature = this.candidatureRepository.findByCandidatAndOffre(
                        this.candidatRepository.findById(scoreIDS.get(j).getId()).orElse(null),
                        this.offreRepository.findById(scoreIDS.get(j).getOffre()).orElse(null)
                );

                //Si la candidature existe , on envoie le message d'acceptation et on change le statut , sinon on envoie le message d'acceptation

                if (Objects.nonNull(candidature)){
                    //Si le candidat a une candidature pour ce poste
                    System.out.println("=================================");
                    System.out.println("NE PAS OUBLIER LE MAIL D'ACCEPTATION DE CANDIDATURE ET PREPARATION DE RENDEZ VOUS   :");
                    System.out.println("=================================");
                    //Envoie du message

                    String messageAcceptationCandidature = "";

                    emailService.SendMessage(messageAcceptationCandidature);

                    System.out.println("Message de candidature envoye");
                    //Acceptation de candidature et changement de statut
                    changeStateCandidature(candidature , 3); // id = 3 Entretien #
                    //
                }else {
                    //Si le candidat n'a pas de candidature pour ce poste
                    System.out.println("=================================");
                    System.out.println("NE PAS OUBLIER LE MAIL DU MATCHING QUI INCITE A CANDIDATER  :");
                    System.out.println("=================================");
                    //Envoie message
                    String messageMatching = "";

                    this.emailService.SendMessage(messageMatching);

                    System.out.println("Message de matching envoye");
                    //Acceptation de candidature
                    changeStateCandidature(candidature , 3); // id = 3 Entretien #
                }


            }else{
                System.out.println("=================================");
                System.out.println("NE PAS OUBLIER LE MAIL DE REFUS :");
                System.out.println("=================================");
                //Refus de candidature
                
                String messageRefus = "";

                this.emailService.SendMessage(messageRefus);


            }
        }

        serverResponse.setStatus(true);
        serverResponse.setMessage("La validation est termine !!!");
        return ResponseEntity.ok(serverResponse);
    }

    @Override
    public ResponseEntity<List<MatchingArchive>> getAllMatchingArchive() {
        return ResponseEntity.ok(
                this.matchingArchiveRepository.findAll()
        );
    }

    @Override
    public ResponseEntity<MatchingArchive> getAllMatchingArchive(Integer id) {
        return ResponseEntity.ok(
                this.matchingArchiveRepository.findByOffre(
                        this.offreRepository.findById(id).orElse(null)
                )
        );
    }

    @Override
    public ResponseEntity<MatchingArchive> getMatchingArchiveById(Integer id) {
        return ResponseEntity.ok(
                this.matchingArchiveRepository.findById(id).orElse(null)
        );
    }

    @Override
    public ResponseEntity<List<MatchingModel>> findAllMacthingModelByMatchingArchive(Integer id) {
        return ResponseEntity.ok(
                this.matchingModelRepository.findByMatchingArchive(
                        this.matchingArchiveRepository.findById(id).orElse(null)
                )
        );
    }

    @Override
    public ResponseEntity<ServerResponse> createMatchingModel(String matchingModel) throws JsonProcessingException {
        ServerResponse serverResponse = new ServerResponse();

        MatchingModelDTO matchingModelDTO = new ObjectMapper().readValue(matchingModel,MatchingModelDTO.class);

        System.out.println(matchingModelDTO);

        MatchingModel matchingModelDB = new MatchingModel();

        matchingModelDB.setCandidat(
                this.candidatRepository.findById(matchingModelDTO.getCandidat()).orElse(null)
        );

        matchingModelDB.setScore(matchingModelDTO.getScore());

        matchingModelDB.setMatchingArchive(
                this.matchingArchiveRepository.findById(matchingModelDTO.getMatchingArchive()).orElse(null)
        );

        this.matchingModelRepository.save(matchingModelDB);

        serverResponse.setStatus(true);

        return ResponseEntity.ok(serverResponse);
    }

    @Override
    public ResponseEntity<MatchingModel> findMatchingModelById(Integer id) {
        return ResponseEntity.ok(
                this.matchingModelRepository.findById(id).orElse(null)
        );
    }

    @Override
    public ResponseEntity<MatchingModel> findMatchingModelByCandidat(Integer id) {
        return ResponseEntity.ok(
                this.matchingModelRepository.findByCandidat(
                        this.candidatRepository.findById(id).orElse(null)
                ).orElse(null)
        );
    }

    public void changeStateCandidature(Candidature candidature, Integer idStatus){


        System.out.println(candidature.toString());
        candidature.setStatus(
                this.statusCandidatureRepository.findById(idStatus).orElse(null)
        );

        this.candidatureRepository.save(candidature);

    }
}
