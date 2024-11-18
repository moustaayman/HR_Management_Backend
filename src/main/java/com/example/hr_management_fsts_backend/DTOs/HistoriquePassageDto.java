package com.example.hr_management_fsts_backend.DTOs;


import com.example.hr_management_fsts_backend.enums.Echlon;
import com.example.hr_management_fsts_backend.enums.Grade;
import com.example.hr_management_fsts_backend.enums.Post;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class HistoriquePassageDto {
    private Long id;
    private Post post;
    private Grade grade;
    private Echlon echlon;
    private Date dateEffect;
    private Long employeId;
    private String employeNom;
    private String employePrenom;
}