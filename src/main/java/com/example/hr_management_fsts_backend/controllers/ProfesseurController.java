package com.example.hr_management_fsts_backend.controllers;

import com.example.hr_management_fsts_backend.DTOs.ProfesseurFullDto;
import com.example.hr_management_fsts_backend.entities.Employe;
import com.example.hr_management_fsts_backend.entities.Professeur;
import com.example.hr_management_fsts_backend.enums.*;
import com.example.hr_management_fsts_backend.services.ProfesseurService;
import lombok.AllArgsConstructor;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStream;
import java.text.SimpleDateFormat;
import java.util.*;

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
        return ResponseEntity.ok(professeurService.getProfesseurById(id));
    }

    @PostMapping
    @PreAuthorize("hasAuthority('SCOPE_ROLE_RH')")
    public ResponseEntity<Professeur> saveProfesseur(@RequestParam("image") MultipartFile photoPofile, Professeur professeur) throws IOException {
        return ResponseEntity.ok(professeurService.saveProfesseur(professeur, photoPofile));

    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAuthority('SCOPE_ROLE_RH')")
    public ResponseEntity<Void> deleteProfesseur(@PathVariable Long id) {
        professeurService.deleteProfesseur(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/import")
    @PreAuthorize("hasAuthority('SCOPE_ROLE_RH')")
    public ResponseEntity<String> exportTable(@RequestParam("file") MultipartFile file) throws IOException {
        try (InputStream inputStream = file.getInputStream(); Workbook workbook = new XSSFWorkbook(inputStream)) {
            Sheet sheet = workbook.getSheetAt(0);
            List<Professeur> professeurs = new ArrayList<>();
            List<String> errors = new ArrayList<>();

            SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");

            for (int i = 1; i <= sheet.getLastRowNum(); i++) { // Start at row 1 to skip headers
                Row row = sheet.getRow(i);
                try {
                    Professeur professeur = new Professeur();
                    professeur.setNom(row.getCell(1).getStringCellValue()); // Nom & Prénom
                    professeur.setRole(Role.Professeur);
                    professeur.setPrenom(row.getCell(2).getStringCellValue()); // الاســـــــــــــــــــم الكـــــــــــــــــــامل
                    professeur.setGrade(Grade.valueOf(row.getCell(3).getStringCellValue())); // Grade
                    professeur.setCin(row.getCell(4).getStringCellValue()); // CIN
//                    professeur.setDoti((long) row.getCell(5).getNumericCellValue() ); // DOTI
                    professeur.setDateRecrutement(dateFormat.parse(row.getCell(6).getStringCellValue())); // Date de recrutement
                    professeur.setExerFst(row.getCell(7).getBooleanCellValue()); // Exer à la FST
                    professeur.setEchlon(Echlon.valueOf(row.getCell(8).getStringCellValue())); // Echelon
                    professeur.setDateEffectEchlon(dateFormat.parse(row.getCell(9).getStringCellValue())); // Date d'effet
                    professeur.setDateEffectPost(dateFormat.parse(row.getCell(9).getStringCellValue())); // Date d'effet
                    professeur.setDateEffectGrade(dateFormat.parse(row.getCell(9).getStringCellValue())); // Date d'effet
                    professeur.setDateNaissance(dateFormat.parse(row.getCell(10).getStringCellValue())); // Date de naissance
                    professeur.setLieuNaissance(row.getCell(11).getStringCellValue()); // Lieu
                    professeur.setIndice((long) row.getCell(12).getNumericCellValue()); // INDICE
                    professeur.setEmail(row.getCell(13).getStringCellValue());//EMAIL
                    professeur.setEtatCivil(EtatCivil.valueOf(row.getCell(14).getStringCellValue()));//ETAT CIVIL
                    professeur.setSexe(Sexe.valueOf(row.getCell(15).getStringCellValue()));//SEXE
                    professeur.setPhoneNumber(String.valueOf(row.getCell(16).getNumericCellValue()));//TELEPHONE
                    professeur.setPassword("$2a$10$mrqwM4sfwmitr0J3utLBRe1IOjgfUKcZx8b3W.hNsXyaQScZL/VZa");
                    professeur.setDepartement(Departement.departementA);
                    professeur.setSpecialite(Specialite.specialiteA);
                    professeur.setPost(Post.PA);


                    professeurs.add(professeur);
                } catch (Exception e) {
                    errors.add("Row " + (i + 1) + ": " + e.getMessage());
                }
            }

            professeurService.saveAll(professeurs);

            if (!errors.isEmpty()) {
                return new ResponseEntity<>("Some rows failed validation: \n" + String.join("\n", errors), HttpStatus.BAD_REQUEST);
            }

            return ResponseEntity.ok("File processed successfully, all professors added to the database.");
        } catch (Exception e) {
            return new ResponseEntity<>("Error processing file: " + e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

}
