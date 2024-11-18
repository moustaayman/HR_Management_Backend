package com.example.hr_management_fsts_backend.mappers;

import com.example.hr_management_fsts_backend.DTOs.HistoriquePassageDto;
import com.example.hr_management_fsts_backend.entities.HistoriquePassage;
import com.example.hr_management_fsts_backend.entities.Employe;

import java.util.List;
import java.util.stream.Collectors;

public class HistoriquePassageMapper {

    public static HistoriquePassageDto toDto(HistoriquePassage historiquePassage) {
        return HistoriquePassageDto.builder()
                .id(historiquePassage.getId())
                .post(historiquePassage.getPost())
                .grade(historiquePassage.getGrade())
                .echlon(historiquePassage.getEchlon())
                .dateEffect(historiquePassage.getDateEffect())
                .employeId(historiquePassage.getEmploye().getDoti())
                .employeNom(historiquePassage.getEmploye().getNom())
                .employePrenom(historiquePassage.getEmploye().getPrenom())
                .build();
    }

    public static List<HistoriquePassageDto> toDtoList(List<HistoriquePassage> historiquePassages) {
        return historiquePassages.stream()
                .map(HistoriquePassageMapper::toDto)
                .collect(Collectors.toList());
    }

    public static HistoriquePassage toEntity(HistoriquePassageDto historiquePassageDto, Employe employe) {
        return HistoriquePassage.builder()
                .id(historiquePassageDto.getId())
                .Post(historiquePassageDto.getPost())
                .Grade(historiquePassageDto.getGrade())
                .Echlon(historiquePassageDto.getEchlon())
                .dateEffect(historiquePassageDto.getDateEffect())
                .employe(employe)
                .build();
    }
}