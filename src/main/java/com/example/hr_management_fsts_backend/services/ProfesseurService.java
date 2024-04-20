package com.example.hr_management_fsts_backend.services;

import com.example.hr_management_fsts_backend.entities.Employe;
import com.example.hr_management_fsts_backend.entities.Professeur;

import java.util.List;
import java.util.Optional;

public interface ProfesseurService {
    public List<Professeur> getAllProfesseurs();
    public Optional<Professeur> getProfesseurById(Long id);
    public Optional<Professeur> saveProfesseur(Professeur professeur);
    public Optional<Professeur> updateProfesseur(Long id, Professeur professeur);
    public void deleteProfesseur(Long id);
}
