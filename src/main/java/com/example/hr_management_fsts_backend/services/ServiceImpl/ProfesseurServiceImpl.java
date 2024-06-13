package com.example.hr_management_fsts_backend.services.ServiceImpl;

import com.example.hr_management_fsts_backend.entities.Professeur;
import com.example.hr_management_fsts_backend.repositories.ProfesseurRepository;
import com.example.hr_management_fsts_backend.services.ProfesseurService;
import com.example.hr_management_fsts_backend.utils.ImageUtils;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import java.io.IOException;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import java.io.ByteArrayOutputStream;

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

    @Override
    public byte[] exportProfesseurs() throws IOException {
        List<Professeur> professeurs = professeurRepository.findAll();

        try (Workbook workbook = new XSSFWorkbook()) {
            Sheet sheet = workbook.createSheet("Professeurs");

            // Create header row
            Row headerRow = sheet.createRow(0);
            String[] headers = {"ID", "Nom", "Prenom", "Email", "PhoneNumber", "Departement", "Specialite"};
            for (int i = 0; i < headers.length; i++) {
                Cell cell = headerRow.createCell(i);
                cell.setCellValue(headers[i]);
            }

            // Fill data
            int rowCount = 1;
            for (Professeur professeur : professeurs) {
                Row row = sheet.createRow(rowCount++);
                row.createCell(0).setCellValue(professeur.getDoti());
                row.createCell(1).setCellValue(professeur.getNom());
                row.createCell(2).setCellValue(professeur.getPrenom());
                row.createCell(3).setCellValue(professeur.getEmail());
                row.createCell(4).setCellValue(professeur.getPhoneNumber());
                row.createCell(5).setCellValue(professeur.getDepartement().toString());
                row.createCell(6).setCellValue(professeur.getSpecialite().toString());
            }

            try (ByteArrayOutputStream outputStream = new ByteArrayOutputStream()) {
                workbook.write(outputStream);
                return outputStream.toByteArray();
            }
        }
    }
}
