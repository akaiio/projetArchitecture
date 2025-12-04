package com.architecture.coursservice.controllers;

import com.architecture.coursservice.DTOs.CoursDTO;
import com.architecture.coursservice.services.CoursService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/cours")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class CoursController {
    private final CoursService coursService;

    @PostMapping
    public ResponseEntity<CoursDTO> creerCours(@Valid @RequestBody CoursDTO coursDTO) {
        CoursDTO created = coursService.creerCours(coursDTO);
        return new ResponseEntity<>(created, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<CoursDTO>> getAllCours() {
        List<CoursDTO> cours = coursService.getAllCours();
        return ResponseEntity.ok(cours);
    }

    @GetMapping("/{id}")
    public ResponseEntity<CoursDTO> getCoursById(@PathVariable Long id) {
        CoursDTO cours = coursService.getCoursById(id);
        return ResponseEntity.ok(cours);
    }

    @GetMapping("/professeur/{professeurId}")
    public ResponseEntity<List<CoursDTO>> getCoursByProfesseur(@PathVariable Long professeurId) {
        List<CoursDTO> cours = coursService.getCoursByProfesseur(professeurId);
        return ResponseEntity.ok(cours);
    }

    @PutMapping("/{id}")
    public ResponseEntity<CoursDTO> updateCours(@PathVariable Long id,
            @Valid @RequestBody CoursDTO coursDTO) {
        CoursDTO updated = coursService.updateCours(id, coursDTO);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCours(@PathVariable Long id) {
        coursService.deleteCours(id);
        return ResponseEntity.noContent().build();
    }
}