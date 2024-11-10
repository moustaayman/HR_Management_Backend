package com.example.hr_management_fsts_backend.services.ServiceImpl;

import com.example.hr_management_fsts_backend.DTOs.EmployeDto;
import com.example.hr_management_fsts_backend.DTOs.EmployeFullDto;
import com.example.hr_management_fsts_backend.entities.Employe;
import com.example.hr_management_fsts_backend.errors.CustomException;
import com.example.hr_management_fsts_backend.repositories.EmployeRepository;
import com.example.hr_management_fsts_backend.services.EmployeService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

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
