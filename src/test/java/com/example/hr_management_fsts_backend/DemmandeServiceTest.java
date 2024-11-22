//package com.example.hr_management_fsts_backend;
//
//import com.example.hr_management_fsts_backend.entities.Demmande;
//import com.example.hr_management_fsts_backend.entities.Employe;
//import com.example.hr_management_fsts_backend.entities.HistoriquePassage;
//import com.example.hr_management_fsts_backend.entities.Professeur;
//import com.example.hr_management_fsts_backend.enums.*;
//import com.example.hr_management_fsts_backend.errors.CustomException;
//import com.example.hr_management_fsts_backend.repositories.DemmandeRepository;
//import com.example.hr_management_fsts_backend.repositories.HistoriquePassageRepository;
//import com.example.hr_management_fsts_backend.repositories.ProfesseurRepository;
//import com.example.hr_management_fsts_backend.services.ServiceImpl.DemmandeServiceImpl;
//import org.junit.jupiter.api.Assertions;
//import org.junit.jupiter.api.Test;
//import org.mockito.InjectMocks;
//import org.mockito.Mock;
//import org.mockito.Mockito;
//import org.mockito.MockitoAnnotations;
//import org.springframework.mail.javamail.JavaMailSender;
//import org.springframework.mock.web.MockMultipartFile;
//
//import java.io.IOException;
//import java.sql.Date;
//import java.text.SimpleDateFormat;
//import java.time.LocalDate;
//import java.time.temporal.ChronoUnit;
//import java.util.Optional;
//
//public class DemmandeServiceTest {
//
//    @Mock
//    private ProfesseurRepository professeurRepository;
//
//    @Mock
//    private DemmandeRepository demmandeRepository;
//
//    @Mock
//    private HistoriquePassageRepository historiquePassageRepository;
//
//    @InjectMocks
//    private DemmandeServiceImpl demmandeService;
//
//    private final SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
//
//    public DemmandeServiceTest() {
//        MockitoAnnotations.openMocks(this);
//    }
//
//    // Helper method to create a Professeur object
//    private Professeur createProfesseur(Long doti, Post post, Grade grade, Echlon echlon, LocalDate dateEffectEchlon) {
//        Professeur professeur = new Professeur();
//        professeur.setDoti(doti);
//        professeur.setPost(post);
//        professeur.setGrade(grade);
//        professeur.setEchlon(echlon);
//        professeur.setDateEffectEchlon(Date.valueOf(dateEffectEchlon));
//        return professeur;
//    }
//
//    // Helper method to create a Demmande object
//    private Demmande createDemmande(Long id, TypeDemmande typeDemmande, Employe employe) {
//        return Demmande.builder()
//                .id(id)
//                .typeDemmande(typeDemmande)
//                .employe(employe)
//                .status(Status.EN_ATTENTE)
//                .build();
//    }
//
//    @Test
//    public void updateEchlonProfesseur_PA_gradeA_EchlonAtoEchlonB() {
//        Long doti = 123456L;
//        LocalDate twoYearsAgo = LocalDate.now().minus(2, ChronoUnit.YEARS);
//
//        Professeur professeur = createProfesseur(doti, Post.PA, Grade.gradeA, Echlon.echlonA, twoYearsAgo);
//
//        Mockito.when(professeurRepository.findById(doti)).thenReturn(Optional.of(professeur));
//
//        HistoriquePassage historiquePassage = demmandeService.updateEchlonProfesseur(doti);
//
//        Assertions.assertNotNull(historiquePassage);
//        Assertions.assertEquals(Echlon.echlonB, professeur.getEchlon());
//        Assertions.assertEquals(Echlon.echlonB, historiquePassage.getEchlon());
//        Assertions.assertEquals(Grade.gradeA, historiquePassage.getGrade());
//        Assertions.assertEquals(Post.PA, historiquePassage.getPost());
//        Assertions.assertEquals(sdf.format(new java.util.Date()), sdf.format(historiquePassage.getDateEffect()));
//    }
//
//    @Test
//    public void updateGradeProfesseur_PA_GradeAtoGradeB() {
//        Long doti = 123456L;
//        LocalDate sixYearsAgo = LocalDate.now().minus(6, ChronoUnit.YEARS);
//
//        Professeur professeur = createProfesseur(doti, Post.PA, Grade.gradeA, Echlon.echlonB, sixYearsAgo);
//
//        Mockito.when(professeurRepository.findById(doti)).thenReturn(Optional.of(professeur));
//
//        HistoriquePassage historiquePassage = demmandeService.updateGradeProfesseur(doti);
//
//        Assertions.assertNotNull(historiquePassage);
//        Assertions.assertEquals(Grade.gradeB, professeur.getGrade());
//        Assertions.assertEquals(Echlon.echlonA, historiquePassage.getEchlon());
//        Assertions.assertEquals(Grade.gradeB, historiquePassage.getGrade());
//        Assertions.assertEquals(Post.PA, historiquePassage.getPost());
//        Assertions.assertEquals(sdf.format(new java.util.Date()), sdf.format(historiquePassage.getDateEffect()));
//    }
//
////    @Test
////    public void updatePostProfesseur_PAtoPH() {
////        Long doti = 123456L;
////        LocalDate fiveYearsAgo = LocalDate.now().minus(5, ChronoUnit.YEARS);
////
////        Professeur professeur = createProfesseur(doti, Post.PA, Grade.gradeC, Echlon.echlonB, fiveYearsAgo);
////        professeur.setDateEffectPost(Date.valueOf(fiveYearsAgo));
////
////        Mockito.when(professeurRepository.findById(doti)).thenReturn(Optional.of(professeur));
////
////        HistoriquePassage historiquePassage = demmandeService.updatePostProfesseur(doti);
////
////        Assertions.assertNotNull(historiquePassage);
////        Assertions.assertEquals(Grade.gradeC, professeur.getGrade());
////        Assertions.assertEquals(Echlon.echlonA, professeur.getEchlon());
////        Assertions.assertEquals(Post.PH, professeur.getPost());
////        Assertions.assertEquals(Post.PH, historiquePassage.getPost());
////        Assertions.assertEquals(sdf.format(new java.util.Date()), sdf.format(historiquePassage.getDateEffect()));
////    }
//
//    @Test
//<<<<<<< HEAD
//    public void updateGradeProfesseur_PES_GradeBtoGradeC(){
//        Professeur professeur = new Professeur();
//        professeur.setDoti(123456L);
//        LocalDate dateRecrutement = LocalDate.now().minus(6, ChronoUnit.YEARS); // Set recruitment date 2 years ago
//
//        professeur.setGrade(Grade.gradeB); // Example grade
//        professeur.setEchlon(Echlon.echlonB); // Example echlon
//        professeur.setPost(Post.PES);
//        professeur.setDateEffectGrade(Date.valueOf(dateRecrutement));
//        Long doti = 123456L;
//        Optional<Professeur> professeurOptional = Optional.of(professeur);
//
//        Mockito.when(professeurRepository.findById(doti)).thenReturn(professeurOptional);
//
//        HistoriquePassage historiquePassage = demmandeService.updateGradeProfesseur(doti);
//
//        Assertions.assertNotNull(historiquePassage);
//        Assertions.assertEquals(Grade.gradeC, professeur.getGrade());
//        Assertions.assertEquals(Echlon.echlonA,historiquePassage.getEchlon());
//        Assertions.assertEquals(Grade.gradeC, historiquePassage.getGrade());
//        Assertions.assertEquals(Post.PES, historiquePassage.getPost());
//        Assertions.assertEquals(sdf.format(new java.util.Date()), sdf.format(historiquePassage.getDateEffect()));
//    }
//    @Test
//    public void updateGradeProfesseur_PH_GradeCtoGradeC(){
//        Professeur professeur = new Professeur();
//        professeur.setDoti(123456L);
//        LocalDate dateRecrutement = LocalDate.now().minus(6, ChronoUnit.YEARS); // Set recruitment date 2 years ago
//
//        professeur.setGrade(Grade.gradeC); // Example grade
//        professeur.setEchlon(Echlon.echlonB); // Example echlon
//        professeur.setPost(Post.PH);
//        professeur.setDateEffectGrade(Date.valueOf(dateRecrutement));
//        Long doti = 123456L;
//        Optional<Professeur> professeurOptional = Optional.of(professeur);
//
//        Mockito.when(professeurRepository.findById(doti)).thenReturn(professeurOptional);
//
//        HistoriquePassage historiquePassage = demmandeService.updateGradeProfesseur(doti);
//
//        Assertions.assertNull(historiquePassage);
//        Assertions.assertEquals(Grade.gradeC, professeur.getGrade());
//        Assertions.assertEquals(Echlon.echlonB, professeur.getEchlon());
//        Assertions.assertEquals(Post.PH, professeur.getPost());
//    }
//    @Test
//    public void updateGradeProfesseur_PES_GradeCtoGradeC(){
//        Professeur professeur = new Professeur();
//        professeur.setDoti(123456L);
//        LocalDate dateRecrutement = LocalDate.now().minus(6, ChronoUnit.YEARS); // Set recruitment date 2 years ago
//
//        professeur.setGrade(Grade.gradeC); // Example grade
//        professeur.setEchlon(Echlon.echlonB); // Example echlon
//        professeur.setPost(Post.PES);
//        professeur.setDateEffectGrade(Date.valueOf(dateRecrutement));
//        Long doti = 123456L;
//        Optional<Professeur> professeurOptional = Optional.of(professeur);
//
//        Mockito.when(professeurRepository.findById(doti)).thenReturn(professeurOptional);
//
//        HistoriquePassage historiquePassage = demmandeService.updateGradeProfesseur(doti);
//
//        Assertions.assertNull(historiquePassage);
//        Assertions.assertEquals(Grade.gradeC, professeur.getGrade());
//        Assertions.assertEquals(Echlon.echlonB, professeur.getEchlon());
//        Assertions.assertEquals(Post.PES, professeur.getPost());
//    }
//    @Test
//    public void updatePostProfesseur_PAtoPH(){
//        Professeur professeur = new Professeur();
//        professeur.setDoti(123456L);
//        LocalDate dateRecrutement = LocalDate.now().minus(5, ChronoUnit.YEARS); // Set recruitment date 5 years ago
//
//        professeur.setGrade(Grade.gradeC); // Example grade
//        professeur.setEchlon(Echlon.echlonB); // Example echlon
//        professeur.setPost(Post.PA);
//        professeur.setDateEffectPost(Date.valueOf(dateRecrutement));
//        Long doti = 123456L;
//        Optional<Professeur> professeurOptional = Optional.of(professeur);
//
//        Mockito.when(professeurRepository.findById(doti)).thenReturn(professeurOptional);
//        HistoriquePassage historiquePassage = demmandeService.updatePostProfesseur(doti);
//
//        Assertions.assertNotNull(historiquePassage);
//        Assertions.assertEquals(Echlon.echlonA, professeur.getEchlon());
//        Assertions.assertEquals(Grade.gradeC, professeur.getGrade());
//        Assertions.assertEquals(Post.PH, professeur.getPost());
//
//        Assertions.assertEquals(Echlon.echlonB, historiquePassage.getEchlon());
//        Assertions.assertEquals(Grade.gradeC, historiquePassage.getGrade());
//        Assertions.assertEquals(Post.PA, historiquePassage.getPost());
//        Assertions.assertEquals(sdf.format(new java.util.Date()), sdf.format(historiquePassage.getDateEffect()));
//
//    }
//    @Test
//    public void refuseUpdatePostProfesseur_PAtoPH(){
//        Professeur professeur = new Professeur();
//        professeur.setDoti(123456L);
//        LocalDate dateRecrutement = LocalDate.now().minus(3, ChronoUnit.YEARS); // Set recruitment date 5 years ago
//
//        professeur.setGrade(Grade.gradeC); // Example grade
//        professeur.setEchlon(Echlon.echlonB); // Example echlon
//        professeur.setPost(Post.PA);
//        professeur.setDateEffectPost(Date.valueOf(dateRecrutement));
//=======
//    public void refuseUpdatePostProfesseur_PAtoPH() {
//>>>>>>> e04312a9cf30bc91851fce6e64b3e5393b8945d5
//        Long doti = 123456L;
//        LocalDate threeYearsAgo = LocalDate.now().minus(3, ChronoUnit.YEARS);
//
//        Professeur professeur = createProfesseur(doti, Post.PA, Grade.gradeC, Echlon.echlonB, threeYearsAgo);
//        professeur.setDateEffectPost(Date.valueOf(threeYearsAgo));
//
//        Mockito.when(professeurRepository.findById(doti)).thenReturn(Optional.of(professeur));
//
//<<<<<<< HEAD
//        Mockito.when(professeurRepository.findById(doti)).thenReturn(professeurOptional);
//
//        HistoriquePassage historiquePassage = demmandeService.updatePostProfesseur(doti);
//
//        Assertions.assertNotNull(historiquePassage);
//        Assertions.assertEquals(Grade.gradeC, professeur.getGrade());
//        Assertions.assertEquals(Echlon.echlonA, professeur.getEchlon());
//        Assertions.assertEquals(Post.PES, professeur.getPost());
//
//        Assertions.assertEquals(Echlon.echlonB, historiquePassage.getEchlon());
//        Assertions.assertEquals(Grade.gradeC, historiquePassage.getGrade());
//        Assertions.assertEquals(Post.PH, historiquePassage.getPost());
//        Assertions.assertEquals(sdf.format(new java.util.Date()), sdf.format(historiquePassage.getDateEffect()));
//    }
//    @Test
//    public void refuseUpdatePostProfesseur_PHtoPES(){
//        Professeur professeur = new Professeur();
//        professeur.setDoti(123456L);
//        LocalDate dateRecrutement = LocalDate.now().minus(5, ChronoUnit.YEARS); // Set recruitment date 7 years ago
//
//        professeur.setGrade(Grade.gradeC); // Example grade
//        professeur.setEchlon(Echlon.echlonB); // Example echlon
//        professeur.setPost(Post.PH);
//        professeur.setDateEffectPost(Date.valueOf(dateRecrutement));
//        Long doti = 123456L;
//        Optional<Professeur> professeurOptional = Optional.of(professeur);
//
//        Mockito.when(professeurRepository.findById(doti)).thenReturn(professeurOptional);
//
//        Assertions.assertThrows(CustomException.BadRequestException.class, () -> {
//            demmandeService.updatePostProfesseur(doti);
//        });
//
//    }
//    @Test
//    public void updatePostProfesseur_PEStoPES(){
//        Professeur professeur = new Professeur();
//        professeur.setDoti(123456L);
//        LocalDate dateRecrutement = LocalDate.now().minus(6, ChronoUnit.YEARS); // Set recruitment date 2 years ago
//
//        professeur.setGrade(Grade.gradeC); // Example grade
//        professeur.setEchlon(Echlon.echlonB); // Example echlon
//        professeur.setPost(Post.PES);
//        professeur.setDateEffectPost(Date.valueOf(dateRecrutement));
//        Long doti = 123456L;
//        Optional<Professeur> professeurOptional = Optional.of(professeur);
//
//        Mockito.when(professeurRepository.findById(doti)).thenReturn(professeurOptional);
//
//        Assertions.assertThrows(CustomException.BadRequestException.class, () -> {
//            demmandeService.updatePostProfesseur(doti);
//        });
////        Assertions.assertNull(historiquePassage);
////        Assertions.assertEquals(Grade.gradeC, professeur.getGrade());
////        Assertions.assertEquals(Echlon.echlonB, professeur.getEchlon());
////        Assertions.assertEquals(Post.PES, professeur.getPost());
//    }
//
//   /* @Test
//    public void demmandeUpdateProfesseurPost() throws IOException {
//        Professeur professeur = new Professeur();
//        Long doti = 123456L;
//        professeur.setDoti(doti);
//
//        Optional<Professeur> professeurOptional = Optional.of(professeur);
//        MockMultipartFile file = new MockMultipartFile("file", "test.txt", "text/plain", "test data".getBytes());
//        Optional<MockMultipartFile> multipartFile = Optional.of(file);
//        Mockito.when(professeurRepository.findById(doti)).thenReturn(professeurOptional);
//        Demmande demmande = demmandeService.demmandeUpdateProfesseur(doti, multipartFile, TypeDemmande.updatePost, Optional.empty(), Optional.empty());
//
//        Assertions.assertNotNull(demmande);
//        Assertions.assertEquals(Status.EN_ATTENTE, demmande.getStatus());
//        Assertions.assertEquals(doti, demmande.getEmploye().getDoti());
//        Assertions.assertEquals(TypeDemmande.updatePost, demmande.getTypeDemmande());
//=======
//        Assertions.assertThrows(CustomException.BadRequestException.class, () -> demmandeService.updatePostProfesseur(doti));
//>>>>>>> e04312a9cf30bc91851fce6e64b3e5393b8945d5
//    }
//
//    @Test
//    public void accepterDemmandeUpdateProfesseurPost() {
//        Long demmandeId = 1L;
//        Long employeDoti = 123456L;
//        Employe employe = new Employe();
//        employe.setDoti(employeDoti);
//
//        Demmande demmande = createDemmande(demmandeId, TypeDemmande.updatePost, employe);
//
//        Mockito.when(demmandeRepository.findById(demmandeId)).thenReturn(Optional.of(demmande));
//
//        Demmande result = demmandeService.accepterDemmandeUpdateProfesseur(demmandeId);
//
//        Assertions.assertNotNull(result);
//        Assertions.assertEquals(Status.ACCEPTE, result.getStatus());
//    }
//
//    @Test
//    public void refuseDemmandeUpdateProfesseur() {
//        Long demmandeId = 1L;
//        Long employeDoti = 123456L;
//        Employe employe = new Employe();
//        employe.setDoti(employeDoti);
//
//        Demmande demmande = createDemmande(demmandeId, TypeDemmande.updatePost, employe);
//
//        Mockito.when(demmandeRepository.findById(demmandeId)).thenReturn(Optional.of(demmande));
//
//        String justification = "Not eligible for update.";
//        Demmande result = demmandeService.refuseDemmandeUpdateProfesseur(demmandeId, justification);
//
//        Assertions.assertNotNull(result);
//        Assertions.assertEquals(Status.REFUSE, result.getStatus());
//        Assertions.assertEquals(justification, result.getJustification());
//    }
//}
