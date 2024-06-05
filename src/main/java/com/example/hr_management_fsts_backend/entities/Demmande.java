package com.example.hr_management_fsts_backend.entities;

import com.example.hr_management_fsts_backend.enums.EtatCivil;
import com.example.hr_management_fsts_backend.enums.Status;
import com.example.hr_management_fsts_backend.enums.TypeDemmande;
import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.*;

import java.io.File;
import java.util.Date;
import java.util.List;
@Entity
@Getter @Setter @Builder @AllArgsConstructor @NoArgsConstructor
public class Demmande {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    @Lob
    @Column(columnDefinition = "MEDIUMBLOB")
    private byte [] pieceJointe;
    private Status status;
    private Date dateDemmande;
    private Date DateReponse;
    private TypeDemmande typeDemmande;
    private String justification;
    private Integer nmbreEnfts;
    private EtatCivil etatCivil;
    @ManyToOne(fetch = FetchType.EAGER)
    @JsonBackReference
    private Employe employe = new Employe();
}
