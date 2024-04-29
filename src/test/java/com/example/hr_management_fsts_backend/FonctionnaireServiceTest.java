package com.example.hr_management_fsts_backend;

import com.example.hr_management_fsts_backend.entities.Fonctionnaire;
import com.example.hr_management_fsts_backend.enums.*;
import com.example.hr_management_fsts_backend.repositories.FonctionnaireRepository;
import com.example.hr_management_fsts_backend.services.ServiceImpl.FonctionnaireServiceImpl;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Optional;

public class FonctionnaireServiceTest {
    @Mock
    private FonctionnaireRepository fonctionnaireRepository;

    @InjectMocks
    private FonctionnaireServiceImpl fonctionnaireService;

    public FonctionnaireServiceTest() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testGetAllFonctionnaires() {
        // Arrange
        List<Fonctionnaire> fonctionnaires = new ArrayList<>();
        // Add some sample fonctionnaires to the list
        Fonctionnaire fonctionnaire = new Fonctionnaire();
        fonctionnaire.setDoti(123456L); // Example doti
        fonctionnaire.setNom("Smith");
        fonctionnaire.setPrenom("Jane");
        fonctionnaire.setDateNaissance(new Date()); // Example date of birth
        fonctionnaire.setLieuNaissance("Los Angeles");
        fonctionnaire.setCin("XYZ987654"); // Example CIN
        fonctionnaire.setDateRecrutement(new Date()); // Example recruitment date
        fonctionnaire.setGrade(Grade.gradeB); // Example grade
        fonctionnaire.setDateEffect(new Date()); // Example effective date
        fonctionnaire.setExerFst(true); // Example employment status
        fonctionnaire.setIndice(2000L); // Example index
        fonctionnaire.setEchlon(Echlon.echlonB); // Example echlon
        fonctionnaire.setSexe(Sexe.Femme); // Example gender
        fonctionnaire.setNombreEnfants(1); // Example number of children
        fonctionnaire.setPhoneNumber("0987654321"); // Example phone number
        fonctionnaire.setService(Service.serviceA);
        fonctionnaire.setFonction(Fonction.fonctionA);

        fonctionnaires.add(fonctionnaire);
        // Mock the behavior of fonctionnaireRepository.findAll() to return the sample list
        Mockito.when(fonctionnaireRepository.findAll()).thenReturn(fonctionnaires);

        // Act
        List<Fonctionnaire> result = fonctionnaireService.getAllFonctionnaires();

        // Assert
        Assertions.assertEquals(fonctionnaires, result);
        //verify(fonctionnaireRepository, times(1)).findAll();
    }

    @Test
    void testGetFonctionnaireById() {
        // Arrange
        Long id = 1L;
        Fonctionnaire fonctionnaire = new Fonctionnaire();
        fonctionnaire.setDoti(id);
        // Mock the behavior of fonctionnaireRepository.findById() to return the sample fonctionnaire
        Mockito.when(fonctionnaireRepository.findById(id)).thenReturn(Optional.of(fonctionnaire));

        // Act
        Optional<Fonctionnaire> result = fonctionnaireService.getFonctionnaireById(id);

        // Assert
        Assertions.assertTrue(result.isPresent());
        Assertions.assertEquals(fonctionnaire, result.get());
        //verify(fonctionnaireRepository, times(1)).findById(id);
    }

    @Test
    void testSaveFonctionnaire() {
        // Arrange
        Fonctionnaire fonctionnaire = new Fonctionnaire();
        fonctionnaire.setDoti(1L);
        // Mock the behavior of fonctionnaireRepository.save() to return the saved fonctionnaire
        Mockito.when(fonctionnaireRepository.save(fonctionnaire)).thenReturn(fonctionnaire);

        // Act
        Fonctionnaire result = fonctionnaireService.saveFonctionnaires(fonctionnaire);

        // Assert
        Assertions.assertEquals(fonctionnaire, result);
        Mockito.verify(fonctionnaireRepository, Mockito.times(1)).save(fonctionnaire);
    }



    @Test
    void testDeleteFonctionnaire() {
        // Arrange
        Long id = 1L;

        // Act
        fonctionnaireService.deleteFonctionnaires(id);

        // Assert
        Mockito.verify(fonctionnaireRepository, Mockito.times(1)).deleteById(id);
    }
}
