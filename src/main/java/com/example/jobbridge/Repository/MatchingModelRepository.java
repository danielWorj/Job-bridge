package com.example.jobbridge.Repository;


import com.example.jobbridge.Entity.Macthing.MatchingArchive;
import com.example.jobbridge.Entity.Macthing.MatchingModel;
import com.example.jobbridge.Entity.User.Candidat;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface MatchingModelRepository extends JpaRepository<MatchingModel,Integer> {
    List<MatchingModel> findByMatchingArchive(MatchingArchive matchingArchive);

    Optional<MatchingModel> findByCandidat(Candidat candidat);
}
