package com.example.jobbridge.Entity.User;

import com.example.jobbridge.Entity.Offre.CompetenceGeneral;
import com.example.jobbridge.Entity.Offre.Offre;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class CompetenceCandidat {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnoreProperties({"hibernateLazyInitializer","handler"})
    private CompetenceGeneral competenceGeneral ;

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnoreProperties({"hibernateLazyInitializer","handler"})
    private Candidat candidat ;
}
