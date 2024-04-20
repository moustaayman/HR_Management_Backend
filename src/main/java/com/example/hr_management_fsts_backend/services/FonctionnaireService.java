package com.example.hr_management_fsts_backend.services;

import com.example.hr_management_fsts_backend.entities.Employe;
import com.example.hr_management_fsts_backend.entities.Fonctionnaire;
import com.example.hr_management_fsts_backend.entities.Professeur;

import java.util.List;
import java.util.Optional;

public interface FonctionnaireService {
    public List<Fonctionnaire> getAllFonctionnaires();
    public Optional<Fonctionnaire> getFonctionnaireById(Long id);
    public Fonctionnaire saveFonctionnaires(Fonctionnaire fonctionnaire);
    public Optional<Fonctionnaire> updateFonctionnaires(Long id, Fonctionnaire fonctionnaire);
    public void deleteFonctionnaires(Long id);
}
