package com.example.hr_management_fsts_backend.DTOs;

import com.example.hr_management_fsts_backend.enums.EtatCivil;
import com.example.hr_management_fsts_backend.enums.Status;
import com.example.hr_management_fsts_backend.enums.TypeDemmande;

import java.util.Date;

public record AllDemmandeDto(Long doti, Status status, Date dateDemmande, byte [] pieceJointe, Date DateReponse, Integer nmbreEnfts, EtatCivil etatCivil, TypeDemmande typeDemmande, EmployeDto employeDto) {
}
