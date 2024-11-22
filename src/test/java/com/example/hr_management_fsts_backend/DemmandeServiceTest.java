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
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Date;
import java.util.Optional;

public class DemmandeServiceTest {
    @Mock
    private ProfesseurRepository professeurRepository;
    @Mock
    private DemmandeRepository demmandeRepository;

    @Mock
    private HistoriquePassageRepository historiquePassageRepository;

    @InjectMocks
    private DemmandeServiceImpl demmandeService;

    public DemmandeServiceTest() {
        MockitoAnnotations.openMocks(this);
    }
    private SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");

   /* @Test
    public void demmandeUpdateProfesseurPost() throws IOException {
        Professeur professeur = new Professeur();
        Long doti = 123456L;
        professeur.setDoti(doti);

        Optional<Professeur> professeurOptional = Optional.of(professeur);
        MockMultipartFile file = new MockMultipartFile("file", "test.txt", "text/plain", "test data".getBytes());
        Optional<MockMultipartFile> multipartFile = Optional.of(file);
        Mockito.when(professeurRepository.findById(doti)).thenReturn(professeurOptional);
        Demmande demmande = demmandeService.demmandeUpdateProfesseur(doti, multipartFile, TypeDemmande.updatePost, Optional.empty(), Optional.empty());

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
    }*/

 /*   @Test
    public void accepterDemmandeUpdateProfesseurPost(){
        Long doti = 123456L;
        Long dotiProf = 9999L;
        Employe employe = new Employe();
        employe.setDoti(dotiProf);
        Professeur professeur = new Professeur();
        professeur.setDoti(dotiProf);
        Optional<Professeur> professeurOptional = Optional.of(professeur);

        Demmande demmande = Demmande.builder().id(doti).typeDemmande(TypeDemmande.updatePost).employe(employe).build();
        Optional<Demmande> optionalDemmande = Optional.of(demmande);
        Mockito.when(demmandeRepository.findById(doti)).thenReturn(optionalDemmande);
        Mockito.when(professeurRepository.findById(dotiProf)).thenReturn(professeurOptional);
        String justification = "accepted";
        Demmande demmande1 = demmandeService.accepterDemmandeUpdateProfesseur(doti);

        Assertions.assertNotNull(demmande1);
        Assertions.assertEquals(Status.ACCEPTE, demmande1.getStatus());
        Assertions.assertEquals(justification, demmande1.getJustification());
    }*/
/*   @Test
    public void accepterDemmandeUpdateProfesseurGrade(){
        Long doti = 123456L;
        Long dotiProf = 9999L;
        Employe employe = new Employe();
        employe.setDoti(dotiProf);
        Professeur professeur = new Professeur();
        professeur.setDoti(dotiProf);
        professeur.setDateRecrutement(new Date());

        Optional<Professeur> professeurOptional = Optional.of(professeur);

        Demmande demmande = Demmande.builder().id(doti).typeDemmande(TypeDemmande.updatePost).employe(employe).build();
        Optional<Demmande> optionalDemmande = Optional.of(demmande);
        Mockito.when(demmandeRepository.findById(doti)).thenReturn(optionalDemmande);
        Mockito.when(professeurRepository.findById(dotiProf)).thenReturn(professeurOptional);

        String justification = "accepted";
        Demmande demmande1 = demmandeService.accepterDemmandeUpdateProfesseur(doti);

        Assertions.assertNotNull(demmande1);
        Assertions.assertEquals(Status.ACCEPTE, demmande1.getStatus());
        Assertions.assertEquals(justification, demmande1.getJustification());
    }

*/
  /*  @Test
    public void accepterDemmandeUpdateProfesseurNmbrsEnfts(){
        Long doti = 123456L;
        Long dotiProf = 9999L;
        Employe employe = new Employe();
        employe.setDoti(dotiProf);

        Demmande demmande = Demmande.builder().id(doti).typeDemmande(TypeDemmande.updatePost).employe(employe).nmbreEnfts(3).build();
        Optional<Demmande> optionalDemmande = Optional.of(demmande);
        Mockito.when(demmandeRepository.findById(doti)).thenReturn(optionalDemmande);
        String justification = "accepted";
        Demmande demmande1 = demmandeService.accepterDemmandeUpdateProfesseur(doti);

        Assertions.assertNotNull(demmande1);
        Assertions.assertEquals(Status.ACCEPTE, demmande1.getStatus());
        Assertions.assertEquals(justification, demmande1.getJustification());

      //  Professeur professeur = professeurRepository.findById(do)
    }
*/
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
        Demmande demmande1 = demmandeService.refuseDemmandeUpdateProfesseur(doti, justification);

        Assertions.assertNotNull(demmande1);
        Assertions.assertEquals(Status.REFUSE, demmande1.getStatus());
        Assertions.assertEquals(justification, demmande1.getJustification());
    }
}
