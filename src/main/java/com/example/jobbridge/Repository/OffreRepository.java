package com.example.jobbridge.Repository;


import com.example.jobbridge.Entity.Macthing.MatchingArchive;
import com.example.jobbridge.Entity.Offre.Offre;
import com.example.jobbridge.Entity.Offre.Secteur;
import com.example.jobbridge.Entity.User.Candidat;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface OffreRepository extends JpaRepository<Offre,Integer> {
    List<Offre> findBySecteur(Secteur secteur);
    List<Offre> findAllByIsActiveIsTrue();
    @Query(value = "SELECT COUNT(o) FROM Offre o JOIN o.secteur s GROUP BY s ORDER BY s.id DESC")
    List<Integer> listNumberOffreCroupSecteur();

    @Query(value = "SELECT cs FROM Offre o JOIN o.secteur s JOIN s.candidats cs WHERE o.id=:id")
    List<Candidat> listPotentielCandidatForOffre(@Param("id") Integer id);

    @Query(value = "SELECT COUNT(*) FROM Offre o")
    Integer countOffre();


    Offre findTopByOrderByIdDesc();



}
