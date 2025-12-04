package com.architecture.coursservice.repositories;

import com.architecture.coursservice.entities.Cours;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface CoursRepository extends JpaRepository<Cours, Long> {
    List<Cours> findByProfesseurId(Long professeurId);
    List<Cours> findByActif(Boolean actif);
    List<Cours> findByNiveau(String niveau);
}