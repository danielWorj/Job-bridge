package com.example.jobbridge.Entity.Offre;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;
import java.util.List;

@Entity
@Table
@Data
public class Offre {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String intitule ;
    private String localisation ;
    private String entreprise ;

    private Boolean isActive;

    @Lob
    private String description ;
    private Integer salaireMin ;
    private Integer salaireMax ;

    private LocalDate date;

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnoreProperties({"hibernateLazyInitializer","handler"})
    private TypeContrat typeContrat;

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnoreProperties({"hibernateLazyInitializer","handler"})
    private Secteur secteur;

    @OneToMany(fetch = FetchType.LAZY)
    @JsonIgnore
    private List<Avantage> avantages;

    @OneToMany(fetch = FetchType.LAZY)
    @JsonIgnore
    private List<Competence> competences;

    @OneToMany(fetch = FetchType.LAZY)
    @JsonIgnore
    private List<Technologie> technologies;

}
