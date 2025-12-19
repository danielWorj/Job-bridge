package com.example.jobbridge.Entity.Candidature;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Entity
@Data
@Table
public class StatusCandidature {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id ;

    private String intitule ;

    @OneToMany(fetch = FetchType.LAZY)
    @JsonIgnore
    private List<Candidature> candidatureList;

    //1- En attente
    //2- Refuse
    //3- Entretien
}
