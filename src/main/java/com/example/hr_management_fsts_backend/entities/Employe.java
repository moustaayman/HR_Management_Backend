package com.example.hr_management_fsts_backend.entities;

import com.example.hr_management_fsts_backend.enums.Echlon;
import com.example.hr_management_fsts_backend.enums.Grade;
import com.example.hr_management_fsts_backend.enums.Sexe;
import jakarta.persistence.*;
import lombok.*;

import javax.validation.constraints.Pattern;
import java.util.Date;

@Entity
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
@Inheritance(strategy = InheritanceType.JOINED)
public class Employe {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long doti;
    private String nom;
    private String prenom;
    private Date dateNaissance;
    private String lieuNaissance;
    private String cin;
    private Date dateRecrutement;
    private Grade grade;
    private Date dateEffect;
    private Boolean exerFst;
    private Long indice;
    private Echlon echlon;
    private Sexe sexe;
    private int nombreEnfants;
    @Pattern(regexp="\\d{10}", message="Phone number must be 10 digits")
    private String phoneNumber;
}
