package com.example.jobbridge.Dto;

import com.example.jobbridge.Entity.Offre.CompetenceGeneral;
import com.example.jobbridge.Entity.User.Candidat;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.FetchType;
import jakarta.persistence.ManyToOne;
import lombok.Data;

@Data
public class CompetenceCandidatDTO {
    private Integer id;
    private Integer competenceGeneral ;
    private Integer candidat ;
}
