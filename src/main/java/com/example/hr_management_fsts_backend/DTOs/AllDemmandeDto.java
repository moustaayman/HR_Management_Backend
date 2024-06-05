package com.example.hr_management_fsts_backend.DTOs;

import com.example.hr_management_fsts_backend.enums.Status;
import com.example.hr_management_fsts_backend.enums.TypeDemmande;

import java.util.Date;

public record AllDemmandeDto(Long doti, Status status, Date dateDemmande, Date DateReponse, TypeDemmande typeDemmande, EmployeDto employeDto) {
}
