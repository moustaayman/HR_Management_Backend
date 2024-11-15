package com.example.hr_management_fsts_backend.controllers;

import com.example.hr_management_fsts_backend.entities.Employe;
import com.example.hr_management_fsts_backend.entities.Fonctionnaire;
import com.example.hr_management_fsts_backend.entities.Professeur;
import com.example.hr_management_fsts_backend.services.FonctionnaireService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/fonctionnaires")
@AllArgsConstructor
public class FonctionnaireController {
    private final FonctionnaireService fonctionnaireService;

    /*@GetMapping
    public ResponseEntity<List<Fonctionnaire>> getAllFonctionnaires() {
        List<Fonctionnaire> fonctionnaires = fonctionnaireService.getAllFonctionnaires();
        return ResponseEntity.ok(fonctionnaires);
    }*/

    //@GetMapping("/{id}")
    public ResponseEntity<Fonctionnaire> getFonctionnaireById(@PathVariable Long id) {
        Fonctionnaire fonctionnaire = fonctionnaireService.getFonctionnaireById(id);
        return new ResponseEntity<>(fonctionnaire, HttpStatus.OK);
    }

   /* @PostMapping
    public ResponseEntity<Fonctionnaire> saveFonctionnaire(@RequestBody Fonctionnaire fonctionnaire) {
        Fonctionnaire savedFonctionnaire = fonctionnaireService.saveFonctionnaires(fonctionnaire);
        return ResponseEntity.ok(savedFonctionnaire);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Fonctionnaire> updateFonctionnaire(@PathVariable Long id, @RequestBody Fonctionnaire fonctionnaire) {
        Optional<Fonctionnaire> updatedFonctionnaire = fonctionnaireService.updateFonctionnaires(id, fonctionnaire);
        return updatedFonctionnaire.map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteFonctionnaire(@PathVariable Long id) {
        fonctionnaireService.deleteFonctionnaires(id);
        return ResponseEntity.noContent().build();
    }*/
}
