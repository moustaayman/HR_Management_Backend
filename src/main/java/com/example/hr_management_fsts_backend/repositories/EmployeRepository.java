package com.example.hr_management_fsts_backend.repositories;

import com.example.hr_management_fsts_backend.entities.Employe;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EmployeRepository extends JpaRepository<Employe, Long> {
    Employe findByEmail(String email);
}
