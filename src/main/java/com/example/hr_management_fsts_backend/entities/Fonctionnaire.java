package com.example.hr_management_fsts_backend.entities;

import jakarta.persistence.Entity;
import lombok.*;

@Entity
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Fonctionnaire extends Employe{
    private String service;
}