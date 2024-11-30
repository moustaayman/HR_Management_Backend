package com.example.hr_management_fsts_backend.controllers;

import com.example.hr_management_fsts_backend.DTOs.EmployeDto;
import com.example.hr_management_fsts_backend.DTOs.EmployeFullDto;
import com.example.hr_management_fsts_backend.DTOs.EmployeSituationDto;
import com.example.hr_management_fsts_backend.entities.Employe;
import com.example.hr_management_fsts_backend.entities.Professeur;
import com.example.hr_management_fsts_backend.enums.Role;
import com.example.hr_management_fsts_backend.errors.CustomException;
import com.example.hr_management_fsts_backend.services.EmployeService;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cglib.core.Local;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/v1/employes")
@AllArgsConstructor
@CrossOrigin("http://localhost:5173/")
public class EmployeController {

    private EmployeService employeService;

    @GetMapping
    public ResponseEntity<List<EmployeFullDto>> getAllEmploye() {
        List<EmployeFullDto> employes = employeService.getAllEmployesAsFullDto();
        return new ResponseEntity<>(employes, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAuthority('SCOPE_ROLE_RH')")
    public ResponseEntity<Employe> getEmployeById(@PathVariable Long id) {
        Employe employe = employeService.getEmployeById(id);
        return new ResponseEntity<>(employe, HttpStatus.OK);
    }
    @GetMapping("/findByEmail/{email}")
    //@PreAuthorize("hasAuthority('SCOPE_ROLE_RH')")
    public ResponseEntity<Employe> findByEmail(@PathVariable String email) {
        Employe employe = employeService.getEmployeByEmail(email);
        return new ResponseEntity<>(employe, HttpStatus.OK);
    }

    //@PutMapping("/updateEmail/{doti}")
    public ResponseEntity<Employe> updateEmail(@PathVariable Long doti, @RequestParam String newEmail) {
        Employe updatedEmploye = employeService.updateEmail(doti, newEmail);
        return new ResponseEntity<>(updatedEmploye, HttpStatus.OK);
    }


    @PutMapping("/updatePhoneNumber/{doti}")
    //@PreAuthorize("hasAuthority('SCOPE_Professeur') or hasAuthority('SCOPE_Fonctionnaire')")
    public ResponseEntity<Employe> updatePhoneNumber(@PathVariable Long doti, @RequestParam String newPhoneNumber) {
        Employe updatedEmploye = employeService.updatePhoneNumber(doti, newPhoneNumber);
        return new ResponseEntity<>(updatedEmploye, HttpStatus.OK);
    }
//    @GetMapping("/situations")
//    @PreAuthorize("hasAuthority('SCOPE_ROLE_RH')")
//    public ResponseEntity<List<EmployeSituationDto>> getEmployeSituations() {
//        List<EmployeSituationDto> employes = employeService.getEmployeSituations();
//        return new ResponseEntity<>(employes, HttpStatus.OK);
//    }
    @GetMapping("/situations/{year}")
    @PreAuthorize("hasAuthority('SCOPE_ROLE_RH')")
    public ResponseEntity<List<EmployeSituationDto>> getEmployeSituationsByYear(@PathVariable int year) {
        List<EmployeSituationDto> employes ;
        if ( LocalDate.now().getYear() > year) {
            throw new CustomException.BadRequestException("L'année doit être inférieure à l'année actuelle");
        }else if(LocalDate.now().getYear() == year) {
            employes = employeService.getEmployeSituations();
        }
        else {
            employes = employeService.getEmployeSituationsByYear(year);
        }
        return new ResponseEntity<>(employes, HttpStatus.OK);
    }
}
