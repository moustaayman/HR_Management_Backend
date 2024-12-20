package com.example.hr_management_fsts_backend.services.ServiceImpl;

import com.example.hr_management_fsts_backend.DTOs.EmployeDto;
import com.example.hr_management_fsts_backend.DTOs.EmployeFullDto;
import com.example.hr_management_fsts_backend.DTOs.EmployeSituationDto;
import com.example.hr_management_fsts_backend.entities.Employe;
import com.example.hr_management_fsts_backend.enums.Echlon;
import com.example.hr_management_fsts_backend.enums.Grade;
import com.example.hr_management_fsts_backend.enums.Post;
import com.example.hr_management_fsts_backend.errors.CustomException;
import com.example.hr_management_fsts_backend.repositories.EmployeRepository;
import com.example.hr_management_fsts_backend.services.EmployeService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.*;
import java.util.stream.Collectors;

import static com.example.hr_management_fsts_backend.enums.Echlon.*;
import static com.example.hr_management_fsts_backend.enums.Grade.*;

@Service
@AllArgsConstructor
public class EmployeServiceImpl implements EmployeService {

    private EmployeRepository employeRepository;

    @Override
    public List<Employe> getAllEmployes() {
        List<Employe> employes = employeRepository.findAll();
        if (employes.isEmpty()) {
            throw new CustomException.NotFoundException("Aucun employé trouvé");
        }
        return employes;
    }

    @Override
    public Employe getEmployeById(Long id) {
        return employeRepository.findById(id)
                .orElseThrow(() -> new CustomException.NotFoundException("Employé non trouvé"));
    }

    @Override
    public Employe getEmployeByEmail(String email) {
        return employeRepository.findByEmail(email)
                .orElseThrow(() -> new CustomException.NotFoundException("Employé non trouvé"));
    }

    @Override
    public Employe updateEmail(Long doti, String newEmail) {
        return null;
    }

    @Override
    public Employe updatePhoneNumber(Long doti, String newPhoneNumber) {
        Employe employe = employeRepository.findById(doti)
                .orElseThrow(() -> new CustomException.NotFoundException("Employé non trouvé"));

        employe.setPhoneNumber(newPhoneNumber);
        employeRepository.save(employe);
        return employe;
    }

    public List<EmployeDto> getAllEmployesAsDto() {
        try {
            List<Employe> employes = getAllEmployes();
            return employes.stream()
                    .map(this::convertToDto)
                    .collect(Collectors.toList());
        } catch (Exception ex) {
            throw new CustomException.BadRequestException("Échec de la récupération des données des employés");
        }
    }

    private EmployeDto convertToDto(Employe employe) {
        return new EmployeDto(
                employe.getDoti(),
                employe.getEmail(),
                employe.getNom(),
                employe.getPrenom()
        );
    }
    public List<EmployeFullDto> getAllEmployesAsFullDto() {
        List<Employe> employes = getAllEmployes();
        return employes.stream()
                .map(this::convertToFullDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<EmployeSituationDto> getEmployeSituations() {
        List<Employe> employes = getAllEmployes();
        return employes.stream()
                .map(this::convertToSituationDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<EmployeSituationDto> getEmployeSituationsByYear(int year) {
        List<Employe> employes = getAllEmployes();
        List<EmployeSituationDto> employeSituationDtos = new ArrayList<>();
        for(Employe employe : employes) {
            System.out.println(employe.getPost());
            employeSituationDtos.add(convertToSituationDtoByYear(employe, year));
        }
        return employeSituationDtos;
/*        return employes.stream()
                .map(employe -> )
                .collect(Collectors.toList());*/
    }

    public EmployeSituationDto convertToSituationDto(Employe employe) {
        return EmployeSituationDto.builder()
                .doti(employe.getDoti())
                .nom(employe.getNom())
                .prenom(employe.getPrenom())
                .post(employe.getPost())
                .dateEffectPost(employe.getDateEffectPost())
                .grade(employe.getGrade())
                .dateEffectGrade(employe.getDateEffectGrade())
                .echlon(employe.getEchlon())
                .dateEffectEchlon(employe.getDateEffectEchlon())
                .ProposedEchlon(
                        calculateProposedEchelon(employe.getEchlon(), employe.getGrade(), employe.getPost(), employe.getDateEffectGrade())
                )
                .ProposedDateEffectEchelon(
//                        after 2 years from the date of the last echelon
                        new Date(employe.getDateEffectEchlon().getTime() + 2L * 365 * 24 * 60 * 60 * 1000)
                )
                .isEligibleForNextPost(
                        isEligibleForNextPost(employe)
                )
                .ProposedGrade(
                        employe.getGrade()
                )
                .build();
    }
    public boolean isEligibleForNextPost(Employe employe) {
        LocalDate currentDate = LocalDate.now();
        Post currentPost = employe.getPost();
//        to update
        int yearGap = currentDate.getYear() -  employe.getDateEffectPost().toInstant().atZone(ZoneId.systemDefault()).getYear();
        if (currentPost == Post.PA) {
            // Must spend at least 4 years in PA
            return yearGap >= 4;
        } else if (currentPost == Post.PH) {
            // Must spend at least 6 years in
            return yearGap >= 6;
        }
        return false; // PES is the final post, no further transition
    }
    public static EmployeSituationDto convertToSituationDtoByYear(Employe employe, int year) {
        int yearGap = year - employe.getDateEffectPost().toInstant().atZone(ZoneId.systemDefault()).getYear();
        int echelonGap = yearGap / 2;
        Map<Post, Map<Grade, Integer>> maxEchelonsPerPost = Map.of(
                Post.PA, Map.of(Grade.gradeA, 4, Grade.gradeB, 4, Grade.gradeC, 4, Grade.gradeD, 4),
                Post.PH, Map.of(Grade.gradeA, 4, Grade.gradeB, 4, Grade.gradeC, 5),
                Post.PES, Map.of(Grade.gradeA, 4, Grade.gradeB, 4, Grade.gradeC, 4, Grade.gradeD, 5)
        );

        Grade currentGrade = employe.getGrade();
        Echlon currentEchlon = employe.getEchlon();
        Post currentPost = employe.getPost();
        while (echelonGap > 0) {
            int maxEchelons = maxEchelonsPerPost.get(currentPost).get(currentGrade);
            int remainingEchelons = maxEchelons - currentEchlon.ordinal() - 1;

            if (echelonGap > remainingEchelons) {
                echelonGap -= remainingEchelons + 1;
                currentEchlon = Echlon.values()[0];
                if (currentGrade.ordinal() + 1 < maxEchelonsPerPost.get(currentPost).size()) {
                    currentGrade = Grade.values()[currentGrade.ordinal() + 1];
                } else {
                    // No more grades to promote to, keep the current grade and echelon
                    currentEchlon = Echlon.values()[maxEchelons - 1];
                    break;
                }
            } else {
                currentEchlon = Echlon.values()[currentEchlon.ordinal() + echelonGap];
                echelonGap = 0;
            }
        }


        Date proposedDateEffectEchelon = new Date(year - 1900, 0, 1);
        Date dateEffectEchelon = new Date(year - 1900, 0, 1);
//        Echlon proposedEchlon =calculateProposedEchelon(currentEchlon, currentGrade, currentPost, employe.getDateEffectGrade());

        return EmployeSituationDto.builder()
                .doti(employe.getDoti())
                .nom(employe.getNom())
                .prenom(employe.getPrenom())
                .post(employe.getPost())
                .dateEffectPost(employe.getDateEffectPost())
                .grade(employe.getGrade())
                .dateEffectGrade(employe.getGrade() == currentGrade ? employe.getDateEffectGrade() : new Date(year - 1900, 0, 1))
                .echlon(employe.getEchlon())
                .dateEffectEchlon(employe.getDateEffectEchlon())
                .ProposedEchlon(
                        currentEchlon
                )
                .ProposedDateEffectEchelon(
                        proposedDateEffectEchelon
                )
                .isEligibleForNextPost(
                        isEligibleForNextPostByYear(employe, year)
                )
                .ProposedGrade(currentGrade)
                .build();
    }
    public static boolean isEligibleForNextPostByYear(Employe employe, int year) {
//        int yearGap = year - LocalDate.now().getYear();
        int yearGap = year - employe.getDateEffectPost().toInstant().atZone(ZoneId.systemDefault()).getYear();

        Post currentPost = employe.getPost();

        if (currentPost == Post.PA) {
            // Must spend at least 4 years in PA
            return yearGap >= 4;
        } else if (currentPost == Post.PH) {
            // Must spend at least 6 years in PH
            return yearGap >= 6;
        }
        return false; // PES is the final post, no further transition
    }
    private static Echlon calculateProposedEchelon(Echlon echlon, Grade grade, Post post, Date dateEffectGrade) {
//        Echlon echlon = employe.getEchlon();
//        Date dateEffectGrade = employe.getDateEffectGrade();
        switch (echlon) {
            case echlonA:
                return echlonB;
            case echlonB:
                return echlonC;
            case echlonC:
                return echlonD;
            case echlonD:
                return ((post == Post.PH  && grade==gradeC)
                        || (post== Post.PES && grade==gradeD))
                        ? echlonE : echlonD;
            default:
                return echlon;
        }
//        Map<Post, Map<Grade, Integer>> maxEchelonsPerPost = Map.of(
//                Post.PA, Map.of(Grade.gradeA, 4, Grade.gradeB, 4, Grade.gradeC, 4, Grade.gradeD, 4),
//                Post.PH, Map.of(Grade.gradeA, 4, Grade.gradeB, 4, Grade.gradeC, 5),
//                Post.PES, Map.of(Grade.gradeA, 4, Grade.gradeB, 4, Grade.gradeC, 4, Grade.gradeD, 5)
//        );
    }







    public EmployeFullDto convertToFullDto(Employe employe) {
        return new EmployeFullDto(
                employe.getDoti(),
                employe.getPhotoProfile(),
                employe.getNom(),
                employe.getPrenom(),
                employe.getPassword(),
                employe.getDateNaissance(),
                employe.getLieuNaissance(),
                employe.getCin(),
                employe.getDateRecrutement(),
                employe.getExerFst(),
                employe.getIndice(),
                employe.getPost(),
                employe.getDateEffectPost(),
                employe.getEtatCivil(),
                employe.getGrade(),
                employe.getDateEffectGrade(),
                employe.getEchlon(),
                employe.getDateEffectEchlon(),
                employe.getSexe(),
                employe.getNombreEnfants(),
                employe.getEmail(),
                employe.getPhoneNumber(),
                employe.getRole(),

                employe.getHistoriquePassageCollection() // Vous pouvez également filtrer cette collection si nécessaire
        );
    }
}
