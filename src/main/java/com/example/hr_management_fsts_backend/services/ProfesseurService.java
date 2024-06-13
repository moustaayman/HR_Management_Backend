package com.example.hr_management_fsts_backend.services;

import com.example.hr_management_fsts_backend.DTOs.EmployeFullDto;
import com.example.hr_management_fsts_backend.DTOs.ProfesseurFullDto;
import com.example.hr_management_fsts_backend.entities.Employe;
import com.example.hr_management_fsts_backend.entities.Professeur;
import com.example.hr_management_fsts_backend.enums.Echlon;
import com.example.hr_management_fsts_backend.enums.Grade;
import com.example.hr_management_fsts_backend.enums.Post;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;
import java.util.Optional;

public interface ProfesseurService {
    public List<Professeur> getAllProfesseurs();
    public List<ProfesseurFullDto> getAllProfesseursAsFullDto();
    public Optional<Professeur> getProfesseurById(Long id);
    public Optional<Professeur> saveProfesseur(Professeur professeur, MultipartFile photoPofile) throws IOException;
    public void deleteProfesseur(Long id);
    public byte[] exportProfesseurs() throws IOException;
}
