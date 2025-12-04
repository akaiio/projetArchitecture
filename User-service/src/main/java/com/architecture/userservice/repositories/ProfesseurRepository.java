package com.architecture.userservice.repositories;

import com.architecture.userservice.entities.Professeur;
import com.architecture.userservice.entities.ProfesseurStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface ProfesseurRepository extends JpaRepository<Professeur, Long> {
    Optional<Professeur> findByEmail(String email);
    List<Professeur> findByStatus(ProfesseurStatus status);
    List<Professeur> findBySpecialization(String specialization);
    List<Professeur> findByFirstNameContainingOrLastNameContaining(
            String firstName, String lastName
    );
}