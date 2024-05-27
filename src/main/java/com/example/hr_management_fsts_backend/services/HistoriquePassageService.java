package com.example.hr_management_fsts_backend.services;

import com.example.hr_management_fsts_backend.entities.HistoriquePassage;

import java.util.List;

public interface HistoriquePassageService {
    public List<HistoriquePassage> listHistoriquePassages();
    public List<HistoriquePassage> listHistoriquePassagesByDoti(Long doti);
}
