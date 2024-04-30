package com.example.hr_management_fsts_backend.services.ServiceImpl;

import com.example.hr_management_fsts_backend.entities.Demmande;
import com.example.hr_management_fsts_backend.entities.Employe;
import com.example.hr_management_fsts_backend.entities.HistoriquePassage;
import com.example.hr_management_fsts_backend.entities.Professeur;
import com.example.hr_management_fsts_backend.enums.Echlon;
import com.example.hr_management_fsts_backend.enums.Grade;
import com.example.hr_management_fsts_backend.enums.Post;
import com.example.hr_management_fsts_backend.enums.Status;
import com.example.hr_management_fsts_backend.repositories.EmployeRepository;
import com.example.hr_management_fsts_backend.repositories.ProfesseurRepository;
import com.example.hr_management_fsts_backend.services.ProfesseurService;
import com.example.hr_management_fsts_backend.utils.ImageUtils;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import javax.swing.text.html.Option;
import java.io.IOException;
import java.util.Date;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class ProfesseurServiceImpl implements ProfesseurService {
    private ProfesseurRepository professeurRepository;


    @Override
    public List<Professeur> getAllProfesseurs() {
        List<Professeur> professeurList = professeurRepository.findAll();
        professeurList = professeurList.stream().map(professeur -> {
            professeur.setPhotoProfile(ImageUtils.decompressImage(professeur.getPhotoProfile()));
            return professeur;
        }).collect(Collectors.toList());

        return professeurList;
    }

    public Optional<Professeur> getProfesseurById(Long id) {
        Professeur professeur = professeurRepository.findById(id).orElseThrow();
        professeur.setPhotoProfile(ImageUtils.decompressImage(professeur.getPhotoProfile()));
        return professeurRepository.findById(id);
    }

    @Override
    public Optional<Professeur> saveProfesseur(Professeur professeur, MultipartFile photoPofile) throws IOException{
        professeur.setPhotoProfile(ImageUtils.compressImage(photoPofile.getBytes()));
        professeur.setDateEffectEchlon(professeur.getDateRecrutement());
        professeur.setDateEffectGrade(professeur.getDateRecrutement());
        professeur.setDateEffectPost(professeur.getDateRecrutement());
        Professeur professeur1 = professeurRepository.save(professeur);
        return Optional.of(professeur1);
    }

    @Override
    public void deleteProfesseur(Long id) {
        professeurRepository.deleteById(id);
    }
}
