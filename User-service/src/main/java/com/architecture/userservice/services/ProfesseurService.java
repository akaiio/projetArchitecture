package com.architecture.userservice.services;

import com.architecture.userservice.DTOs.ProfesseurDTO;
import com.architecture.userservice.DTOs.CreateProfesseurRequest;
import com.architecture.userservice.entities.Professeur;
import com.architecture.userservice.entities.ProfesseurStatus;
import com.architecture.userservice.repositories.ProfesseurRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class ProfesseurService {

    private final ProfesseurRepository professeurRepository;

    public ProfesseurDTO createProfesseur(CreateProfesseurRequest request) {

        if (professeurRepository.findByEmail(request.getEmail()).isPresent()) {
            throw new RuntimeException("Email déjà existant");
        }

        Professeur professeur = Professeur.builder()
                .firstName(request.getFirstName())
                .lastName(request.getLastName())
                .email(request.getEmail())
                .password(request.getPassword()) // à encoder
                .phone(request.getPhone())
                .specialization(request.getSpecialization())
                .status(ProfesseurStatus.ACTIVE)
                .hireDate(new Date())
                .build();

        Professeur saved = professeurRepository.save(professeur);
        return mapToDTO(saved);
    }

    public ProfesseurDTO getProfesseurById(Long id) {
        Professeur professeur = professeurRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Professeur non trouvé"));
        return mapToDTO(professeur);
    }

    public ProfesseurDTO getProfesseurByEmail(String email) {
        Professeur professeur = professeurRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Professeur non trouvé"));
        return mapToDTO(professeur);
    }

    public List<ProfesseurDTO> getAllProfesseurs() {
        return professeurRepository.findAll().stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    public List<ProfesseurDTO> getProfesseursBySpecialization(String specialization) {
        return professeurRepository.findBySpecialization(specialization).stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    public List<ProfesseurDTO> searchProfesseurs(String keyword) {
        return professeurRepository
                .findByFirstNameContainingOrLastNameContaining(keyword, keyword)
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    public ProfesseurDTO updateProfesseur(Long id, CreateProfesseurRequest request) {
        Professeur professeur = professeurRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Professeur non trouvé"));

        professeur.setFirstName(request.getFirstName());
        professeur.setLastName(request.getLastName());
        professeur.setEmail(request.getEmail());
        professeur.setPhone(request.getPhone());
        professeur.setSpecialization(request.getSpecialization());

        Professeur updated = professeurRepository.save(professeur);
        return mapToDTO(updated);
    }

    public void deleteProfesseur(Long id) {
        if (!professeurRepository.existsById(id)) {
            throw new RuntimeException("Professeur non trouvé");
        }
        professeurRepository.deleteById(id);
    }

    private ProfesseurDTO mapToDTO(Professeur professeur) {
        return ProfesseurDTO.builder()
                .id(professeur.getId())
                .firstName(professeur.getFirstName())
                .lastName(professeur.getLastName())
                .email(professeur.getEmail())
                .phone(professeur.getPhone())
                .specialization(professeur.getSpecialization())
                .status(professeur.getStatus().name())
                .hireDate(professeur.getHireDate())
                .build();
    }
}
