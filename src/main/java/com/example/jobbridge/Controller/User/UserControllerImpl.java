package com.example.jobbridge.Controller.User;

import com.example.jobbridge.Dto.CandidatDTO;
import com.example.jobbridge.Entity.Response.ServerResponse;
import com.example.jobbridge.Entity.User.Candidat;
import com.example.jobbridge.Repository.CandidatRepository;
import com.example.jobbridge.Repository.SecteurRepository;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.Objects;


@Controller
public class UserControllerImpl implements UserControllerInt{

    @Autowired
    private CandidatRepository candidatRepository;
    @Autowired
    private SecteurRepository secteurRepository;

    private static String folderImage = System.getProperty("user.dir")+"/src/main/resources/templates/rhplatform/public/cv"; //chemin a déinir

    @Override
    public ResponseEntity<List<Candidat>> allCandidat() {
        return ResponseEntity.ok(
                this.candidatRepository.findAll(Sort.by(Sort.Direction.DESC , "id"))
        );
    }

    @Override
    public ResponseEntity<Candidat> findCandidatById(Integer id) {
        return ResponseEntity.ok(this.candidatRepository.findById(id).orElse(null));
    }

    @Override
    public ResponseEntity<List<Candidat>> allCandidatBySecteur(Integer id) {
        return ResponseEntity.ok(
                this.candidatRepository.findBySecteur(
                        this.secteurRepository.findById(id).orElse(
                                null
                        )
                )
        );
    }

    @Override
    public ResponseEntity<Integer> createCandidat(String candidat , MultipartFile file) throws IOException {
        CandidatDTO candidatDTO = new ObjectMapper().readValue(candidat, CandidatDTO.class );

        Candidat candidatDB = new Candidat();

        candidatDB.setNom(candidatDTO.getNom());
        candidatDB.setPrenom(candidatDTO.getPrenom());
        candidatDB.setPoste(candidatDTO.getPoste());
        candidatDB.setPassword(candidatDTO.getPassword());
        candidatDB.setEmail(candidatDTO.getEmail());
        candidatDB.setTelephone(candidatDTO.getTelephone());
        candidatDB.setLocalisation(candidatDTO.getLocalisation());
        candidatDB.setAnneeexperience(candidatDTO.getAnneeexperience());
        candidatDB.setSecteur(
                this.secteurRepository.findById(candidatDTO.getSecteur()).orElse(null)
        );
        String nomComplet = candidatDTO.getNom()+" "+candidatDTO.getPrenom();

        candidatDB.setCv(nomComplet+".pdf");

        ServerResponse serverResponse = new ServerResponse();
        this.candidatRepository.save(candidatDB);
        serverResponse.setMessage("Le candidat a ete ajoute");
        serverResponse.setStatus(true);

        String fileName = "UNKNOW IMAGE";

        if (!file.isEmpty()){
            //S'il n'y a pas de fichier
            fileName = nomComplet+".pdf"; // le fichier prend le nom du client

            System.out.println("le nom du fichier "+ fileName);

            Path path = Paths.get(folderImage,fileName);

            file.transferTo(path);

            System.out.println("CV enregistre en base de donne");
        }

        Candidat candidatCreated = this.candidatRepository.findTopByOrderByIdDesc();

        Integer id = candidatCreated.getId();
        return ResponseEntity.ok(id);
    }

    @Override
    public ResponseEntity<ServerResponse> updateCandidat(String candidat) throws JsonProcessingException {
        //
        Candidat candidatFrontEnd = new ObjectMapper().readValue(candidat, Candidat.class );

        Candidat candidatToUpdate = this.candidatRepository.findById(candidatFrontEnd.getId()).orElse(null);

        ServerResponse serverResponse = new ServerResponse();

        if (Objects.nonNull(candidatToUpdate)){

            candidatFrontEnd.setId(candidatToUpdate.getId());
            this.candidatRepository.save(candidatFrontEnd);
            serverResponse.setMessage("Le candidat a ete modifie");
            serverResponse.setStatus(true);

        }else{
            System.out.println("Erreur de mise a jour");
            serverResponse.setMessage("Erreur de mise a jour");
            serverResponse.setStatus(false);
        }

        return ResponseEntity.ok(serverResponse);
    }

    @Override
    public ResponseEntity<ServerResponse> deleteCandidat(Integer id) {
        ServerResponse serverResponse = new ServerResponse();
        this.candidatRepository.deleteById(id);
        serverResponse.setStatus(true);
        serverResponse.setMessage("Suppression effective du candidat");
        return ResponseEntity.ok(serverResponse);
    }

    @Override
    public ResponseEntity<Integer> countCandidat() {
        return ResponseEntity.ok(
                this.candidatRepository.countCandidat()
        );
    }

    @Override
    public ResponseEntity<Candidat> findCandidatByCvName(String cvname) {

        return ResponseEntity.ok(
                this.candidatRepository.findByCv(cvname).orElse(null)
        );
    }

    @Override
    public ResponseEntity<List<Integer>> numberCandidatBySecteur() {
        return ResponseEntity.ok(
                this.candidatRepository.allNumberOfCandidatBySecteur()
        );
    }
}
