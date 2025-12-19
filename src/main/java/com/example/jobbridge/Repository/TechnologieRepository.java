package com.example.jobbridge.Repository;


import com.example.jobbridge.Entity.Offre.Offre;
import com.example.jobbridge.Entity.Offre.Technologie;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TechnologieRepository extends JpaRepository<Technologie,Integer> {
    List<Technologie> findAllByOffre(Offre offre);
}
