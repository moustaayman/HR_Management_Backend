package com.example.hr_management_fsts_backend.services.ServiceImpl;

import com.example.hr_management_fsts_backend.entities.Demmande;
import com.example.hr_management_fsts_backend.entities.Employe;
import com.example.hr_management_fsts_backend.entities.HistoriquePassage;
import com.example.hr_management_fsts_backend.entities.Professeur;
import com.example.hr_management_fsts_backend.enums.*;
import com.example.hr_management_fsts_backend.repositories.DemmandeRepository;
import com.example.hr_management_fsts_backend.repositories.HistoriquePassageRepository;
import com.example.hr_management_fsts_backend.repositories.ProfesseurRepository;
import com.example.hr_management_fsts_backend.services.DemmandeService;
import com.example.hr_management_fsts_backend.services.ProfesseurService;
import com.example.hr_management_fsts_backend.utils.ImageUtils;
import lombok.AllArgsConstructor;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.Date;
import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class DemmandeServiceImpl implements DemmandeService {
    private DemmandeRepository demmandeRepository;
    private ProfesseurRepository professeurRepository;
    private HistoriquePassageRepository historiquePassageRepository;
    private JavaMailSender mailSender;
    @Override
    public List<Demmande> listDemmande() {
        return demmandeRepository.findAll();
    }

    @Override
    public List<Demmande> getAllDemmandes() {
        return demmandeRepository.findAll();
    }

    @Override
    public Demmande demmandeUpdateGradePostProfesseur(Long doti, MultipartFile pieceJointe, TypeDemmande typeDemmande) throws IOException {
        Optional<Professeur> professeur = professeurRepository.findById(doti);
        if(professeur.isEmpty())
            return null;
        Demmande demmande = Demmande.builder()
                .employe(professeur.get())
                .status(Status.EN_ATTENTE)
                .dateDemmande(new Date())
                .pieceJointe(ImageUtils.compressImage(pieceJointe.getBytes()))
                .typeDemmande(typeDemmande)
                .build();

        return demmandeRepository.save(demmande);
    }

    @Override
    public HistoriquePassage updateEchlonProfesseur(Long doti) {
        Optional<Professeur> professeur = professeurRepository.findById(doti);

        if(professeur.isEmpty())
            return null;

        Professeur professeur1 = professeur.get();
        // sortir si on est dans le gradeA/B/D et en plus on est echlonD
        // j'ai pas ajouter gradeC car la ou il a le difference
        if((professeur1.getGrade() == Grade.gradeA || professeur1.getGrade() == Grade.gradeB || professeur1.getGrade() == Grade.gradeD) && professeur1.getEchlon() == Echlon.echlonD)
            return null;
        if(professeur1.getGrade() == Grade.gradeC && professeur1.getEchlon() == Echlon.echlonF)
            return null;

        Date dateActuelle = new Date();
        System.out.println(dateActuelle);
        Date dateRecrutement = professeur1.getDateRecrutement();
        long differenceEnMillis = dateActuelle.getTime() - dateRecrutement.getTime();
        long differenceEnJours = differenceEnMillis / (1000 * 60 * 60 * 24);

        HistoriquePassage historiquePassage = HistoriquePassage.builder()
                .ancienPost(professeur1.getPost())
                .nouveauPost(professeur1.getPost())
                .ancienGrade(professeur1.getGrade())
                .nouveauGrade(professeur1.getGrade())
                .ancienEchlon(professeur1.getEchlon())
                .build();

            switch (professeur1.getEchlon()) {
                case echlonA -> {
                    if (differenceEnJours == 730) { // 730 days = 2years;
                        professeur1.setEchlon(Echlon.echlonB);
                        historiquePassage.setNouveauEchlon(Echlon.echlonB);
                        professeurRepository.save(professeur1);
                        historiquePassageRepository.save(historiquePassage);
                    }
                }
                case echlonB -> {
                    if (differenceEnJours == 1460) { // 1460 days = 4years;
                        professeur1.setEchlon(Echlon.echlonC);
                        historiquePassage.setNouveauEchlon(Echlon.echlonC);
                        professeurRepository.save(professeur1);
                        historiquePassageRepository.save(historiquePassage);
                    }
                }
                case echlonC -> {
                    if (differenceEnJours == 2190) { // 6 years
                        professeur1.setEchlon(Echlon.echlonD);
                        historiquePassage.setNouveauEchlon(Echlon.echlonD);
                        professeurRepository.save(professeur1);
                        historiquePassageRepository.save(historiquePassage);
                    }
                }
                case echlonD -> {
                    if (differenceEnJours == 2920) {
                        professeur1.setEchlon(Echlon.echlonE);
                        historiquePassage.setNouveauEchlon(Echlon.echlonE);
                        professeurRepository.save(professeur1);
                        historiquePassageRepository.save(historiquePassage);
                    }
                }
                case echlonE -> {
                    if (differenceEnJours == 2920) {
                        professeur1.setEchlon(Echlon.echlonF);
                        historiquePassage.setNouveauEchlon(Echlon.echlonF);
                        professeurRepository.save(professeur1);
                        historiquePassageRepository.save(historiquePassage);
                    }
                }
            }

        return historiquePassage;
    }

    @Override
    public void rappelerProfUpdateGradePost(Long doti, TypeDemmande typeDemmande) {
        Optional<Professeur> professeur = professeurRepository.findById(doti);
        if(professeur.isEmpty())
            return;
        Professeur professeur1 = professeur.get();

        SimpleMailMessage simpleMailMessage = new SimpleMailMessage();
        simpleMailMessage.setFrom("dou.elfiqar.fst@uhp.ac.ma");
        simpleMailMessage.setTo(professeur1.getEmail());
        if(typeDemmande == TypeDemmande.updateGrade)
            simpleMailMessage.setText("Update Grade");
        else if(typeDemmande == TypeDemmande.updatePost)
            simpleMailMessage.setText("Update Post");

        simpleMailMessage.setSubject("Test Mail For HR App");

        mailSender.send(simpleMailMessage);
    }

    @Override
    public Employe accepterDemmandeUpdatePost(Long idDemmande) {
        return null;
    }

    @Override
    public Employe accepterDemmandeUpdateGrade(Long idDemmande) {
        return null;
    }

    public Boolean updateGrade(Long idProfesseur){


        return false;
    }
    public Boolean updatePost(Long idProfesseur){
        return false;
    }
}
