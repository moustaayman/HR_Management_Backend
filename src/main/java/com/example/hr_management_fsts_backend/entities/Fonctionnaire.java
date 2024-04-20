package com.example.hr_management_fsts_backend.entities;

import com.example.hr_management_fsts_backend.enums.Fonction;
import com.example.hr_management_fsts_backend.enums.Service;
import jakarta.persistence.Entity;
import lombok.*;

@Entity
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class Fonctionnaire extends Employe{
    private Service service;
    private Fonction fonction;
}