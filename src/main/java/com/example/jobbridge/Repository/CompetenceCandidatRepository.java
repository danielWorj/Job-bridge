package com.example.jobbridge.Repository;

import com.example.jobbridge.Entity.User.Candidat;
import com.example.jobbridge.Entity.User.CompetenceCandidat;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CompetenceCandidatRepository extends JpaRepository<CompetenceCandidat,Integer> {
    List<CompetenceCandidat> findByCandidat(Candidat candidat);
}
