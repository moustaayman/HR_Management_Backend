package com.example.hr_management_fsts_backend.repositories;

import com.example.hr_management_fsts_backend.entities.Professeur;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProfesseurRepository extends JpaRepository<Professeur, Long> {
}
