package com.example.hr_management_fsts_backend.services.ServiceImpl;

import com.example.hr_management_fsts_backend.entities.Employe;
import com.example.hr_management_fsts_backend.entities.HistoriquePassage;
import com.example.hr_management_fsts_backend.entities.Professeur;
import com.example.hr_management_fsts_backend.enums.Post;
import com.example.hr_management_fsts_backend.errors.CustomException;
import com.example.hr_management_fsts_backend.repositories.EmployeRepository;
import com.example.hr_management_fsts_backend.repositories.HistoriquePassageRepository;
import com.example.hr_management_fsts_backend.services.HistoriquePassageService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class HistoriquePassageServiceImpl implements HistoriquePassageService {
    private HistoriquePassageRepository historiquePassageRepository;
    private EmployeRepository employeRepository;

    @Override
    public List<HistoriquePassage> listHistoriquePassages() {
        return historiquePassageRepository.findAll();
    }

    @Override
    public List<HistoriquePassage> listHistoriquePassagesByDoti(Long doti) {
        Employe employe = employeRepository.findById(doti).orElseThrow(
                () -> new CustomException.NotFoundException("Employé non trouvé")
        );

        return historiquePassageRepository.findHistoriquePassageByEmploye(employe);
    }

    public Map<Post, List<Employe>> getProfessorsEligibleForPostUpdate(int year) {
        LocalDate startOfYear = LocalDate.of(year, 1, 1);
        LocalDate endOfYear = LocalDate.of(year, 12, 31);

        List<Employe> professors = employeRepository.findAll();

        return professors.stream()
                .filter(prof -> {
                    LocalDate dateEffectPost = convertToLocalDate(prof.getDateEffectPost()); // Use helper method
                    Post currentPost = prof.getPost();

                    if (currentPost == Post.PA) {
                        LocalDate eligibilityDate = dateEffectPost.plusYears(4);
                        return !eligibilityDate.isBefore(startOfYear) && !eligibilityDate.isAfter(endOfYear);
                    } else if (currentPost == Post.PH) {
                        LocalDate eligibilityDate = dateEffectPost.plusYears(6);
                        return !eligibilityDate.isBefore(startOfYear) && !eligibilityDate.isAfter(endOfYear);
                    }
                    return false;
                })
                .collect(Collectors.groupingBy(Employe::getPost));
    }

    public boolean isEligibleForNextPost(Professeur professor) {
        LocalDate currentDate = LocalDate.now();
        Post currentPost = professor.getPost();
        LocalDate dateEffectPost = convertToLocalDate(professor.getDateEffectPost());

        if (currentPost == Post.PA) {
            // Must spend at least 4 years in PA and pass an exam
            return dateEffectPost.plusYears(4).isBefore(currentDate); // Assume `isExamPassed` exists
        } else if (currentPost == Post.PH) {
            // Must spend at least 6 years in PH and pass an exam
            return dateEffectPost.plusYears(6).isBefore(currentDate);
        }
        return false; // PES is the final post, no further transition
    }
    private LocalDate convertToLocalDate(Date date) {
        return date.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
    }
}
