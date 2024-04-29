package com.example.hr_management_fsts_backend.entities;

import com.example.hr_management_fsts_backend.enums.Status;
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
    //@Lob
    //private List<byte []> piecesJointes;
    private Status status;
    private Date dateConfirmation;
    private Date DateReponse;
    private String justification;
    @ManyToOne
    private Employe employe;
}
