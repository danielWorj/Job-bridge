package com.example.jobbridge.Dto;

import lombok.Data;

import java.time.LocalDate;

@Data
public class MatchingArchiveDto {
    private Integer id ;
    private Integer numberOfcandidat ;
    private Float scoreMoyen ;
    private LocalDate CA ;

    private Integer offre;

}
