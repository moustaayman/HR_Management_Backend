package com.example.hr_management_fsts_backend.services;

import com.example.hr_management_fsts_backend.entities.Demmande;
import com.example.hr_management_fsts_backend.entities.Employe;
import com.example.hr_management_fsts_backend.entities.HistoriquePassage;
import com.example.hr_management_fsts_backend.entities.Professeur;
import com.example.hr_management_fsts_backend.enums.Echlon;
import com.example.hr_management_fsts_backend.enums.Grade;
import com.example.hr_management_fsts_backend.enums.Post;
import com.example.hr_management_fsts_backend.enums.TypeDemmande;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

public interface DemmandeService {
    public List<Demmande> listDemmande();
    public List<Demmande> getAllDemmandes();
    public Demmande demmandeUpdateGradePostProfesseur(Long doti, MultipartFile pieceJointe, TypeDemmande typeDemmande) throws IOException;
    public void rappelerProfUpdateGradePost(Long doti, TypeDemmande typeDemmande);
    public HistoriquePassage updatePostProfesseur(Long idProfesseur);
    public HistoriquePassage updateGradeProfesseur(Long idProfesseur);
    public HistoriquePassage updateEchlonProfesseur(Long doti);
    public Demmande accepterDemmandeUpdatePostGrade(Long idDemmande, TypeDemmande typeDemmande, String justification);
    public Demmande refuseDemmandeUpdatePostGrade(Long idDemmande, TypeDemmande typeDemmande, String justification);


}
