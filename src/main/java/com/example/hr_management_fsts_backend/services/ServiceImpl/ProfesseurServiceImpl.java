package com.example.hr_management_fsts_backend.services.ServiceImpl;

<<<<<<< HEAD
=======
import com.example.hr_management_fsts_backend.DTOs.EmployeFullDto;
import com.example.hr_management_fsts_backend.DTOs.ProfesseurFullDto;
import com.example.hr_management_fsts_backend.entities.Demmande;
import com.example.hr_management_fsts_backend.entities.Employe;
import com.example.hr_management_fsts_backend.entities.HistoriquePassage;
>>>>>>> 3a1d7c712f3cfef50e3c17152693e4e79ac4f4de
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
<<<<<<< HEAD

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
=======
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
>>>>>>> 3a1d7c712f3cfef50e3c17152693e4e79ac4f4de
    }
}
