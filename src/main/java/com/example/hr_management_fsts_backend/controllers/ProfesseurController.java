package com.example.hr_management_fsts_backend.controllers;

import com.example.hr_management_fsts_backend.entities.Employe;
import com.example.hr_management_fsts_backend.entities.Professeur;
import com.example.hr_management_fsts_backend.services.ProfesseurService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/professeurs")
@AllArgsConstructor
public class ProfesseurController {
    private final ProfesseurService professeurService;

    @GetMapping
    public ResponseEntity<List<Professeur>> getAllProfesseurs() {
        List<Professeur> professeurs = professeurService.getAllProfesseurs();
        return ResponseEntity.ok(professeurs);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Professeur> getProfesseurById(@PathVariable Long id) {
        Optional<Professeur> professeur = professeurService.getProfesseurById(id);
        return professeur.map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Professeur> saveProfesseur(@RequestBody Professeur professeur) {
        Optional<Professeur> savedProfesseur = professeurService.saveProfesseur(professeur);
        return savedProfesseur.map(ResponseEntity::ok).orElse(ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Professeur> updateProfesseur(@PathVariable Long id, @RequestBody Professeur professeur) {
        Optional<Professeur> updatedProfesseur = professeurService.updateProfesseur(id, professeur);
        return updatedProfesseur.map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProfesseur(@PathVariable Long id) {
        professeurService.deleteProfesseur(id);
        return ResponseEntity.noContent().build();
    }
}
