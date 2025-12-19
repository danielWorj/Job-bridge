package com.example.jobbridge.Repository;


import com.example.jobbridge.Entity.Offre.Competence;
import com.example.jobbridge.Entity.Offre.Offre;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CompetenceRepository extends JpaRepository<Competence,Integer> {
    List<Competence> findAllByOffre(Offre offre);
}
