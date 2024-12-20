package com.example.hr_management_fsts_backend;


import com.example.hr_management_fsts_backend.DTOs.EmployeSituationDto;
import com.example.hr_management_fsts_backend.entities.Employe;
import com.example.hr_management_fsts_backend.enums.Echlon;
import com.example.hr_management_fsts_backend.enums.Grade;
import com.example.hr_management_fsts_backend.enums.Post;
import com.example.hr_management_fsts_backend.services.EmployeService;
import com.example.hr_management_fsts_backend.services.ServiceImpl.EmployeServiceImpl;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.Date;

public class GetEmployeSituationTest {

    @Test
        public void testConvertToSituationDtoByYear() {
            // Given
        Employe employe = new Employe();
        employe.setDoti(12345L);
        employe.setNom("Doe");
        employe.setPrenom("John");
        employe.setPost(Post.PES);
        employe.setDateEffectPost(new Date());
        employe.setGrade(Grade.gradeD);
        employe.setDateEffectGrade(new Date());
        employe.setEchlon(Echlon.echlonE);
        employe.setDateEffectEchlon(new Date());

        int year = 2026;

        // When
        EmployeSituationDto result = EmployeServiceImpl.convertToSituationDtoByYear(employe, year);

        // Then
        System.out.println(result);
        assertNotNull(result);
        assertEquals(12345L, result.getDoti());
        assertEquals("Doe", result.getNom());
        assertEquals("John", result.getPrenom());
        assertEquals(Post.PA, result.getPost());
        assertEquals(Grade.gradeA, result.getGrade());
        assertEquals(Echlon.echlonC, result.getEchlon());
        assertEquals(Echlon.echlonD, result.getProposedEchlon());
        assertEquals(true, result.getIsEligibleForNextPost());
        // Add more assertions as needed
    }
}
