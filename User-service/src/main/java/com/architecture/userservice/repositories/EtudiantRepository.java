package com.architecture.userservice.repositories;

import com.architecture.userservice.entities.Etudiant;
import com.architecture.userservice.entities.EtudiantStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface EtudiantRepository extends JpaRepository<Etudiant, Long> {
    Optional<Etudiant> findByEmail(String email);
    List<Etudiant> findByStatus(EtudiantStatus status);
    List<Etudiant> findByFirstNameContainingOrLastNameContaining(
            String firstName, String lastName
    );
}