package com.example.hr_management_fsts_backend.services.ServiceImpl;

import com.example.hr_management_fsts_backend.entities.Employe;
import com.example.hr_management_fsts_backend.entities.Fonctionnaire;
import com.example.hr_management_fsts_backend.entities.Professeur;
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
        return fonctionnaireRepository.findAll();
    }

    public Optional<Fonctionnaire> getFonctionnaireById(Long id) {
        return fonctionnaireRepository.findById(id);
    }

    public Fonctionnaire saveFonctionnaires(Fonctionnaire fonctionnaire){
        return fonctionnaireRepository.save(fonctionnaire);
    };
    public Optional<Fonctionnaire> updateFonctionnaires(Long id, Fonctionnaire fonctionnaire){
        Fonctionnaire fonctionnaire1 = fonctionnaireRepository.findById(id).orElseThrow();
        return Optional.of(fonctionnaireRepository.save(fonctionnaire1));
    };
    public void deleteFonctionnaires(Long id){
        fonctionnaireRepository.deleteById(id);
    };
}
