package com.example.hr_management_fsts_backend.services;

import com.example.hr_management_fsts_backend.entities.Employe;

import java.util.List;
import java.util.Optional;

public interface EmployeService {
    List<Employe> getAllEmployes();
    Optional<Employe> getEmployeById(Long id);
}
