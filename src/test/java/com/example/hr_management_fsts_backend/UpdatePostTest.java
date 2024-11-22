package com.example.hr_management_fsts_backend;


import com.example.hr_management_fsts_backend.entities.Demmande;
import com.example.hr_management_fsts_backend.entities.Employe;
import com.example.hr_management_fsts_backend.entities.HistoriquePassage;
import com.example.hr_management_fsts_backend.entities.Professeur;
import com.example.hr_management_fsts_backend.enums.*;
import com.example.hr_management_fsts_backend.errors.CustomException;
import com.example.hr_management_fsts_backend.repositories.DemmandeRepository;
import com.example.hr_management_fsts_backend.repositories.HistoriquePassageRepository;
import com.example.hr_management_fsts_backend.repositories.ProfesseurRepository;
import com.example.hr_management_fsts_backend.services.ServiceImpl.DemmandeServiceImpl;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mock.web.MockMultipartFile;

import java.io.IOException;
import java.sql.Date;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Optional;

public class UpdatePostTest {
    @Mock
    private ProfesseurRepository professeurRepository;
    @Mock
    private DemmandeRepository demmandeRepository;

    @Mock
    private HistoriquePassageRepository historiquePassageRepository;

    @InjectMocks
    private DemmandeServiceImpl demmandeService;

    private final SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");

    public UpdatePostTest() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    public void updatePostProfesseur_PAtoPH(){
        Professeur professeur = new Professeur();
        professeur.setDoti(123456L);
        LocalDate dateRecrutement = LocalDate.now().minus(5, ChronoUnit.YEARS); // Set recruitment date 5 years ago

        professeur.setGrade(Grade.gradeC); // Example grade
        professeur.setEchlon(Echlon.echlonB); // Example echlon
        professeur.setPost(Post.PA);
        professeur.setDateEffectPost(Date.valueOf(dateRecrutement));
        Long doti = 123456L;
        Optional<Professeur> professeurOptional = Optional.of(professeur);

        Mockito.when(professeurRepository.findById(doti)).thenReturn(professeurOptional);
        HistoriquePassage historiquePassage = demmandeService.updatePostProfesseur(doti);

        Assertions.assertNotNull(historiquePassage);
        Assertions.assertEquals(Echlon.echlonA, professeur.getEchlon());
        Assertions.assertEquals(Grade.gradeC, professeur.getGrade());
        Assertions.assertEquals(Post.PH, professeur.getPost());

        Assertions.assertEquals(Echlon.echlonB, historiquePassage.getEchlon());
        Assertions.assertEquals(Grade.gradeC, historiquePassage.getGrade());
        Assertions.assertEquals(Post.PA, historiquePassage.getPost());
        Assertions.assertEquals(sdf.format(new java.util.Date()), sdf.format(historiquePassage.getDateEffect()));

    }
    @Test
    public void refuseUpdatePostProfesseur_PAtoPH(){
        Professeur professeur = new Professeur();
        professeur.setDoti(123456L);
        LocalDate dateRecrutement = LocalDate.now().minus(3, ChronoUnit.YEARS); // Set recruitment date 5 years ago

        professeur.setGrade(Grade.gradeC); // Example grade
        professeur.setEchlon(Echlon.echlonB); // Example echlon
        professeur.setPost(Post.PA);
        professeur.setDateEffectPost(Date.valueOf(dateRecrutement));
        Long doti = 123456L;
        Optional<Professeur> professeurOptional = Optional.of(professeur);

        Mockito.when(professeurRepository.findById(doti)).thenReturn(professeurOptional);
//        HistoriquePassage historiquePassage = demmandeService.updatePostProfesseur(doti);
        Assertions.assertThrows(CustomException.BadRequestException.class, () -> {
            demmandeService.updatePostProfesseur(doti);
        });
    }
    @Test
    public void updatePostProfesseur_PHtoPES(){
        Professeur professeur = new Professeur();
        professeur.setDoti(123456L);
        LocalDate dateRecrutement = LocalDate.now().minus(7, ChronoUnit.YEARS); // Set recruitment date 7 years ago

        professeur.setGrade(Grade.gradeC); // Example grade
        professeur.setEchlon(Echlon.echlonB); // Example echlon
        professeur.setPost(Post.PH);
        professeur.setDateEffectPost(Date.valueOf(dateRecrutement));
        Long doti = 123456L;
        Optional<Professeur> professeurOptional = Optional.of(professeur);

        Mockito.when(professeurRepository.findById(doti)).thenReturn(professeurOptional);

        HistoriquePassage historiquePassage = demmandeService.updatePostProfesseur(doti);

        Assertions.assertNotNull(historiquePassage);
        Assertions.assertEquals(Grade.gradeC, professeur.getGrade());
        Assertions.assertEquals(Echlon.echlonA, professeur.getEchlon());
        Assertions.assertEquals(Post.PES, professeur.getPost());

        Assertions.assertEquals(Echlon.echlonB, historiquePassage.getEchlon());
        Assertions.assertEquals(Grade.gradeC, historiquePassage.getGrade());
        Assertions.assertEquals(Post.PH, historiquePassage.getPost());
        Assertions.assertEquals(sdf.format(new java.util.Date()), sdf.format(historiquePassage.getDateEffect()));
    }
    @Test
    public void refuseUpdatePostProfesseur_PHtoPES(){
        Professeur professeur = new Professeur();
        professeur.setDoti(123456L);
        LocalDate dateRecrutement = LocalDate.now().minus(5, ChronoUnit.YEARS); // Set recruitment date 7 years ago

        professeur.setGrade(Grade.gradeC); // Example grade
        professeur.setEchlon(Echlon.echlonB); // Example echlon
        professeur.setPost(Post.PH);
        professeur.setDateEffectPost(Date.valueOf(dateRecrutement));
        Long doti = 123456L;
        Optional<Professeur> professeurOptional = Optional.of(professeur);

        Mockito.when(professeurRepository.findById(doti)).thenReturn(professeurOptional);

        Assertions.assertThrows(CustomException.BadRequestException.class, () -> {
            demmandeService.updatePostProfesseur(doti);
        });

    }
    @Test
    public void updatePostProfesseur_PEStoPES(){
        Professeur professeur = new Professeur();
        professeur.setDoti(123456L);
        LocalDate dateRecrutement = LocalDate.now().minus(6, ChronoUnit.YEARS); // Set recruitment date 2 years ago

        professeur.setGrade(Grade.gradeC); // Example grade
        professeur.setEchlon(Echlon.echlonB); // Example echlon
        professeur.setPost(Post.PES);
        professeur.setDateEffectPost(Date.valueOf(dateRecrutement));
        Long doti = 123456L;
        Optional<Professeur> professeurOptional = Optional.of(professeur);

        Mockito.when(professeurRepository.findById(doti)).thenReturn(professeurOptional);

        Assertions.assertThrows(CustomException.BadRequestException.class, () -> {
            demmandeService.updatePostProfesseur(doti);
        });
//        Assertions.assertNull(historiquePassage);
//        Assertions.assertEquals(Grade.gradeC, professeur.getGrade());
//        Assertions.assertEquals(Echlon.echlonB, professeur.getEchlon());
//        Assertions.assertEquals(Post.PES, professeur.getPost());
    }


}
