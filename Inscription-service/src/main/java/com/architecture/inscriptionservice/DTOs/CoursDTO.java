package com.architecture.inscriptionservice.DTOs;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CoursDTO {
    private Long id;
    private String titre;
    private String description;
    private Long professeurId;
    private String contenu;
    private String videoUrl;
    private String niveau;
    private Double duree;
    private LocalDateTime dateCreation;
    private Boolean actif;
}
