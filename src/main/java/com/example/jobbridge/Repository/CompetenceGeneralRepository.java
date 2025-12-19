package com.example.jobbridge.Repository;

import com.example.jobbridge.Entity.Offre.CompetenceGeneral;
import com.example.jobbridge.Entity.Offre.Secteur;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CompetenceGeneralRepository extends JpaRepository<CompetenceGeneral,Integer> {
    List<CompetenceGeneral> findBySecteur(Secteur secteur);
}
