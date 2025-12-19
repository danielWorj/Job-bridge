package com.example.jobbridge.Service;


import com.example.jobbridge.Entity.Offre.Avantage;
import com.example.jobbridge.Entity.Offre.Competence;
import com.example.jobbridge.Entity.Offre.Offre;
import com.example.jobbridge.Entity.Offre.Technologie;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.Objects;

@Service
public class JobService {
    public final ChatClient chatClient;

    public JobService(ChatClient.Builder chatClientBuilder) {
        this.chatClient = chatClientBuilder.build();
    }

    public String generateResumeForJob(Offre job, List<Competence> competences, List<Technologie> technologies , List<Avantage> avantages) {

        String synthesizedData = synthesizeOffreForPrompt(job,competences,technologies, avantages);

        String fullPrompt = synthesizedData +
                "\n\nPeux-tu me faire un résumé concis et attractif de cette offre d'emploi " +
                "en mettant en avant les points clés qui intéresseraient un candidat ? " +
                "Le résumé doit faire environ 5-6 phrases.";

        var completion = Map.of("completion", Objects.requireNonNull(chatClient.prompt().user(fullPrompt).call().content()));

        return completion.get("completion");


    }

    public String pointsAmeliorationCvAndOffre(Offre job, List<Competence> competences, List<Technologie> technologies , List<Avantage> avantages,  String cvText){
        String synthesizedData = synthesizeOffreForPrompt(job,competences,technologies, avantages);

        String fullPrompt =  synthesizedData.toString()+
                "\n\n Donne moi une liste de 05 points a ameliorer sur le cv suivant : + " + cvText +
                " Pour que ce cv soit un bon cv pour cet offre d'emploi. Tu me renvoi un Json de la liste de ces points    " +
                "L'objet pointAmelioration a un seul attribut intitule. Il n'y a pas de texte avant ou apres le json de la reponse. Mets juste le contenu du json. ";

        var completion = Map.of("completion", Objects.requireNonNull(chatClient.prompt().user(fullPrompt).call().content()));

        return completion.get("completion");
    }

    public String preparationEntretienOffreAndCv(Offre job, List<Competence> competences, List<Technologie> technologies , List<Avantage> avantages,  String cvText){
        String synthesizedData = synthesizeOffreForPrompt(job,competences,technologies, avantages);

        String fullPrompt =  synthesizedData.toString()+
                "\n\n En integrant les informations du cv ci apres , : + " + cvText +
                "Donne moi une liste de 15 questions d'entretien probables pour ce poste. " +
                " Tu me renvoi un Json de la liste de ces questions,     " +
                "L'objet question a un seul attribut intitule. Il n'y a pas de texte avant ou apres le json de la reponse. Mets juste le contenu du json. ";

        var completion = Map.of("completion", Objects.requireNonNull(chatClient.prompt().user(fullPrompt).call().content()));

        return completion.get("completion");
    }

    public String lettreMotivationCvAndOffre(Offre job, List<Competence> competences, List<Technologie> technologies ,List<Avantage> avantages,  String cvText ){

        String synthesizedData = synthesizeOffreForPrompt(job,competences,technologies, avantages);

        String fullPrompt =  synthesizedData.toString()+
                "\n\n Fais noi une lettre de motivation pour ce poste en t'inspirant du cv ci apres  " + cvText +
                " Tu me renvoies un texte sans decoration.    " ;

        var completion = Map.of("completion", Objects.requireNonNull(chatClient.prompt().user(fullPrompt).call().content()));

        return completion.get("completion");
    }

    public String pointsAmeliorationCv(String cvText){

        System.out.println(cvText);
        String fullPrompt =
                "\n\n Donne moi une liste de 05 points a ameliorer sur le cv dont le texte suit : + " + cvText +
                "Tu me renvoi un Json de la liste de ces points. Sous forme d'objet de la classe PointAmelioration(intitule)   " +
                "L'objet pointAmelioration a un seul attribut intitule. Il n'y a pas de texte avant ou apres le json de la reponse. "
                        + "Mets juste le contenu du json,  devant chaque point d'amelioration ,  l'attribut intitule suivi de deux points et de la description du point. ";

        var completion = Map.of("completion", Objects.requireNonNull(chatClient.prompt().user(fullPrompt).call().content()));

        return completion.get("completion");
    }


    public String synthesizeOffreForPrompt(Offre job, List<Competence> competences, List<Technologie> technologies , List<Avantage> avantages) {

        StringBuilder prompt = new StringBuilder();

        // 1. Informations principales
        prompt.append("Voici une offre d'emploi à analyser :\n\n");
        prompt.append("**Titre du poste :** ").append(job.getIntitule()).append("\n");

        // 2. Description
        prompt.append("**Description du poste :**\n");
        prompt.append(job.getDescription()).append("\n\n");

        // 3. Competences requises
        for ( Competence c : competences) {
            prompt.append("**Compétences requises :**\n");
            prompt.append("- ").append(c).append("\n");
            prompt.append("\n");

        }
        prompt.append("\n");

        // 4. Technologie
        for (Technologie t : technologies){
            prompt.append("**Technologies utilisées  :**\n");
            prompt.append("- ").append(t).append("\n");
            prompt.append("\n");
        }
        prompt.append("\n");

        //5. Avantage
        for (Avantage a : avantages){
            prompt.append("**Avantage utilisées  :**\n");
            prompt.append("- ").append(a).append("\n");
            prompt.append("\n");
        }
        prompt.append("\n");


        return prompt.toString();
    }

    public String getCompetenceForJob(Offre job){

        StringBuilder prompt = new StringBuilder();

        // 1. Informations principales
        prompt.append("Voici une offre d'emploi à analyser :\n\n");
        prompt.append("**Titre du poste :** ").append(job.getIntitule()).append("\n");


        String fullPrompt =  prompt.toString()+
                "\n\n Donne moi une liste de 05 competences pour ce poste , Tu me renvoi un Json de la liste de ces competences    " +
                "L'objet competence un seul attribut intitule. Il n'y a pas de texte avant ou apres le json de la reponse. Mets juste le contenu du json. ";

        var completion = Map.of("completion", Objects.requireNonNull(chatClient.prompt().user(fullPrompt).call().content()));

        return completion.get("completion");
    }
}
