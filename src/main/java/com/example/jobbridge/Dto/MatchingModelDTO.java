package com.example.jobbridge.Dto;

import com.example.jobbridge.Entity.Macthing.MatchingArchive;
import com.example.jobbridge.Entity.User.Candidat;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.FetchType;
import jakarta.persistence.ManyToOne;
import lombok.Data;

@Data
public class MatchingModelDTO {
    private Integer id ;
    private Integer matchingArchive;
    private Integer candidat;
    private Integer score ;
}
