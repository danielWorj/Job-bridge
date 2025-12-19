package com.example.jobbridge.Entity.User;

import com.example.jobbridge.Entity.Offre.Secteur;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table
@Data
@DiscriminatorValue(value = "candidat")
public class Candidat extends User{
    private Integer anneeexperience ;
    private String cv ; //Url du cv
    private String poste ;
    private String localisation ;
    //Un candidat appartient a un secteur
    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnoreProperties({"hibernateLazyInitializer","handler"})
    private Secteur secteur;

}
