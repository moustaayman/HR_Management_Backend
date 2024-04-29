package com.example.hr_management_fsts_backend;

import com.example.hr_management_fsts_backend.entities.Professeur;
import com.example.hr_management_fsts_backend.enums.*;
import com.example.hr_management_fsts_backend.repositories.ProfesseurRepository;
import com.example.hr_management_fsts_backend.services.ServiceImpl.ProfesseurServiceImpl;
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

public class ProfesseurServiceTest {
    @Mock
    private ProfesseurRepository professeurRepository;

    @InjectMocks
    private ProfesseurServiceImpl professeurService;

    public ProfesseurServiceTest() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testGetAllProfesseur() {
        // Arrange
        List<Professeur> professeurs = new ArrayList<>();
        // Add some sample fonctionnaires to the list
        Professeur professeur = new Professeur();
        professeur.setDoti(123456L); // Example doti
        professeur.setNom("Doe");
        professeur.setPrenom("John");
        professeur.setDateNaissance(new Date()); // Example date of birth
        professeur.setLieuNaissance("New York");
        professeur.setCin("ABC123456"); // Example CIN
        professeur.setDateRecrutement(new Date()); // Example recruitment date
        professeur.setGrade(Grade.gradeA); // Example grade
        professeur.setDateEffect(new Date()); // Example effective date
        professeur.setExerFst(true); // Example employment status
        professeur.setIndice(1000L); // Example index
        professeur.setEchlon(Echlon.echlonA); // Example echlon
        professeur.setSexe(Sexe.Homme); // Example gender
        professeur.setNombreEnfants(2); // Example number of children
        professeur.setPhoneNumber("1234567890");
        professeur.setDepartement(Departement.departementA);
        professeur.setSpecialite(Specialite.specialiteA);
        professeurs.add(professeur);
        // Mock the behavior of fonctionnaireRepository.findAll() to return the sample list
        Mockito.when(professeurRepository.findAll()).thenReturn(professeurs);

        // Act
        List<Professeur> result = professeurService.getAllProfesseurs();

        // Assert
        Assertions.assertEquals(professeurs, result);
        //Mockito.verify(professeurRepository, times(1)).findAll();
    }

    @Test
    void testGetFonctionnaireById() {
        // Arrange
        Long id = 1L;
        Professeur professeur = new Professeur();
        professeur.setDoti(id);
        // Mock the behavior of fonctionnaireRepository.findById() to return the sample fonctionnaire
        Mockito.when(professeurRepository.findById(id)).thenReturn(Optional.of(professeur));

        // Act
        Optional<Professeur> result = professeurService.getProfesseurById(id);

        // Assert
        Assertions.assertTrue(result.isPresent());
        Assertions.assertEquals(professeur, result.get());
    }

    @Test
    void testSaveProfesseur() {
        // Arrange
        Professeur professeur = new Professeur();
        professeur.setDoti(1L);
        // Mock the behavior of professeurRepository.save() to return the saved professeur
        Mockito.when(professeurRepository.save(professeur)).thenReturn(professeur);

        // Act
        //Optional<Professeur> result = professeurService.saveProfesseur(professeur);

        // Assert
        //Assertions.assertEquals(Optional.of(professeur), result);
        //verify(professeurRepository, times(1)).save(professeur);
    }



    @Test
    void testDeleteProfesseur() {
        // Arrange
        Long id = 1L;

        // Act
        professeurService.deleteProfesseur(id);

        // Assert
        Mockito.verify(professeurRepository, Mockito.times(1)).deleteById(id);
    }
}
