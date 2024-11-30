package com.example.hr_management_fsts_backend;

import com.example.hr_management_fsts_backend.entities.Employe;
import com.example.hr_management_fsts_backend.entities.Professeur;
import com.example.hr_management_fsts_backend.enums.*;
import com.example.hr_management_fsts_backend.repositories.EmployeRepository;
import com.example.hr_management_fsts_backend.repositories.HistoriquePassageRepository;
import com.example.hr_management_fsts_backend.repositories.ProfesseurRepository;
import com.example.hr_management_fsts_backend.services.ServiceImpl.HistoriquePassageServiceImpl;
import com.example.hr_management_fsts_backend.services.ServiceImpl.ProfesseurServiceImpl;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.*;

public class ProfesseurServiceTest {
    @Mock
    private EmployeRepository employeRepository;
    @Mock
    private HistoriquePassageRepository historiquePassageRepository;

    @InjectMocks
    private HistoriquePassageServiceImpl historiquePassageService;
    @InjectMocks
    private ProfesseurServiceImpl professeurService;

    public ProfesseurServiceTest() {
        MockitoAnnotations.openMocks(this);
    }


    @Test
    public void testGetProfessorsEligibleForPostUpdate() {
        int year = 2025;

        // Mock data: Professors eligible for PA to PH and PH to PES
        Employe prof1 = createProfesseur(1L, Post.PA, Grade.gradeA, Echlon.echlonA,
                LocalDate.of(2021, 1, 1)); // Eligible for PA -> PH in 2025

        Employe prof2 = createProfesseur(2L, Post.PH, Grade.gradeB, Echlon.echlonB,
                LocalDate.of(2019, 1, 1)); // Eligible for PH -> PES in 2025

        // Mock data: Professors not eligible
        Employe prof3 = createProfesseur(3L, Post.PA, Grade.gradeA, Echlon.echlonA,
                LocalDate.of(2022, 1, 1)); // Insufficient years for PA -> PH


        // Mock professors repository
        List<Employe> mockProfessors = List.of(prof1, prof2, prof3);
        Mockito.when(employeRepository.findAll()).thenReturn(mockProfessors);

        // Call the service
        Map<Post, List<Employe>> result = historiquePassageService.getProfessorsEligibleForPostUpdate(year);

        // Assertions
        Assertions.assertNotNull(result);
        Assertions.assertEquals(2, result.size()); // Only PA and PH posts should have eligible professors

        // Verify eligibility for PA
        Assertions.assertTrue(result.containsKey(Post.PA));
        Assertions.assertEquals(1, result.get(Post.PA).size());
        Assertions.assertEquals(prof1.getDoti(), result.get(Post.PA).get(0).getDoti());

        // Verify eligibility for PH
        Assertions.assertTrue(result.containsKey(Post.PH));
        Assertions.assertEquals(1, result.get(Post.PH).size());
        Assertions.assertEquals(prof2.getDoti(), result.get(Post.PH).get(0).getDoti());
    }
    private Employe createProfesseur(Long doti, Post post, Grade grade, Echlon echlon, LocalDate dateEffectPost) {
        Employe professeur = new Professeur();
        professeur.setDoti(doti);
        professeur.setPost(post);
        professeur.setGrade(grade);
        professeur.setEchlon(echlon);
        professeur.setDateEffectPost(convertToDate(dateEffectPost));
        return professeur;
    }

    private Date convertToDate(LocalDate localDate) {
        return java.util.Date.from(localDate.atStartOfDay(ZoneId.systemDefault()).toInstant());
    }
}
