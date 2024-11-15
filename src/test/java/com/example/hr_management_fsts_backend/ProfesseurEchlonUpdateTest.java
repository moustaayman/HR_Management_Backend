package com.example.hr_management_fsts_backend;


import com.example.hr_management_fsts_backend.entities.HistoriquePassage;
import com.example.hr_management_fsts_backend.entities.Professeur;
import com.example.hr_management_fsts_backend.enums.Echlon;
import com.example.hr_management_fsts_backend.enums.Grade;
import com.example.hr_management_fsts_backend.enums.Post;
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

import java.util.Calendar;
import java.util.Date;
import java.util.Optional;

public class ProfesseurEchlonUpdateTest {
    @Mock
    private DemmandeRepository demmandeRepository;
    @Mock
    private ProfesseurRepository professeurRepository;
    @Mock
    private HistoriquePassageRepository historiquePassageRepository;
    @InjectMocks
    private DemmandeServiceImpl demmandeService;
    public ProfesseurEchlonUpdateTest() {
        MockitoAnnotations.openMocks(this);
    }


    @Test
    public void testUpdateEchlonProfesseur_PromotionToNextEchelon() {
        Long doti = 1L;
        Professeur professeur = createProfesseur(doti, Post.PA, Grade.gradeA, Echlon.echlonA, getDateYearsAgo(2));

        Mockito.when(professeurRepository.findById(doti)).thenReturn(Optional.of(professeur));

        HistoriquePassage historiquePassage = demmandeService.updateEchlonProfesseur(doti);

        Assertions.assertEquals(Echlon.echlonB, professeur.getEchlon());
        Assertions.assertEquals(Grade.gradeA, professeur.getGrade());
        Mockito.verify(professeurRepository).save(professeur);
    }

    @Test
    public void testUpdateEchlonProfesseur_PromotionToNextGrade() {
        Long doti = 1L;
        Professeur professeur = createProfesseur(doti, Post.PA, Grade.gradeA, Echlon.echlonD, getDateYearsAgo(2));

        Mockito.when(professeurRepository.findById(doti)).thenReturn(Optional.of(professeur));

        HistoriquePassage historiquePassage = demmandeService.updateEchlonProfesseur(doti);

        Assertions.assertEquals(Echlon.echlonA, professeur.getEchlon());
        Assertions.assertEquals(Grade.gradeB, professeur.getGrade());
        Mockito.verify(professeurRepository).save(professeur);
      //  Mockito.verify(historiquePassageRepository).save(any(HistoriquePassage.class));
    }

    @Test
    public void testUpdateEchlonProfesseur_NoPromotionBeforeTwoYears() {
        Long doti = 1L;
        Professeur professeur = createProfesseur(doti, Post.PA, Grade.gradeA, Echlon.echlonA, getDateYearsAgo(1));

        Mockito.when(professeurRepository.findById(doti)).thenReturn(Optional.of(professeur));

        Exception exception = Assertions.assertThrows(CustomException.BadRequestException.class, () -> {
            demmandeService.updateEchlonProfesseur(doti);
        });

        Assertions.assertEquals("Le professeur n'a pas encore complété 2 ans à l'échelon actuel.", exception.getMessage());
    }

    @Test
    public void testUpdateEchlonProfesseur_AlreadyAtFinalEchelonAndGrade() {
        Long doti = 1L;
        Professeur professeur = createProfesseur(doti, Post.PA, Grade.gradeD, Echlon.echlonD, getDateYearsAgo(2));

        Mockito.when(professeurRepository.findById(doti)).thenReturn(Optional.of(professeur));

        Exception exception = Assertions.assertThrows(CustomException.BadRequestException.class, () -> {
            demmandeService.updateEchlonProfesseur(doti);
        });

        Assertions.assertEquals("Le professeur est déjà au dernier échelon et grade pour ce post.", exception.getMessage());
    }

    // Helper methods
    private Professeur createProfesseur(Long doti, Post post, Grade grade, Echlon echlon, Date dateEffectEchlon) {
        Professeur professeur = new Professeur();
        professeur.setDoti(doti);
        professeur.setPost(post);
        professeur.setGrade(grade);
        professeur.setEchlon(echlon);
        professeur.setDateEffectEchlon(dateEffectEchlon);
        return professeur;
    }

    private Date getDateYearsAgo(int years) {
        Calendar cal = Calendar.getInstance();
        cal.add(Calendar.YEAR, -years);
        return cal.getTime();
    }
}
