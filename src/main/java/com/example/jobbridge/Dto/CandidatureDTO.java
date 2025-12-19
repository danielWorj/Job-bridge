package com.example.jobbridge.Dto;

import lombok.Data;

import java.time.LocalDate;

@Data
public class CandidatureDTO {
    private Integer id ;
    private LocalDate localDate;

    private Integer status;
    private Integer candidat;
    private Integer offre;
    private String lettreMotivation ;

}
