package com.example.hr_management_fsts_backend.repositories;

import com.example.hr_management_fsts_backend.entities.Demmande;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DemmandeRepository extends JpaRepository<Demmande, Long> {
}
