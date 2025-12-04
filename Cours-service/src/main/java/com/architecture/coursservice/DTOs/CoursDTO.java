package com.architecture.coursservice.DTOs;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CoursDTO {
    private Long id;

    @NotBlank(message = "Le titre est obligatoire")
    private String titre;

    private String description;

    @NotNull(message = "L'ID du professeur est obligatoire")
    private Long professeurId;

    private String contenu;
    private String videoUrl;

    @NotBlank(message = "Le niveau est obligatoire")
    private String niveau;

    private Double duree;
    private Boolean actif;
}
