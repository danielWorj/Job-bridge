package com.example.jobbridge.Entity.Offre;

import com.example.jobbridge.Entity.User.Candidat;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Entity
@Data
public class Secteur {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id ;
    private String intitule ;

    @Lob
    private String desription ;

    @OneToMany
    @JsonIgnore
    private List<Candidat> candidats;

    @OneToMany
    @JsonIgnore
    private List<Offre> offres;


}
