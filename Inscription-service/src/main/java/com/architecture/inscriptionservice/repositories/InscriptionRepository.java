package com.architecture.inscriptionservice.repositories;


import com.architecture.inscriptionservice.entities.Inscription;
import com.architecture.inscriptionservice.entities.StatutInscription;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface InscriptionRepository extends JpaRepository<Inscription, Long> {
    List<Inscription> findByEtudiantId(Long etudiantId);
    List<Inscription> findByCoursId(Long coursId);
    Optional<Inscription> findByEtudiantIdAndCoursId(Long etudiantId, Long coursId);
    List<Inscription> findByStatut(StatutInscription statut);
    Long countByCoursId(Long coursId);
}