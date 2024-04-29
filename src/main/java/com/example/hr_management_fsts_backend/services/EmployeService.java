package com.example.hr_management_fsts_backend.services;

import com.example.hr_management_fsts_backend.entities.Demmande;
import com.example.hr_management_fsts_backend.entities.Employe;
import com.example.hr_management_fsts_backend.enums.EtatCivil;

import java.util.List;
import java.util.Optional;

public interface EmployeService {
    public List<Employe> getAllEmployes();
    Optional<Employe> getEmployeById(Long id);

    public void updateNmbreEnfs(int nmbreEnfs);
    public void updateEmail(String newEmail);
    public void updatePhoneNumber(String newPhoneNumber);
    public void demandeUpdateEtatCivil(EtatCivil etatCivil);
    public List<Demmande> listDemmande(Long Doti);
}
