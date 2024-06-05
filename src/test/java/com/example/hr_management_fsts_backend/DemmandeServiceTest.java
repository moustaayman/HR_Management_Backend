package com.example.hr_management_fsts_backend;

import com.example.hr_management_fsts_backend.entities.Demmande;
import com.example.hr_management_fsts_backend.entities.Employe;
import com.example.hr_management_fsts_backend.entities.HistoriquePassage;
import com.example.hr_management_fsts_backend.entities.Professeur;
import com.example.hr_management_fsts_backend.enums.*;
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

public class DemmandeServiceTest {
    @Mock
    private ProfesseurRepository professeurRepository;
    @Mock
    private DemmandeRepository demmandeRepository;

    @InjectMocks
    private DemmandeServiceImpl demmandeService;

    public DemmandeServiceTest() {
        MockitoAnnotations.openMocks(this);
    }
    private SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");

    @Test
    public void updateEchlonProfesseur_PA_gradeA_EchlonAtoEchlonBTest() {
        Professeur professeur = new Professeur();
        professeur.setDoti(123456L);
        LocalDate dateRecrutement = LocalDate.now().minus(2, ChronoUnit.YEARS); // Set recruitment date 2 years ago

        professeur.setGrade(Grade.gradeA); // Example grade
        professeur.setEchlon(Echlon.echlonA); // Example echlon
        professeur.setPost(Post.PA);
        professeur.setDateEffectEchlon(Date.valueOf(dateRecrutement));
        Long doti = 123456L; 
        Optional<Professeur> professeurOptional = Optional.of(professeur);

        Mockito.when(professeurRepository.findById(doti)).thenReturn(professeurOptional);

        HistoriquePassage historiquePassage = demmandeService.updateEchlonProfesseur(doti);

        Assertions.assertNotNull(historiquePassage);
        Assertions.assertEquals(Echlon.echlonB, professeur.getEchlon());
        Assertions.assertEquals(Echlon.echlonA,historiquePassage.getAncienEchlon());
        Assertions.assertEquals(Echlon.echlonB,historiquePassage.getNouveauEchlon());
        Assertions.assertEquals(Grade.gradeA, historiquePassage.getAncienGrade());
        Assertions.assertEquals(Grade.gradeA, historiquePassage.getNouveauGrade());
        Assertions.assertEquals(Post.PA, historiquePassage.getAncienPost());
        Assertions.assertEquals(Post.PA, historiquePassage.getNouveauPost());
        Assertions.assertEquals(sdf.format(new java.util.Date()), sdf.format(historiquePassage.getDateEffect()));
    }
    @Test
    public void updateEchlonProfesseur_PA_gradeA_EchlonBtoEchlonCTest() {
        Professeur professeur = new Professeur();
        professeur.setDoti(123456L);
        LocalDate dateRecrutement = LocalDate.now().minus(2, ChronoUnit.YEARS); // Set recruitment date 2 years ago

        professeur.setGrade(Grade.gradeA); // Example grade
        professeur.setEchlon(Echlon.echlonB); // Example echlon
        professeur.setPost(Post.PA);
        professeur.setDateEffectEchlon(Date.valueOf(dateRecrutement));
        Long doti = 123456L; 
        Optional<Professeur> professeurOptional = Optional.of(professeur);

        Mockito.when(professeurRepository.findById(doti)).thenReturn(professeurOptional);

        HistoriquePassage historiquePassage = demmandeService.updateEchlonProfesseur(doti);

        Assertions.assertNotNull(historiquePassage);
        Assertions.assertEquals(Echlon.echlonC, professeur.getEchlon());
        Assertions.assertEquals(Echlon.echlonB,historiquePassage.getAncienEchlon());
        Assertions.assertEquals(Echlon.echlonC,historiquePassage.getNouveauEchlon());
        Assertions.assertEquals(Grade.gradeA, historiquePassage.getAncienGrade());
        Assertions.assertEquals(Grade.gradeA, historiquePassage.getNouveauGrade());
        Assertions.assertEquals(Post.PA, historiquePassage.getAncienPost());
        Assertions.assertEquals(Post.PA, historiquePassage.getNouveauPost());
        Assertions.assertEquals(sdf.format(new java.util.Date()), sdf.format(historiquePassage.getDateEffect()));
    }
    @Test
    public void updateEchlonProfesseur_PA_gradeA_EchlonD_to_EchlonETest() {
        Professeur professeur = new Professeur();
        professeur.setDoti(123456L);
        LocalDate dateRecrutement = LocalDate.now().minus(2, ChronoUnit.YEARS); // Set recruitment date 2 years ago

        professeur.setGrade(Grade.gradeA); // Example grade
        professeur.setEchlon(Echlon.echlonD); // Example echlon
        professeur.setPost(Post.PA);
        professeur.setDateEffectEchlon(Date.valueOf(dateRecrutement));
        Long doti = 123456L; 
        Optional<Professeur> professeurOptional = Optional.of(professeur);

        Mockito.when(professeurRepository.findById(doti)).thenReturn(professeurOptional);

        HistoriquePassage historiquePassage = demmandeService.updateEchlonProfesseur(doti);

        Assertions.assertNull(historiquePassage);
        Assertions.assertEquals(Echlon.echlonD, professeur.getEchlon());
    }
    @Test
    public void updateEchlonProfesseur_PH_gradeC_EchlonDtoEchlonETest() {
        Professeur professeur = new Professeur();
        professeur.setDoti(123456L);
        LocalDate dateRecrutement = LocalDate.now().minus(2, ChronoUnit.YEARS); // Set recruitment date 2 years ago

        professeur.setGrade(Grade.gradeC); // Example grade
        professeur.setEchlon(Echlon.echlonD); // Example echlon
        professeur.setPost(Post.PH);
        professeur.setDateEffectEchlon(Date.valueOf(dateRecrutement));
        Long doti = 123456L; 
        Optional<Professeur> professeurOptional = Optional.of(professeur);

        Mockito.when(professeurRepository.findById(doti)).thenReturn(professeurOptional);

        HistoriquePassage historiquePassage = demmandeService.updateEchlonProfesseur(doti);

        Assertions.assertNotNull(historiquePassage);
        Assertions.assertEquals(Echlon.echlonE, professeur.getEchlon());
        Assertions.assertEquals(Echlon.echlonD,historiquePassage.getAncienEchlon());
        Assertions.assertEquals(Echlon.echlonE,historiquePassage.getNouveauEchlon());
        Assertions.assertEquals(Grade.gradeC, historiquePassage.getAncienGrade());
        Assertions.assertEquals(Grade.gradeC, historiquePassage.getNouveauGrade());
        Assertions.assertEquals(Post.PH, historiquePassage.getAncienPost());
        Assertions.assertEquals(Post.PH, historiquePassage.getNouveauPost());
        Assertions.assertEquals(sdf.format(new java.util.Date()), sdf.format(historiquePassage.getDateEffect()));
    }
    @Test
    public void updateEchlonProfesseur_PES_gradeC_EchlonEtoEchlonFTest() {
        Professeur professeur = new Professeur();
        professeur.setDoti(123456L);
        LocalDate dateRecrutement = LocalDate.now().minus(2, ChronoUnit.YEARS); // Set recruitment date 2 years ago

        professeur.setGrade(Grade.gradeC); // Example grade
        professeur.setEchlon(Echlon.echlonE); // Example echlon
        professeur.setPost(Post.PES);
        professeur.setDateEffectEchlon(Date.valueOf(dateRecrutement));
        Long doti = 123456L; 
        Optional<Professeur> professeurOptional = Optional.of(professeur);

        Mockito.when(professeurRepository.findById(doti)).thenReturn(professeurOptional);

        HistoriquePassage historiquePassage = demmandeService.updateEchlonProfesseur(doti);

        Assertions.assertNotNull(historiquePassage);
        Assertions.assertEquals(Echlon.echlonF, professeur.getEchlon());
        Assertions.assertEquals(Echlon.echlonE,historiquePassage.getAncienEchlon());
        Assertions.assertEquals(Echlon.echlonF,historiquePassage.getNouveauEchlon());
        Assertions.assertEquals(Grade.gradeC, historiquePassage.getAncienGrade());
        Assertions.assertEquals(Grade.gradeC, historiquePassage.getNouveauGrade());
        Assertions.assertEquals(Post.PES, historiquePassage.getAncienPost());
        Assertions.assertEquals(Post.PES, historiquePassage.getNouveauPost());
        Assertions.assertEquals(sdf.format(new java.util.Date()), sdf.format(historiquePassage.getDateEffect()));
    }
    @Test
    public void updateGradeProfesseur_PA_GradeAtoGradeB(){
        Professeur professeur = new Professeur();
        professeur.setDoti(123456L);
        LocalDate dateRecrutement = LocalDate.now().minus(6, ChronoUnit.YEARS); // Set recruitment date 2 years ago

        professeur.setGrade(Grade.gradeA); // Example grade
        professeur.setEchlon(Echlon.echlonB); // Example echlon
        professeur.setPost(Post.PA);
        professeur.setDateEffectGrade(Date.valueOf(dateRecrutement));
        Long doti = 123456L; 
        Optional<Professeur> professeurOptional = Optional.of(professeur);

        Mockito.when(professeurRepository.findById(doti)).thenReturn(professeurOptional);

        HistoriquePassage historiquePassage = demmandeService.updateGradeProfesseur(doti);

        Assertions.assertNotNull(historiquePassage);
        Assertions.assertEquals(Grade.gradeB, professeur.getGrade());
        Assertions.assertEquals(Echlon.echlonB,historiquePassage.getAncienEchlon());
        Assertions.assertEquals(Echlon.echlonA,historiquePassage.getNouveauEchlon());
        Assertions.assertEquals(Grade.gradeA, historiquePassage.getAncienGrade());
        Assertions.assertEquals(Grade.gradeB, historiquePassage.getNouveauGrade());
        Assertions.assertEquals(Post.PA, historiquePassage.getAncienPost());
        Assertions.assertEquals(Post.PA, historiquePassage.getNouveauPost());
        Assertions.assertEquals(sdf.format(new java.util.Date()), sdf.format(historiquePassage.getDateEffect()));
    }
    @Test
    public void updateGradeProfesseur_PA_GradeCtoGradeD(){
        Professeur professeur = new Professeur();
        professeur.setDoti(123456L);
        LocalDate dateRecrutement = LocalDate.now().minus(6, ChronoUnit.YEARS); // Set recruitment date 2 years ago

        professeur.setGrade(Grade.gradeC); // Example grade
        professeur.setEchlon(Echlon.echlonB); // Example echlon
        professeur.setPost(Post.PA);
        professeur.setDateEffectGrade(Date.valueOf(dateRecrutement));
        Long doti = 123456L; 
        Optional<Professeur> professeurOptional = Optional.of(professeur);

        Mockito.when(professeurRepository.findById(doti)).thenReturn(professeurOptional);

        HistoriquePassage historiquePassage = demmandeService.updateGradeProfesseur(doti);

        Assertions.assertNotNull(historiquePassage);
        Assertions.assertEquals(Grade.gradeD, professeur.getGrade());
        Assertions.assertEquals(Echlon.echlonB,historiquePassage.getAncienEchlon());
        Assertions.assertEquals(Echlon.echlonA,historiquePassage.getNouveauEchlon());
        Assertions.assertEquals(Grade.gradeC, historiquePassage.getAncienGrade());
        Assertions.assertEquals(Grade.gradeD, historiquePassage.getNouveauGrade());
        Assertions.assertEquals(Post.PA, historiquePassage.getAncienPost());
        Assertions.assertEquals(Post.PA, historiquePassage.getNouveauPost());
        Assertions.assertEquals(sdf.format(new java.util.Date()), sdf.format(historiquePassage.getDateEffect()));
    }
    @Test
    public void updateGradeProfesseur_PH_GradeBtoGradeC(){
        Professeur professeur = new Professeur();
        professeur.setDoti(123456L);
        LocalDate dateRecrutement = LocalDate.now().minus(6, ChronoUnit.YEARS); // Set recruitment date 2 years ago

        professeur.setGrade(Grade.gradeB); // Example grade
        professeur.setEchlon(Echlon.echlonB); // Example echlon
        professeur.setPost(Post.PH);
        professeur.setDateEffectGrade(Date.valueOf(dateRecrutement));
        Long doti = 123456L; 
        Optional<Professeur> professeurOptional = Optional.of(professeur);

        Mockito.when(professeurRepository.findById(doti)).thenReturn(professeurOptional);

        HistoriquePassage historiquePassage = demmandeService.updateGradeProfesseur(doti);

        Assertions.assertNotNull(historiquePassage);
        Assertions.assertEquals(Grade.gradeC, professeur.getGrade());
        Assertions.assertEquals(Echlon.echlonB,historiquePassage.getAncienEchlon());
        Assertions.assertEquals(Echlon.echlonA,historiquePassage.getNouveauEchlon());
        Assertions.assertEquals(Grade.gradeB, historiquePassage.getAncienGrade());
        Assertions.assertEquals(Grade.gradeC, historiquePassage.getNouveauGrade());
        Assertions.assertEquals(Post.PH, historiquePassage.getAncienPost());
        Assertions.assertEquals(Post.PH, historiquePassage.getNouveauPost());
        Assertions.assertEquals(sdf.format(new java.util.Date()), sdf.format(historiquePassage.getDateEffect()));
    }
    @Test
    public void updateGradeProfesseur_PES_GradeBtoGradeC(){
        Professeur professeur = new Professeur();
        professeur.setDoti(123456L);
        LocalDate dateRecrutement = LocalDate.now().minus(6, ChronoUnit.YEARS); // Set recruitment date 2 years ago

        professeur.setGrade(Grade.gradeB); // Example grade
        professeur.setEchlon(Echlon.echlonB); // Example echlon
        professeur.setPost(Post.PES);
        professeur.setDateEffectGrade(Date.valueOf(dateRecrutement));
        Long doti = 123456L; 
        Optional<Professeur> professeurOptional = Optional.of(professeur);

        Mockito.when(professeurRepository.findById(doti)).thenReturn(professeurOptional);

        HistoriquePassage historiquePassage = demmandeService.updateGradeProfesseur(doti);

        Assertions.assertNotNull(historiquePassage);
        Assertions.assertEquals(Grade.gradeC, professeur.getGrade());
        Assertions.assertEquals(Echlon.echlonB,historiquePassage.getAncienEchlon());
        Assertions.assertEquals(Echlon.echlonA,historiquePassage.getNouveauEchlon());
        Assertions.assertEquals(Grade.gradeB, historiquePassage.getAncienGrade());
        Assertions.assertEquals(Grade.gradeC, historiquePassage.getNouveauGrade());
        Assertions.assertEquals(Post.PES, historiquePassage.getAncienPost());
        Assertions.assertEquals(Post.PES, historiquePassage.getNouveauPost());
        Assertions.assertEquals(sdf.format(new java.util.Date()), sdf.format(historiquePassage.getDateEffect()));
    }
    @Test
    public void updateGradeProfesseur_PH_GradeCtoGradeC(){
        Professeur professeur = new Professeur();
        professeur.setDoti(123456L);
        LocalDate dateRecrutement = LocalDate.now().minus(6, ChronoUnit.YEARS); // Set recruitment date 2 years ago

        professeur.setGrade(Grade.gradeC); // Example grade
        professeur.setEchlon(Echlon.echlonB); // Example echlon
        professeur.setPost(Post.PH);
        professeur.setDateEffectGrade(Date.valueOf(dateRecrutement));
        Long doti = 123456L; 
        Optional<Professeur> professeurOptional = Optional.of(professeur);

        Mockito.when(professeurRepository.findById(doti)).thenReturn(professeurOptional);

        HistoriquePassage historiquePassage = demmandeService.updateGradeProfesseur(doti);

        Assertions.assertNull(historiquePassage);
        Assertions.assertEquals(Grade.gradeC, professeur.getGrade());
        Assertions.assertEquals(Echlon.echlonB, professeur.getEchlon());
        Assertions.assertEquals(Post.PH, professeur.getPost());
    }
    @Test
    public void updateGradeProfesseur_PES_GradeCtoGradeC(){
        Professeur professeur = new Professeur();
        professeur.setDoti(123456L);
        LocalDate dateRecrutement = LocalDate.now().minus(6, ChronoUnit.YEARS); // Set recruitment date 2 years ago

        professeur.setGrade(Grade.gradeC); // Example grade
        professeur.setEchlon(Echlon.echlonB); // Example echlon
        professeur.setPost(Post.PES);
        professeur.setDateEffectGrade(Date.valueOf(dateRecrutement));
        Long doti = 123456L; 
        Optional<Professeur> professeurOptional = Optional.of(professeur);

        Mockito.when(professeurRepository.findById(doti)).thenReturn(professeurOptional);

        HistoriquePassage historiquePassage = demmandeService.updateGradeProfesseur(doti);

        Assertions.assertNull(historiquePassage);
        Assertions.assertEquals(Grade.gradeC, professeur.getGrade());
        Assertions.assertEquals(Echlon.echlonB, professeur.getEchlon());
        Assertions.assertEquals(Post.PES, professeur.getPost());
    }
    @Test
    public void updatePostProfesseur_PAtoPH(){
        Professeur professeur = new Professeur();
        professeur.setDoti(123456L);
        LocalDate dateRecrutement = LocalDate.now().minus(6, ChronoUnit.YEARS); // Set recruitment date 2 years ago

        professeur.setGrade(Grade.gradeC); // Example grade
        professeur.setEchlon(Echlon.echlonB); // Example echlon
        professeur.setPost(Post.PA);
        professeur.setDateEffectPost(Date.valueOf(dateRecrutement));
        Long doti = 123456L; 
        Optional<Professeur> professeurOptional = Optional.of(professeur);

        Mockito.when(professeurRepository.findById(doti)).thenReturn(professeurOptional);

        HistoriquePassage historiquePassage = demmandeService.updatePostProfesseur(doti);

        Assertions.assertNotNull(historiquePassage);
        Assertions.assertEquals(Grade.gradeA, professeur.getGrade());
        Assertions.assertEquals(Echlon.echlonA, professeur.getEchlon());
        Assertions.assertEquals(Post.PH, professeur.getPost());

        Assertions.assertEquals(Echlon.echlonB, historiquePassage.getAncienEchlon());
        Assertions.assertEquals(Echlon.echlonA, historiquePassage.getNouveauEchlon());
        Assertions.assertEquals(Grade.gradeC, historiquePassage.getAncienGrade());
        Assertions.assertEquals(Grade.gradeA, historiquePassage.getNouveauGrade());
        Assertions.assertEquals(Post.PA, historiquePassage.getAncienPost());
        Assertions.assertEquals(Post.PH, historiquePassage.getNouveauPost());
        Assertions.assertEquals(sdf.format(new java.util.Date()), sdf.format(historiquePassage.getDateEffect()));

    }
    @Test
    public void updatePostProfesseur_PHtoPES(){
        Professeur professeur = new Professeur();
        professeur.setDoti(123456L);
        LocalDate dateRecrutement = LocalDate.now().minus(6, ChronoUnit.YEARS); // Set recruitment date 2 years ago

        professeur.setGrade(Grade.gradeC); // Example grade
        professeur.setEchlon(Echlon.echlonB); // Example echlon
        professeur.setPost(Post.PH);
        professeur.setDateEffectPost(Date.valueOf(dateRecrutement));
        Long doti = 123456L; 
        Optional<Professeur> professeurOptional = Optional.of(professeur);

        Mockito.when(professeurRepository.findById(doti)).thenReturn(professeurOptional);

        HistoriquePassage historiquePassage = demmandeService.updatePostProfesseur(doti);

        Assertions.assertNotNull(historiquePassage);
        Assertions.assertEquals(Grade.gradeA, professeur.getGrade());
        Assertions.assertEquals(Echlon.echlonA, professeur.getEchlon());
        Assertions.assertEquals(Post.PES, professeur.getPost());

        Assertions.assertEquals(Echlon.echlonB, historiquePassage.getAncienEchlon());
        Assertions.assertEquals(Echlon.echlonA, historiquePassage.getNouveauEchlon());
        Assertions.assertEquals(Grade.gradeC, historiquePassage.getAncienGrade());
        Assertions.assertEquals(Grade.gradeA, historiquePassage.getNouveauGrade());
        Assertions.assertEquals(Post.PH, historiquePassage.getAncienPost());
        Assertions.assertEquals(Post.PES, historiquePassage.getNouveauPost());
        Assertions.assertEquals(sdf.format(new java.util.Date()), sdf.format(historiquePassage.getDateEffect()));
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

        HistoriquePassage historiquePassage = demmandeService.updatePostProfesseur(doti);

        Assertions.assertNull(historiquePassage);
        Assertions.assertEquals(Grade.gradeC, professeur.getGrade());
        Assertions.assertEquals(Echlon.echlonB, professeur.getEchlon());
        Assertions.assertEquals(Post.PES, professeur.getPost());
    }

    @Test
    public void demmandeUpdateProfesseurPost() throws IOException {
        Professeur professeur = new Professeur();
        Long doti = 123456L; 
        professeur.setDoti(doti);

        Optional<Professeur> professeurOptional = Optional.of(professeur);
        MockMultipartFile file = new MockMultipartFile("file", "test.txt", "text/plain", "test data".getBytes());

        Mockito.when(professeurRepository.findById(doti)).thenReturn(professeurOptional);
        Demmande demmande = demmandeService.demmandeUpdateProfesseur(doti, file, TypeDemmande.updatePost, Optional.empty(), Optional.empty());

        Assertions.assertNotNull(demmande);
        Assertions.assertEquals(Status.EN_ATTENTE, demmande.getStatus());
        Assertions.assertEquals(doti, demmande.getEmploye().getDoti());
        Assertions.assertEquals(TypeDemmande.updatePost, demmande.getTypeDemmande());
    }

    @Test
    public void demmandeUpdateProfesseurGrade() throws IOException {
        Professeur professeur = new Professeur();
        Long doti = 123456L; 
        professeur.setDoti(doti);

        Optional<Professeur> professeurOptional = Optional.of(professeur);
        MockMultipartFile file = new MockMultipartFile("file", "test.txt", "text/plain", "test data".getBytes());

        Mockito.when(professeurRepository.findById(doti)).thenReturn(professeurOptional);
        Demmande demmande = demmandeService.demmandeUpdateProfesseur(doti, file, TypeDemmande.updateGrade, Optional.empty(), Optional.empty());

        Assertions.assertNotNull(demmande);
        Assertions.assertEquals(Status.EN_ATTENTE, demmande.getStatus());
        Assertions.assertEquals(doti, demmande.getEmploye().getDoti());
        Assertions.assertEquals(TypeDemmande.updateGrade, demmande.getTypeDemmande());
    }
    
    @Test
    public void accepterDemmandeUpdateProfesseurPost(){
        Long doti = 123456L;
        Long dotiProf = 9999L;
        Employe employe = new Employe();
        employe.setDoti(dotiProf);

        Demmande demmande = Demmande.builder().id(doti).typeDemmande(TypeDemmande.updatePost).employe(employe).build();
        Optional<Demmande> optionalDemmande = Optional.of(demmande);
        Mockito.when(demmandeRepository.findById(doti)).thenReturn(optionalDemmande);
        String justification = "accepted";
        Demmande demmande1 = demmandeService.accepterDemmandeUpdateProfesseur(doti, justification);

        Assertions.assertNotNull(demmande1);
        Assertions.assertEquals(Status.ACCEPTE, demmande1.getStatus());
        Assertions.assertEquals(justification, demmande1.getJustification());
    }
    @Test
    public void accepterDemmandeUpdateProfesseurGrade(){
        Long doti = 123456L;
        Long dotiProf = 9999L;
        Employe employe = new Employe();
        employe.setDoti(dotiProf);

        Demmande demmande = Demmande.builder().id(doti).typeDemmande(TypeDemmande.updatePost).employe(employe).build();
        Optional<Demmande> optionalDemmande = Optional.of(demmande);
        Mockito.when(demmandeRepository.findById(doti)).thenReturn(optionalDemmande);
        String justification = "accepted";
        Demmande demmande1 = demmandeService.accepterDemmandeUpdateProfesseur(doti, justification);

        Assertions.assertNotNull(demmande1);
        Assertions.assertEquals(Status.ACCEPTE, demmande1.getStatus());
        Assertions.assertEquals(justification, demmande1.getJustification());
    }


    @Test
    public void accepterDemmandeUpdateProfesseurNmbrsEnfts(){
        Long doti = 123456L;
        Long dotiProf = 9999L;
        Employe employe = new Employe();
        employe.setDoti(dotiProf);

        Demmande demmande = Demmande.builder().id(doti).typeDemmande(TypeDemmande.updatePost).employe(employe).nmbreEnfts(3).build();
        Optional<Demmande> optionalDemmande = Optional.of(demmande);
        Mockito.when(demmandeRepository.findById(doti)).thenReturn(optionalDemmande);
        String justification = "accepted";
        Demmande demmande1 = demmandeService.accepterDemmandeUpdateProfesseur(doti, justification);

        Assertions.assertNotNull(demmande1);
        Assertions.assertEquals(Status.ACCEPTE, demmande1.getStatus());
        Assertions.assertEquals(justification, demmande1.getJustification());

      //  Professeur professeur = professeurRepository.findById(do)
    }

    @Test
    public void refuseDemmandeUpdateProfesseur(){
        Long doti = 123456L;
        Long dotiProf = 9999L;
        Employe employe = new Employe();
        employe.setDoti(dotiProf);

        Demmande demmande = Demmande.builder().id(doti).typeDemmande(TypeDemmande.updatePost).employe(employe).build();
        Optional<Demmande> optionalDemmande = Optional.of(demmande);
        Mockito.when(demmandeRepository.findById(doti)).thenReturn(optionalDemmande);
        String justification = "rejected";
        Demmande demmande1 = demmandeService.refuseDemmandeUpdateProfesseur(doti, TypeDemmande.updatePost, justification);

        Assertions.assertNotNull(demmande1);
        Assertions.assertEquals(Status.REFUSE, demmande1.getStatus());
        Assertions.assertEquals(justification, demmande1.getJustification());
    }
}
