package com.example.jobbridge.Repository;

import com.example.jobbridge.Entity.Macthing.MatchingArchive;
import com.example.jobbridge.Entity.Offre.Offre;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MatchingArchiveRepository extends JpaRepository<MatchingArchive,Integer> {
    MatchingArchive findByOffre(Offre offre);

    MatchingArchive findTopByOrderByIdDesc();
}
