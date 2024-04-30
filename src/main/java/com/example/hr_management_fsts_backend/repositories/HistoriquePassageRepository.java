package com.example.hr_management_fsts_backend.repositories;

import com.example.hr_management_fsts_backend.entities.HistoriquePassage;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface HistoriquePassageRepository extends JpaRepository<HistoriquePassage, Long> {
}
