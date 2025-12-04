package com.architecture.inscriptionservice.services;

import com.architecture.inscriptionservice.DTOs.InscriptionDTO;
import com.architecture.inscriptionservice.entities.Inscription;
import com.architecture.inscriptionservice.entities.StatutInscription;
import com.architecture.inscriptionservice.feign.CoursClient;
import com.architecture.inscriptionservice.feign.EtudiantClient;
import com.architecture.inscriptionservice.repositories.InscriptionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class InscriptionService {
    private final InscriptionRepository inscriptionRepository;
    private final CoursClient coursClient;
    private final EtudiantClient etudiantClient;

    @Transactional
    public InscriptionDTO inscrire(InscriptionDTO inscriptionDTO) {
        // Vérifier si l'étudiant existe via Feign Client
        try {
            etudiantClient.getEtudiantById(inscriptionDTO.getEtudiantId());
        } catch (Exception e) {
            throw new RuntimeException("Étudiant non trouvé");
        }

        // Vérifier si le cours existe via Feign Client
        try {
            coursClient.getCoursById(inscriptionDTO.getCoursId());
        } catch (Exception e) {
            throw new RuntimeException("Cours non trouvé");
        }

        // Vérifier si l'étudiant n'est pas déjà inscrit
        inscriptionRepository.findByEtudiantIdAndCoursId(
                inscriptionDTO.getEtudiantId(),
                inscriptionDTO.getCoursId()).ifPresent(i -> {
                    throw new RuntimeException("L'étudiant est déjà inscrit à ce cours");
                });

        Inscription inscription = new Inscription();
        inscription.setEtudiantId(inscriptionDTO.getEtudiantId());
        inscription.setCoursId(inscriptionDTO.getCoursId());
        inscription.setDateInscription(LocalDateTime.now());
        inscription.setStatut(StatutInscription.ACTIVE);
        inscription.setProgression(0.0);

        Inscription saved = inscriptionRepository.save(inscription);
        return convertToDTO(saved);
    }

    public List<InscriptionDTO> getInscriptionsByEtudiant(Long etudiantId) {
        return inscriptionRepository.findByEtudiantId(etudiantId).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public List<InscriptionDTO> getInscriptionsByCours(Long coursId) {
        return inscriptionRepository.findByCoursId(coursId).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public InscriptionDTO getInscription(Long id) {
        Inscription inscription = inscriptionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Inscription non trouvée"));
        return convertToDTO(inscription);
    }

    @Transactional
    public InscriptionDTO updateProgression(Long id, Double progression) {
        Inscription inscription = inscriptionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Inscription non trouvée"));

        inscription.setProgression(progression);

        if (progression >= 100.0) {
            inscription.setStatut(StatutInscription.TERMINEE);
            inscription.setDateCompletionCours(LocalDateTime.now());
        }

        Inscription updated = inscriptionRepository.save(inscription);
        return convertToDTO(updated);
    }

    @Transactional
    public InscriptionDTO attribuerNote(Long id, Double note) {
        Inscription inscription = inscriptionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Inscription non trouvée"));

        inscription.setNote(note);
        Inscription updated = inscriptionRepository.save(inscription);
        return convertToDTO(updated);
    }

    @Transactional
    public void annulerInscription(Long id) {
        Inscription inscription = inscriptionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Inscription non trouvée"));

        inscription.setStatut(StatutInscription.ABANDONNEE);
        inscriptionRepository.save(inscription);
    }

    public Long getNombreInscrits(Long coursId) {
        return inscriptionRepository.countByCoursId(coursId);
    }

    private InscriptionDTO convertToDTO(Inscription inscription) {
        InscriptionDTO dto = new InscriptionDTO();
        dto.setId(inscription.getId());
        dto.setEtudiantId(inscription.getEtudiantId());
        dto.setCoursId(inscription.getCoursId());
        dto.setDateInscription(inscription.getDateInscription());
        dto.setStatut(inscription.getStatut());
        dto.setProgression(inscription.getProgression());
        dto.setDateCompletionCours(inscription.getDateCompletionCours());
        dto.setNote(inscription.getNote());
        return dto;
    }
}
