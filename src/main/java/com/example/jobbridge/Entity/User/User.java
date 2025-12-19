package com.example.jobbridge.Entity.User;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table
@Inheritance(strategy = InheritanceType.JOINED)
@DiscriminatorColumn(name = "user_quality")
@Data
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String nom;
    private String prenom ;
    private String email ;
    private String password ;


    private String telephone ;
}
