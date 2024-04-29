package com.example.hr_management_fsts_backend;

import com.example.hr_management_fsts_backend.entities.Fonctionnaire;
import com.example.hr_management_fsts_backend.entities.Professeur;
import com.example.hr_management_fsts_backend.enums.*;
import com.example.hr_management_fsts_backend.services.EmployeService;
import com.example.hr_management_fsts_backend.services.FonctionnaireService;
import com.example.hr_management_fsts_backend.services.ProfesseurService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.Date;

@SpringBootApplication
public class HrManagementFstsBackendApplication {

    public static void main(String[] args) {
        SpringApplication.run(HrManagementFstsBackendApplication.class, args);
    }

    @Bean
    public CommandLineRunner commandLineRunner(ProfesseurService professeurService, FonctionnaireService fonctionnaireService){
        return args -> {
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
            //professeurService.saveProfesseur(professeur);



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

            //fonctionnaireService.saveFonctionnaires(fonctionnaire);


        };
    }

}
