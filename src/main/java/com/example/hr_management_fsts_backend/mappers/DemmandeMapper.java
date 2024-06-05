package com.example.hr_management_fsts_backend.mappers;

import com.example.hr_management_fsts_backend.DTOs.AllDemmandeDto;
import com.example.hr_management_fsts_backend.DTOs.EmployeDto;
import com.example.hr_management_fsts_backend.DTOs.SingleDemmandeDto;
import com.example.hr_management_fsts_backend.entities.Demmande;
import com.example.hr_management_fsts_backend.entities.Employe;
import com.example.hr_management_fsts_backend.utils.ImageUtils;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;
import java.util.stream.Collectors;
public class DemmandeMapper {
    public static AllDemmandeDto toDto(Demmande demmande) {
        EmployeDto employeDto = new EmployeDto(
                demmande.getEmploye().getDoti(),
                demmande.getEmploye().getEmail(),
                demmande.getEmploye().getNom(),
                demmande.getEmploye().getPrenom()
        );

        return new AllDemmandeDto(
                demmande.getId(),
                demmande.getStatus(),
                demmande.getDateDemmande(),
                demmande.getDateReponse(),
                demmande.getTypeDemmande(),
                employeDto
        );
    }

    public static List<AllDemmandeDto> toDtoList(List<Demmande> demmandes) {
        return demmandes.stream()
                .map(DemmandeMapper::toDto)
                .collect(Collectors.toList());
    }

    public static SingleDemmandeDto toSingleDto(Demmande demmande) {
        Employe employe = demmande.getEmploye();
        EmployeDto employeDto = new EmployeDto(
                employe.getDoti(),
                employe.getEmail(),
                employe.getNom(),
                employe.getPrenom()
        );

        return new SingleDemmandeDto(
                demmande.getId(),
                demmande.getStatus(),
                demmande.getDateDemmande(),
                demmande.getDateReponse(),
                demmande.getTypeDemmande(),
                demmande.getJustification(),
                ImageUtils.decompressImage(demmande.getPieceJointe()),
                employeDto
        );
    }
}
