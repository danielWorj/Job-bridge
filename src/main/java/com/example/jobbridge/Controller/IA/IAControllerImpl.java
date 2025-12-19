package com.example.jobbridge.Controller.IA;

import com.example.jobbridge.Entity.IA.PointAmelioration;
import com.example.jobbridge.Entity.IA.ResumeResponse;
import com.example.jobbridge.Entity.Offre.Avantage;
import com.example.jobbridge.Entity.Offre.Competence;
import com.example.jobbridge.Entity.Offre.Offre;
import com.example.jobbridge.Entity.Offre.Technologie;
import com.example.jobbridge.Repository.AvantageRepository;
import com.example.jobbridge.Repository.CompetenceRepository;
import com.example.jobbridge.Repository.OffreRepository;
import com.example.jobbridge.Repository.TechnologieRepository;
import com.example.jobbridge.Service.JobService;
import com.example.jobbridge.Service.PdfService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.io.Console;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@RestController
public class IAControllerImpl implements IAControllerInt {


    @Autowired
    private JobService synthesisService;
    @Autowired
    private PdfService pdfService ;
    @Autowired
    private OffreRepository offreRepository ;
    @Autowired
    private CompetenceRepository competenceRepository;
    @Autowired
    private AvantageRepository avantageRepository ;
    @Autowired
    private TechnologieRepository technologieRepository ;


    @Override
    public ResponseEntity<ResumeResponse> getResumeOfferById(Integer id) {
        Offre job = this.offreRepository.findById(id).orElse(null);

        List<Competence> competences = this.competenceRepository.findAllByOffre(job);
        List<Avantage> avantages = this.avantageRepository.findAllByOffre(job);
        List<Technologie> technologies = this.technologieRepository.findAllByOffre(job);


        //String resume = synthesisService.generateResumeForJob(job, competences, technologies , avantages);
        String fauxResume = "Ceci est un résumé fictif de l'offre d'emploi.";
        return ResponseEntity.ok(new ResumeResponse(fauxResume));

    }

    @Override
    public ResponseEntity<?> getCompetenceForOffre(Integer id) {
        Offre job = this.offreRepository.findById(id).orElse(null);
        String resume = synthesisService.getCompetenceForJob(job);

        return ResponseEntity.ok( cleanJsonResponse(resume));
    }

    @Override
    public ResponseEntity<?> getScoreCvAndOffre(Integer id, String cvName) throws IOException {
        Integer scoreFicif= 78 ; // A corriger
        return ResponseEntity.ok(scoreFicif);
    }

    @Override
    public ResponseEntity<?> getPointAmeliorationCvAndOffre(Integer id, String cvName) throws IOException {
//        Offre job = this.offreRepository.findById(id).orElse(null);
//        List<Competence> competences = this.competenceRepository.findAllByOffre(job);
//        List<Technologie> technologies = this.technologieRepository.findAllByOffre(job);
//        List<Avantage> avantages = this.avantageRepository.findAllByOffre(job);
//
//        String cvText = pdfService.extractTextFromLocalFile(cvName);
//
//        String points = synthesisService.pointsAmeliorationCvAndOffre(job , competences , technologies , avantages ,  cvText);
//
//        return  ResponseEntity.ok(cleanJsonResponse(points));
        PointAmelioration pointAmelioration1 = new PointAmelioration("Point 1");
        PointAmelioration pointAmelioration2 = new PointAmelioration("Point 2");
        PointAmelioration pointAmelioration3 = new PointAmelioration("Point 3");
        PointAmelioration pointAmelioration4 = new PointAmelioration("Point 4");
        PointAmelioration pointAmelioration5 = new PointAmelioration("Point 5");

        List<PointAmelioration> pointAmeliorations = new ArrayList<>();

        pointAmeliorations.add(pointAmelioration1);
        pointAmeliorations.add(pointAmelioration2);
        pointAmeliorations.add(pointAmelioration3);
        pointAmeliorations.add(pointAmelioration4);
        pointAmeliorations.add(pointAmelioration5);

        return ResponseEntity.ok(pointAmeliorations);

    }

    @GetMapping("/pointamelioration/cv")
    public ResponseEntity<?> getPointAmeliorationCv(String cvName) throws IOException {

        //Ce composant permet de creer des faux point en attente des points de l'ia
        PointAmelioration pointAmelioration1 = new PointAmelioration("Point 1");
        PointAmelioration pointAmelioration2 = new PointAmelioration("Point 2");
        PointAmelioration pointAmelioration3 = new PointAmelioration("Point 3");
        PointAmelioration pointAmelioration4 = new PointAmelioration("Point 4");
        PointAmelioration pointAmelioration5 = new PointAmelioration("Point 5");

        List<PointAmelioration> pointAmeliorations = new ArrayList<>();

        pointAmeliorations.add(pointAmelioration1);
        pointAmeliorations.add(pointAmelioration2);
        pointAmeliorations.add(pointAmelioration3);
        pointAmeliorations.add(pointAmelioration4);
        pointAmeliorations.add(pointAmelioration5);

        //Ce code commente doit etre reactive pour une eventuelle demonstration de l'application
        //String cvText = pdfService.extractTextFromLocalFile(cvName);

        //String points = synthesisService.pointsAmeliorationCv( cvText);

        //return  ResponseEntity.ok(cleanJsonResponse(points));
        return ResponseEntity.ok(pointAmeliorations);
    }

    @Override
    public ResponseEntity<?> getLettreMotivationCvAndOffre(Integer id, String cvName) throws IOException {
        Offre job = this.offreRepository.findById(id).orElse(null);
        List<Competence> competences = this.competenceRepository.findAllByOffre(job);
        List<Technologie> technologies = this.technologieRepository.findAllByOffre(job);
        List<Avantage> avantages = this.avantageRepository.findAllByOffre(job);
        //Ce code commente doit etre reactive quand on veut utiliser l'ia
//        String cvText = pdfService.extractTextFromLocalFile(cvName);
//
//        String points = synthesisService.lettreMotivationCvAndOffre(job , competences , technologies , avantages ,  cvText);

        //return  ResponseEntity.ok(cleanJsonResponse(points));

        String fausseLettreMotivation = "Je suis très intéressé par le poste proposé et je pense que mes compétences correspondent parfaitement aux exigences de l'offre. J'ai une solide expérience dans le domaine et je suis convaincu que je pourrais apporter une valeur ajoutée à votre équipe. Je suis motivé, dynamique et prêt à relever de nouveaux défis. Je serais ravi de pouvoir discuter plus en détail de ma candidature lors d'un entretien. Merci pour votre considération.";
        System.out.println(fausseLettreMotivation);
        return  ResponseEntity.ok(fausseLettreMotivation);
    }

    @Override
    public ResponseEntity<?> getFichePrepartionForOffre(Integer idOffre ,  String cvName) throws IOException {
        Offre job = this.offreRepository.findById(idOffre).orElse(null);

        List<Competence> competences = this.competenceRepository.findAllByOffre(job);
        List<Avantage> avantages = this.avantageRepository.findAllByOffre(job);
        List<Technologie> technologies = this.technologieRepository.findAllByOffre(job);

        String cvText = pdfService.extractTextFromLocalFile(cvName);

        String points = synthesisService.preparationEntretienOffreAndCv(job , competences , technologies , avantages ,  cvText);

        return  ResponseEntity.ok(cleanJsonResponse(points));

    }

    private static String cleanJsonResponse(String jsonResponse) {
        if (jsonResponse == null) return "{}";

        // Enlever les balises markdown ```json et ```
        String cleaned = jsonResponse.replaceAll("```json\\s*", "")
                .replaceAll("```\\s*", "")
                .trim();

        // Extraire le JSON s'il y a du texte avant/après
        int startIndex = cleaned.indexOf("[");
        int endIndex = cleaned.lastIndexOf("]");

        if (startIndex != -1 && endIndex != -1 && endIndex > startIndex) {
            cleaned = cleaned.substring(startIndex, endIndex + 1);
        }

        return cleaned;
    }


}
