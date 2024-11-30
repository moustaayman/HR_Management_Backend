package com.example.hr_management_fsts_backend.services;

import com.example.hr_management_fsts_backend.DTOs.EmployeDto;
import com.example.hr_management_fsts_backend.DTOs.EmployeFullDto;
import com.example.hr_management_fsts_backend.DTOs.EmployeSituationDto;
import com.example.hr_management_fsts_backend.entities.Demmande;
import com.example.hr_management_fsts_backend.entities.Employe;
import com.example.hr_management_fsts_backend.enums.EtatCivil;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.Optional;

public interface EmployeService {
    public List<Employe> getAllEmployes();
    Employe getEmployeById(Long id);
    public Employe updateEmail(Long doti, String newEmail);
    public Employe updatePhoneNumber(Long doti, String newPhoneNumber);
    public Employe getEmployeByEmail(String email);
    public List<EmployeDto> getAllEmployesAsDto();
    public EmployeFullDto convertToFullDto(Employe employe);
    public List<EmployeFullDto> getAllEmployesAsFullDto();
    public List<EmployeSituationDto> getEmployeSituations();
    public List<EmployeSituationDto> getEmployeSituationsByYear(int year);
}

