package com.example.jobbridge.Repository;


import com.example.jobbridge.Entity.Offre.Offre;
import com.example.jobbridge.Entity.Offre.Secteur;
import com.example.jobbridge.Entity.User.Candidat;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface CandidatRepository extends JpaRepository<Candidat,Integer> {

    Optional<Candidat> findByCv(String cv);
    List<Candidat> findBySecteur(Secteur secteur);
    @Query(value = "SELECT COUNT(c) FROM Candidat c JOIN c.secteur s GROUP BY s ORDER BY s.id DESC")
    List<Integer> allNumberOfCandidatBySecteur();

//    @Query(value = "SELECT (os) FROM Candidat c JOIN c.secteur s JOIN s.offres os WHERE o.id=:id")
//    List<Offre> listPotentielOffreForCandidat(@Param("id") Integer id);

    @Query(value = "SELECT COUNT(*) FROM Candidat c")
    Integer countCandidat();


    Candidat findTopByOrderByIdDesc();




}
