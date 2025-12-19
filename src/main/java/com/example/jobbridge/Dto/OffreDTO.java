package com.example.jobbridge.Dto;

import lombok.Data;

@Data
public class OffreDTO {
    private Integer id;
    private String intitule ;
    private String localisation ;
    private String entreprise ;
    private String description ;
    private Integer salaireMin ;
    private Integer salaireMax ;

    private String date;
    private Boolean isActive ;

    private Integer secteur;
    private Integer typeContrat;
}
