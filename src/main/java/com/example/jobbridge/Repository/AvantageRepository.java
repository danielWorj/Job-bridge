package com.example.jobbridge.Repository;


import com.example.jobbridge.Entity.Offre.Avantage;
import com.example.jobbridge.Entity.Offre.Offre;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AvantageRepository extends JpaRepository<Avantage,Integer> {
    List<Avantage> findAllByOffre(Offre offre);

}
