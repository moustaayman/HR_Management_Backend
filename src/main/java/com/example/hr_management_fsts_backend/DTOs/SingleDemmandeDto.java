package com.example.hr_management_fsts_backend.DTOs;

import com.example.hr_management_fsts_backend.enums.Status;
import com.example.hr_management_fsts_backend.enums.TypeDemmande;
import org.springframework.web.multipart.MultipartFile;

import java.util.Date;

public record SingleDemmandeDto(Long doti, Status status, Date dateDemmande, Date DateReponse, TypeDemmande typeDemmande, String description, byte[] pieceJoint, EmployeDto employeDto) {
}
