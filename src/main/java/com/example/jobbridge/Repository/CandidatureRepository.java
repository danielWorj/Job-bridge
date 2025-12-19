package com.example.jobbridge.Repository;


import com.example.jobbridge.Entity.Candidature.Candidature;
import com.example.jobbridge.Entity.Offre.Offre;
import com.example.jobbridge.Entity.User.Candidat;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface CandidatureRepository extends JpaRepository<Candidature,Integer> {
    List<Candidature> findByCandidat(Candidat candidat);
    List<Candidature> findByOffre(Offre offre);

    Candidature findByCandidatAndOffre(Candidat candidat , Offre offre);

    @Query(value = "SELECT COUNT(*) FROM Candidature c")
    Integer countCandidature();

    @Query(value = "SELECT COUNT(ca) FROM Candidature c JOIN c.candidat ca WHERE ca=:ca")
    Integer countCandidatureByCandidat(@Param("ca") Candidat candidat);

    @Query(value = "SELECT COUNT(o) FROM Candidature c JOIN c.offre o WHERE o=:o")
    Integer countCandidatureByOffre(@Param("o") Offre offre);


}
