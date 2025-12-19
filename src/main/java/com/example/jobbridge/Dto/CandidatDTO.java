package com.example.jobbridge.Dto;

import lombok.Data;

@Data
public class CandidatDTO extends UserDTO {
    private Integer anneeexperience ;
    private String localisation ;
    private String poste ;

    private String cv ;
    private Integer secteur;
}
