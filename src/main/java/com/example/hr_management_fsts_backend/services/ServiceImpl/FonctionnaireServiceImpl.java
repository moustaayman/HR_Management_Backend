package com.example.hr_management_fsts_backend.services.ServiceImpl;

import com.example.hr_management_fsts_backend.entities.Employe;
import com.example.hr_management_fsts_backend.entities.Fonctionnaire;
import com.example.hr_management_fsts_backend.entities.Professeur;
import com.example.hr_management_fsts_backend.errors.CustomException;
import com.example.hr_management_fsts_backend.repositories.EmployeRepository;
import com.example.hr_management_fsts_backend.repositories.FonctionnaireRepository;
import com.example.hr_management_fsts_backend.services.FonctionnaireService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class FonctionnaireServiceImpl implements FonctionnaireService {
    private FonctionnaireRepository fonctionnaireRepository;

    public List<Fonctionnaire> getAllFonctionnaires() {
        List<Fonctionnaire> fonctionnaires = fonctionnaireRepository.findAll();

        if (fonctionnaires.isEmpty()) {
            throw new CustomException.NotFoundException("Aucun fonctionnaire trouvé");
        }

        return fonctionnaires;
    }

    public Fonctionnaire getFonctionnaireById(Long id) {
        return fonctionnaireRepository.findById(id)
                .orElseThrow(() -> new CustomException.NotFoundException("Fonctionnaire non trouvé"));
    }

    public Fonctionnaire saveFonctionnaires(Fonctionnaire fonctionnaire){
        if (fonctionnaire == null) {
            throw new CustomException.BadRequestException("Aucun fonctionnaire n'est présent avec les données entrées");
        }
        return fonctionnaireRepository.save(fonctionnaire);
    };
    public void deleteFonctionnaires(Long id){
        if (!fonctionnaireRepository.existsById(id)) {
            throw new CustomException.NotFoundException("Fonctionnaire non trouvé");
        }
        fonctionnaireRepository.deleteById(id);
    };
}
