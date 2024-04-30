package com.example.hr_management_fsts_backend.entities;

import com.example.hr_management_fsts_backend.enums.Echlon;
import com.example.hr_management_fsts_backend.enums.Grade;
import com.example.hr_management_fsts_backend.enums.Post;
import jakarta.persistence.*;
import lombok.*;

import java.util.Date;

@Entity
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class HistoriquePassage {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    private Post ancienPost;
    private Post nouveauPost;
    private Grade ancienGrade;
    private Grade nouveauGrade;
    private Echlon ancienEchlon;
    private Echlon nouveauEchlon;
    private Date dateEffect;
    @ManyToOne
    private Employe employe;
}
