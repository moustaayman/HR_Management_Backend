package com.example.hr_management_fsts_backend.controllers;

import com.example.hr_management_fsts_backend.DTOs.HistoriquePassageDto;
import com.example.hr_management_fsts_backend.entities.HistoriquePassage;
import com.example.hr_management_fsts_backend.mappers.HistoriquePassageMapper;
import com.example.hr_management_fsts_backend.services.HistoriquePassageService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/historique")
@AllArgsConstructor
public class HistoriqueController {
    private HistoriquePassageService historiquePassageService;

    @GetMapping
    @PreAuthorize("hasAuthority('SCOPE_ROLE_RH')")
    public ResponseEntity<List<HistoriquePassageDto>> listHistoriquePassage() {
        List<HistoriquePassage> historiquePassagesList = historiquePassageService.listHistoriquePassages();
//        return new ResponseEntity<>(historiquePassagesList, HttpStatus.OK);
        return new ResponseEntity<>(HistoriquePassageMapper.toDtoList(historiquePassagesList), HttpStatus.OK);
    }

    @GetMapping("/{doti}")
    //@PreAuthorize("hasAuthority('SCOPE_ROLE_RH')")
    public ResponseEntity<List<HistoriquePassageDto>> listHistoriquePassage(@PathVariable Long doti) {
        List<HistoriquePassage> historiquePassagesList = historiquePassageService.listHistoriquePassagesByDoti(doti);
//        return new ResponseEntity<>(historiquePassagesList, HttpStatus.OK);
        return new ResponseEntity<>(HistoriquePassageMapper.toDtoList(historiquePassagesList), HttpStatus.OK);
    }
}
