package com.example.hr_management_fsts_backend.services;

import com.example.hr_management_fsts_backend.DTOs.AllDemmandeDto;
import com.example.hr_management_fsts_backend.DTOs.SingleDemmandeDto;
import com.example.hr_management_fsts_backend.entities.Demmande;
import com.example.hr_management_fsts_backend.entities.Employe;
import com.example.hr_management_fsts_backend.entities.HistoriquePassage;
import com.example.hr_management_fsts_backend.entities.Professeur;
import com.example.hr_management_fsts_backend.enums.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;
import java.util.Optional;

public interface DemmandeService {
    //all demmande
    public List<AllDemmandeDto> listDemmande();
    //all demmande of an employee
    public List<AllDemmandeDto> listDemmandeByDotiEmployee(Long doti);
    // single demmande of an employee
    public SingleDemmandeDto singleDemmande(Long doti);
    public Demmande demmandeUpdateProfesseur(Long doti, MultipartFile pieceJointe, TypeDemmande typeDemmande) throws IOException;
    public void rappelerProfUpdateGradePost(Long doti, TypeDemmande typeDemmande);
    public HistoriquePassage updatePostProfesseur(Long idProfesseur);
    public HistoriquePassage updateGradeProfesseur(Long idProfesseur);
    public HistoriquePassage updateEchlonProfesseur(Long doti);
    public Demmande accepterDemmandeUpdateProfesseur(Long idDemmande, TypeDemmande typeDemmande, String justification, Optional<EtatCivil> etatCivil, Optional<Integer> nmbreEnfs);
    public Demmande refuseDemmandeUpdateProfesseur(Long idDemmande, TypeDemmande typeDemmande, String justification);
}
