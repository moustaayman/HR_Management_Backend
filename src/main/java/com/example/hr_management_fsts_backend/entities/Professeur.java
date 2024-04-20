package com.example.hr_management_fsts_backend.entities;

import com.example.hr_management_fsts_backend.enums.Departement;
import com.example.hr_management_fsts_backend.enums.Specialite;
import jakarta.persistence.Entity;
import lombok.*;

@Entity
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class Professeur extends Employe{
    private Departement departement;
    private Specialite specialite;
}