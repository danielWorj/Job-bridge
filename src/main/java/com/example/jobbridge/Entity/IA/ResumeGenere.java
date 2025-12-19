package com.example.jobbridge.Entity.IA;

import com.example.jobbridge.Entity.Offre.Offre;
import jakarta.persistence.Column;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import lombok.Data;

import java.time.LocalDate;

@Data
public class ResumeGenere {
    @Id
    private Long id;

    @ManyToOne
    private Offre offreEmploi;

    @Column(columnDefinition = "TEXT")
    private String contenu;

    private LocalDate dateGeneration;

    private String version;
}
