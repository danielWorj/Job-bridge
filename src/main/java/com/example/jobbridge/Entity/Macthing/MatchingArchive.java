package com.example.jobbridge.Entity.Macthing;

import com.example.jobbridge.Entity.Offre.Offre;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;

@Entity
@Data

public class MatchingArchive {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id ;
    private Integer numberOfcandidat ;
    private Float scoreMoyen ;
    private LocalDate localDate ;

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnoreProperties({"hibernateLazyInitializer","handler"})
    private Offre offre;

}
