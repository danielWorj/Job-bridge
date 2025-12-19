package com.example.jobbridge.Repository;

import com.example.jobbridge.Entity.Candidature.StatusCandidature;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StatusCandidatureRepository extends JpaRepository<StatusCandidature,Integer> {
}
