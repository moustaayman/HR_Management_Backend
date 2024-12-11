package com.example.hr_management_fsts_backend.DTOs;

import com.example.hr_management_fsts_backend.enums.*;
import lombok.Builder;

import java.util.Date;
@lombok.Data
@Builder

public class EmployeSituationDto {
    Long doti;
    String nom;
    String prenom;
    Post post;
    Date dateEffectPost;
    Grade grade;
    Date dateEffectGrade;
    Echlon echlon;
    Date dateEffectEchlon;
    Date ProposedDateEffectEchelon;
    Echlon ProposedEchlon;
    Boolean isEligibleForNextPost;
    Grade ProposedGrade;


}
