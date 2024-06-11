package com.example.hr_management_fsts_backend.DTOs;

import com.example.hr_management_fsts_backend.entities.HistoriquePassage;
import com.example.hr_management_fsts_backend.enums.*;

import java.util.Date;
import java.util.List;

public record ProfesseurFullDto(
        Long doti,
        byte[] photoProfile,
        String nom,
        String prenom,
        String password,
        Date dateNaissance,
        String lieuNaissance,
        String cin,
        Date dateRecrutement,
        Boolean exerFst,
        Long indice,
        Post post,
        Date dateEffectPost,
        EtatCivil etatCivil,
        Grade grade,
        Date dateEffectGrade,
        Echlon echlon,
        Date dateEffectEchlon,
        Sexe sexe,
        int nombreEnfants,

        String email,
        String phoneNumber,
        Role role,
        Departement departement,
        List<HistoriquePassage> historiquePassageCollection
) {}
