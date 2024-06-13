package com.example.hr_management_fsts_backend.DTOs;

import com.example.hr_management_fsts_backend.enums.TypeDemmande;
import lombok.Data;

@Data
public class DemmandeCreationDto {
    private TypeDemmande typeDemmande;
    private String justification;
}