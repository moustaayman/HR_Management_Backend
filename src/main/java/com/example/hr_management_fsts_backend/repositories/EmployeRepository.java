package com.example.hr_management_fsts_backend.repositories;

import com.example.hr_management_fsts_backend.entities.Employe;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface EmployeRepository extends JpaRepository<Employe, Long> {
    Optional<Employe> findByEmail(String email);
    Optional<Employe> findByDoti(Long doti);
    Optional<Employe> findByRefreshToken(String refreshToken);

}
