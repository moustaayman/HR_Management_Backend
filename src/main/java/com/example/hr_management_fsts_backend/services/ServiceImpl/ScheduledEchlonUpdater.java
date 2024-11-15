package com.example.hr_management_fsts_backend.services.ServiceImpl;

import com.example.hr_management_fsts_backend.entities.Professeur;
import com.example.hr_management_fsts_backend.services.DemmandeService;
import com.example.hr_management_fsts_backend.services.ProfesseurService;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ScheduledEchlonUpdater {

    private final ProfesseurService professeurService;
    private final DemmandeService demmandeService;
    public ScheduledEchlonUpdater(ProfesseurService professeurService, DemmandeService demmandeService) {
        this.professeurService = professeurService;
        this.demmandeService = demmandeService;
    }

    @Scheduled(cron = "0 0 0 * * ?") // Executes every day at midnight
    public void executeDailyEchlonUpdate() {
        // Retrieve all professors from the repository
        List<Professeur> professeurs = professeurService.getAllProfesseurs();

        for (Professeur professeur : professeurs) {
            try {
                // Call the updateEchlonProfesseur method for each professor
                demmandeService.updateEchlonProfesseur(professeur.getDoti());
            } catch (Exception e) {
                // Log exceptions and continue with the next professor
                System.err.println("Failed to update echelon for Professeur ID: " + professeur.getDoti());
                e.printStackTrace();
            }
        }

        System.out.println("Daily echelon update completed.");
    }
}
