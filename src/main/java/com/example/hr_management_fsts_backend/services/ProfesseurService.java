package com.example.hr_management_fsts_backend.services;

import com.example.hr_management_fsts_backend.DTOs.ProfesseurFullDto;
import com.example.hr_management_fsts_backend.entities.Professeur;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

public interface ProfesseurService {
    public List<Professeur> getAllProfesseurs();
    public List<ProfesseurFullDto> getAllProfesseursAsFullDto();
    public Professeur getProfesseurById(Long id);
    public Professeur saveProfesseur(Professeur professeur, MultipartFile photoPofile) throws IOException;
    public void deleteProfesseur(Long id);
    public byte[] exportProfesseurs() throws IOException;
    public void saveAll(List<Professeur> professeurs);
}
