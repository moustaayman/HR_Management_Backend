package com.example.hr_management_fsts_backend.entities;

import com.example.hr_management_fsts_backend.enums.Echlon;
import com.example.hr_management_fsts_backend.enums.Grade;
import com.example.hr_management_fsts_backend.enums.Post;
import com.example.hr_management_fsts_backend.enums.Sexe;
import jakarta.persistence.*;
import lombok.*;

import javax.validation.constraints.Pattern;
import java.util.Collection;
import java.util.Date;

@Entity
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
@Inheritance(strategy = InheritanceType.JOINED)
public class Employe {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long doti;
    @Lob
    private byte [] photoProfile;
    private String nom;
    private String prenom;
    private Date dateNaissance;
    private String lieuNaissance;
    private String cin;
    private Date dateRecrutement;
    private Boolean exerFst;
    private Long indice;
    private Post post;
    private Date dateEffectPost;
    private Grade grade;
    private Date dateEffectGrade;
    private Echlon echlon;
    private Date dateEffectEchlon;
    private Sexe sexe;
    private int nombreEnfants;
    private String email;
    @Pattern(regexp="\\d{10}", message="Phone number must be 10 digits")
    private String phoneNumber;
    @OneToMany(mappedBy = "employe", fetch = FetchType.LAZY)
    private Collection<Demmande> demmandeCollection;
    @OneToMany(mappedBy = "employe", fetch = FetchType.LAZY)
    private Collection<HistoriquePassage> historiquePassageCollection;
}
