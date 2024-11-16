package com.example.hr_management_fsts_backend.entities;

import com.example.hr_management_fsts_backend.enums.Echlon;
import com.example.hr_management_fsts_backend.enums.Grade;
import com.example.hr_management_fsts_backend.enums.Post;
import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.*;

import java.util.Date;

@Entity
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class HistoriquePassage {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    private Post Post;
    private Grade Grade;
    private Echlon Echlon;
    private Date dateEffect;
    @ManyToOne(fetch = FetchType.LAZY)
    @JsonBackReference
    private Employe employe;
}
