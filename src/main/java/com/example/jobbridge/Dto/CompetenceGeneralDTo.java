package com.example.jobbridge.Dto;

import com.example.jobbridge.Entity.Offre.Secteur;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.FetchType;
import jakarta.persistence.ManyToOne;
import lombok.Data;

@Data
public class CompetenceGeneralDTo {
    private Integer id ;
    private String intitule ;
    private Integer secteur ;
}
