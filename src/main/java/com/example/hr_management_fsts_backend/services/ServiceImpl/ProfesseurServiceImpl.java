package com.example.hr_management_fsts_backend.services.ServiceImpl;

import com.example.hr_management_fsts_backend.DTOs.EmployeFullDto;
import com.example.hr_management_fsts_backend.DTOs.ProfesseurFullDto;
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
        return professeurRepository.findAll();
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
    @Override
        public List<ProfesseurFullDto> getAllProfesseursAsFullDto() {
        List<Professeur> professeurs = getAllProfesseurs();
        return professeurs.stream()
                .map(this::convertToFullDto)
                .collect(Collectors.toList());
    }
    public ProfesseurFullDto convertToFullDto(Professeur professeur) {
        return new ProfesseurFullDto(
                professeur.getDoti(),
                professeur.getPhotoProfile(),
                professeur.getNom(),
                professeur.getPrenom(),
                professeur.getPassword(),
                professeur.getDateNaissance(),
                professeur.getLieuNaissance(),
                professeur.getCin(),
                professeur.getDateRecrutement(),
                professeur.getExerFst(),
                professeur.getIndice(),
                professeur.getPost(),
                professeur.getDateEffectPost(),
                professeur.getEtatCivil(),
                professeur.getGrade(),
                professeur.getDateEffectGrade(),
                professeur.getEchlon(),
                professeur.getDateEffectEchlon(),
                professeur.getSexe(),
                professeur.getNombreEnfants(),
                professeur.getEmail(),
                professeur.getPhoneNumber(),
                professeur.getRole(),
                professeur.getDepartement(),
                professeur.getHistoriquePassageCollection() // Vous pouvez également filtrer cette collection si nécessaire
        );
    }
}
