package com.architecture.inscriptionservice.DTOs;


import com.architecture.inscriptionservice.entities.StatutInscription;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Max;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class InscriptionDTO {
    private Long id;

    @NotNull(message = "L'ID de l'étudiant est obligatoire")
    private Long etudiantId;

    @NotNull(message = "L'ID du cours est obligatoire")
    private Long coursId;

    private LocalDateTime dateInscription;
    private StatutInscription statut;

    @Min(value = 0, message = "La progression doit être entre 0 et 100")
    @Max(value = 100, message = "La progression doit être entre 0 et 100")
    private Double progression;

    private LocalDateTime dateCompletionCours;

    @Min(value = 0, message = "La note doit être entre 0 et 20")
    @Max(value = 20, message = "La note doit être entre 0 et 20")
    private Double note;
}