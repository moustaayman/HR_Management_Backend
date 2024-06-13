package com.example.hr_management_fsts_backend.controllers;

import com.example.hr_management_fsts_backend.DTOs.ProfesseurFullDto;
import com.example.hr_management_fsts_backend.entities.Employe;
import com.example.hr_management_fsts_backend.entities.Professeur;
import com.example.hr_management_fsts_backend.services.ProfesseurService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/v1/professeurs")
@AllArgsConstructor
public class ProfesseurController {
    private final ProfesseurService professeurService;

    @GetMapping
    @PreAuthorize("hasAuthority('SCOPE_ROLE_RH')")
    public ResponseEntity<List<ProfesseurFullDto>> getAllProfesseurs() {
        List<ProfesseurFullDto> professeurs = professeurService.getAllProfesseursAsFullDto();
        return new ResponseEntity<>(professeurs, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAuthority('SCOPE_ROLE_Professeur')")
    public ResponseEntity<Professeur> getProfesseurById(@PathVariable Long id) {
        Optional<Professeur> professeur = professeurService.getProfesseurById(id);
        return professeur.map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    @PreAuthorize("hasAuthority('SCOPE_ROLE_RH')")
    public ResponseEntity<Professeur> saveProfesseur(@RequestParam("image") MultipartFile photoPofile, Professeur professeur) throws IOException {
        Optional<Professeur> savedProfesseur = professeurService.saveProfesseur(professeur, photoPofile);
        return savedProfesseur.map(ResponseEntity::ok).orElse(ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build());
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAuthority('SCOPE_ROLE_RH')")
    public ResponseEntity<Void> deleteProfesseur(@PathVariable Long id) {
        professeurService.deleteProfesseur(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/export")
    @PreAuthorize("hasAuthority('SCOPE_ROLE_RH')")
    public ResponseEntity<byte[]> exportTable() throws IOException {
        byte[] excelBytes = professeurService.exportProfesseurs();

        HttpHeaders headers = new HttpHeaders();
        headers.add("Content-Disposition", "attachment; filename=professeurs.xlsx");

        return new ResponseEntity<>(excelBytes, headers, HttpStatus.OK);
    }

}
