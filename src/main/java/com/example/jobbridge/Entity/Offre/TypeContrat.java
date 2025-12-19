package com.example.jobbridge.Entity.Offre;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table
public class TypeContrat {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id ;

    private String intitule;
}
