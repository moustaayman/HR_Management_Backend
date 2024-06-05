package com.example.hr_management_fsts_backend.services.ServiceImpl;

import com.example.hr_management_fsts_backend.DTOs.AllDemmandeDto;
import com.example.hr_management_fsts_backend.DTOs.SingleDemmandeDto;
import com.example.hr_management_fsts_backend.entities.Demmande;
import com.example.hr_management_fsts_backend.entities.HistoriquePassage;
import com.example.hr_management_fsts_backend.entities.Professeur;
import com.example.hr_management_fsts_backend.enums.*;
import com.example.hr_management_fsts_backend.mappers.DemmandeMapper;
import com.example.hr_management_fsts_backend.repositories.DemmandeRepository;
import com.example.hr_management_fsts_backend.repositories.HistoriquePassageRepository;
import com.example.hr_management_fsts_backend.repositories.ProfesseurRepository;
import com.example.hr_management_fsts_backend.services.DemmandeService;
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
import java.util.stream.Collectors;

import static com.example.hr_management_fsts_backend.enums.Echlon.echlonB;

@Service
@AllArgsConstructor
public class DemmandeServiceImpl implements DemmandeService {
    private DemmandeRepository demmandeRepository;
    private ProfesseurRepository professeurRepository;
    private HistoriquePassageRepository historiquePassageRepository;
    private JavaMailSender mailSender;
    @Override
    public List<AllDemmandeDto> listDemmande() {
        List<Demmande> demmandeList = demmandeRepository.findAll();


        return DemmandeMapper.toDtoList(demmandeList);
    }
    @Override
    public List<Demmande> listDemmande(Long doti) {
        Optional<Professeur> professeurOptional = professeurRepository.findById(doti);
        if(professeurOptional.isEmpty())
            return null;

        Professeur professeur = professeurOptional.get();
        List<Demmande> demmandeList = professeur.getDemmandeCollection();
        demmandeList = demmandeList.stream()
                .map(demmande -> {
                    demmande.setPieceJointe(ImageUtils.decompressImage(demmande.getPieceJointe()));
                    return demmande;
                })
                .collect(Collectors.toList());
        return demmandeList;
    }
    public SingleDemmandeDto singleDemmande(Long doti){
        Optional<Demmande> demmandeOptional = demmandeRepository.findById(doti);
        return demmandeOptional.map(DemmandeMapper::toSingleDto).orElse(null);
    }
    @Override
    public Demmande demmandeUpdateProfesseur(Long doti, MultipartFile pieceJointe, TypeDemmande typeDemmande) throws IOException {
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
        demmandeRepository.save(demmande);
        return demmande;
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
        Date dateRecrutement = professeur1.getDateEffectEchlon();
        long differenceEnMillis = dateActuelle.getTime() - dateRecrutement.getTime();
        long differenceEnJours = differenceEnMillis / (1000 * 60 * 60 * 24);
        if(differenceEnJours < 730)
            return null; // il n'a pas encore completer 2 ans

        HistoriquePassage historiquePassage = HistoriquePassage.builder()
                .ancienPost(professeur1.getPost())
                .nouveauPost(professeur1.getPost())
                .ancienGrade(professeur1.getGrade())
                .nouveauGrade(professeur1.getGrade())
                .ancienEchlon(professeur1.getEchlon())
                .dateEffect(dateActuelle)
                .build();

        professeur1.setDateEffectEchlon(dateActuelle);
            switch (professeur1.getEchlon()) {
                case echlonA -> {
                        professeur1.setEchlon(echlonB);
                        historiquePassage.setNouveauEchlon(echlonB);
                }
                case echlonB -> {
                        professeur1.setEchlon(Echlon.echlonC);
                        historiquePassage.setNouveauEchlon(Echlon.echlonC);
                }
                case echlonC -> {
                        professeur1.setEchlon(Echlon.echlonD);
                        historiquePassage.setNouveauEchlon(Echlon.echlonD);
                }
                case echlonD -> {
                        professeur1.setEchlon(Echlon.echlonE);
                        historiquePassage.setNouveauEchlon(Echlon.echlonE);
                }
                case echlonE -> {
                        professeur1.setEchlon(Echlon.echlonF);
                        historiquePassage.setNouveauEchlon(Echlon.echlonF);
                }
            }

        professeurRepository.save(professeur1);
        historiquePassageRepository.save(historiquePassage);
        return historiquePassage;
    }
    @Override
    public HistoriquePassage updateGradeProfesseur(Long idProfesseur){

        Optional<Professeur> professeur = professeurRepository.findById(idProfesseur);
        if(professeur.isEmpty())
            return null;

        Professeur professeur1 = professeur.get();

        if((professeur1.getPost() == Post.PH || professeur1.getPost() == Post.PES) && professeur1.getGrade() == Grade.gradeC )
            return null;

        if(professeur1.getPost() == Post.PA && professeur1.getGrade() == Grade.gradeD)
            return null;

        Date dateActuelle = new Date();
        Date dateRecrutement = professeur1.getDateEffectGrade();
        long differenceEnMillis = dateActuelle.getTime() - dateRecrutement.getTime();
        long differenceEnJours = differenceEnMillis / (1000 * 60 * 60 * 24);

        if(differenceEnJours < 2190) // less than 6 years
            return null;

        HistoriquePassage historiquePassage = HistoriquePassage.builder()
                .ancienEchlon(professeur1.getEchlon())
                .ancienPost(professeur1.getPost())
                .nouveauPost(professeur1.getPost())
                .ancienGrade(professeur1.getGrade())
                .dateEffect(dateActuelle).build();

        professeur1.setDateEffectGrade(dateActuelle);

        switch (professeur1.getGrade()){
            case gradeA -> {
                professeur1.setGrade(Grade.gradeB);
                historiquePassage.setNouveauGrade(Grade.gradeB);
            }
            case gradeB -> {
                professeur1.setGrade(Grade.gradeC);
                historiquePassage.setNouveauGrade(Grade.gradeC);
            }
            case gradeC -> {
                professeur1.setGrade(Grade.gradeD);
                historiquePassage.setNouveauGrade(Grade.gradeD);
            }
        }

        professeur1.setEchlon(Echlon.echlonA);
        professeur1.setDateEffectEchlon(dateActuelle);
        historiquePassage.setNouveauEchlon(Echlon.echlonA);
        professeurRepository.save(professeur1);
        historiquePassageRepository.save(historiquePassage);

        return historiquePassage;
    }
    @Override
    public HistoriquePassage updatePostProfesseur(Long idProfesseur){

        Optional<Professeur> professeur = professeurRepository.findById(idProfesseur);
        if(professeur.isEmpty())
            return null;

        Professeur professeur1 = professeur.get();

        if(professeur1.getPost() == Post.PES)
            return null;

        Date dateActuelle = new Date();
        Date dateRecrutement = professeur1.getDateEffectPost();
        long differenceEnMillis = dateActuelle.getTime() - dateRecrutement.getTime();
        long differenceEnJours = differenceEnMillis / (1000 * 60 * 60 * 24);

        if(differenceEnJours < 2190) // less than 6 years
            return null;

        HistoriquePassage historiquePassage = HistoriquePassage.builder()
                .ancienEchlon(professeur1.getEchlon())
                .nouveauEchlon(Echlon.echlonA)
                .ancienGrade(professeur1.getGrade())
                .nouveauGrade(Grade.gradeA)
                .ancienPost(professeur1.getPost())
                .dateEffect(dateActuelle).build();

        professeur1.setGrade(Grade.gradeA);
        professeur1.setEchlon(Echlon.echlonA);
        professeur1.setDateEffectPost(dateActuelle);
        professeur1.setDateEffectGrade(dateActuelle);
        professeur1.setDateEffectEchlon(dateActuelle);

        switch (professeur1.getPost()){
            case PA -> {
                professeur1.setPost(Post.PH);
                historiquePassage.setNouveauPost(Post.PH);
            }
            case PH -> {
                professeur1.setPost(Post.PES);
                historiquePassage.setNouveauPost(Post.PES);
            }
        }

        professeurRepository.save(professeur1);
        historiquePassageRepository.save(historiquePassage);

        return  historiquePassage;
    }
    @Override
    public Demmande accepterDemmandeUpdateProfesseur(Long idDemmande, TypeDemmande typeDemmande, String justification, Optional<EtatCivil> etatCivil, Optional<Integer> nmbreEnfs) {
        Optional<Demmande> demmandeOptional = demmandeRepository.findById(idDemmande);
        if(demmandeOptional.isEmpty())
            return null;
        Demmande demmande = demmandeOptional.get();
        demmande.setStatus(Status.ACCEPTE);
        demmande.setDateReponse(new Date());
        demmande.setJustification(justification);

        if(demmande.getTypeDemmande() == TypeDemmande.updateGrade)
            this.updatePostProfesseur(demmande.getEmploye().getDoti());
        else if(demmande.getTypeDemmande() == TypeDemmande.updatePost)
            this.updateGradeProfesseur(demmande.getEmploye().getDoti());
        else{
            Optional<Professeur> professeurOptional = professeurRepository.findById(demmande.getEmploye().getDoti());
            if(professeurOptional.isEmpty())
                return null;

            Professeur professeur = professeurOptional.get();
            if(demmande.getTypeDemmande() == TypeDemmande.NmbreEnfs && nmbreEnfs.isPresent()){
                professeur.setNombreEnfants(nmbreEnfs.get());
            } else if (demmande.getTypeDemmande() == TypeDemmande.EtatCivil && etatCivil.isPresent()) {
                professeur.setEtatCivil(etatCivil.get());
            }
            professeurRepository.save(professeur);
        }

        demmandeRepository.save(demmande);

        return demmande;
    }
    @Override
    public Demmande refuseDemmandeUpdateProfesseur(Long idDemmande, TypeDemmande typeDemmande, String justification){
        Optional<Demmande> demmandeOptional = demmandeRepository.findById(idDemmande);
        if(demmandeOptional.isEmpty())
            return null;

        Demmande demmande = demmandeOptional.get();
        demmande.setStatus(Status.REFUSE);
        demmande.setDateReponse(new Date());
        demmande.setJustification(justification);
        demmandeRepository.save(demmande);

        return demmande;
    }
}
