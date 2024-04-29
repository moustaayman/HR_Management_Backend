package com.example.hr_management_fsts_backend.services;

import com.example.hr_management_fsts_backend.entities.Demmande;

import java.util.List;

public interface DemmandeService {
    public List<Demmande> listDemmande();
    public Demmande traiterDemmande(Long idDemmande);
}
