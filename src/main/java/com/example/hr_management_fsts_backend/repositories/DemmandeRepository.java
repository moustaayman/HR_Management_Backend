package com.example.hr_management_fsts_backend.repositories;

import com.example.hr_management_fsts_backend.entities.Demmande;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DemmandeRepository extends JpaRepository<Demmande, Long> {
    @Query("SELECT d FROM Demmande d WHERE d.employe.doti = :doti")
    public List<Demmande> findByEmployeDoti(@Param("doti") Long doti);
}
