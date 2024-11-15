package com.example.hr_management_fsts_backend.services.ServiceImpl;

import com.example.hr_management_fsts_backend.entities.Employe;
import com.example.hr_management_fsts_backend.entities.HistoriquePassage;
import com.example.hr_management_fsts_backend.errors.CustomException;
import com.example.hr_management_fsts_backend.repositories.EmployeRepository;
import com.example.hr_management_fsts_backend.repositories.HistoriquePassageRepository;
import com.example.hr_management_fsts_backend.services.HistoriquePassageService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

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
}
