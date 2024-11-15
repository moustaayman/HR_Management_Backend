package com.example.hr_management_fsts_backend.services.ServiceImpl;

import com.example.hr_management_fsts_backend.DTOs.AllDemmandeDto;
import com.example.hr_management_fsts_backend.DTOs.SingleDemmandeDto;
import com.example.hr_management_fsts_backend.entities.Demmande;
import com.example.hr_management_fsts_backend.entities.HistoriquePassage;
import com.example.hr_management_fsts_backend.entities.Professeur;
import com.example.hr_management_fsts_backend.enums.*;
import com.example.hr_management_fsts_backend.errors.CustomException;
import com.example.hr_management_fsts_backend.mappers.DemmandeMapper;
import com.example.hr_management_fsts_backend.repositories.DemmandeRepository;
import com.example.hr_management_fsts_backend.repositories.HistoriquePassageRepository;
import com.example.hr_management_fsts_backend.repositories.ProfesseurRepository;
import com.example.hr_management_fsts_backend.services.DemmandeService;
import com.example.hr_management_fsts_backend.utils.ImageUtils;
import lombok.AllArgsConstructor;
import org.springframework.mail.MailException;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import java.io.IOException;
import java.util.*;
import java.util.stream.Collectors;

import static com.example.hr_management_fsts_backend.enums.Echlon.echlonB;

@Service
@AllArgsConstructor
public class DemmandeServiceImpl implements DemmandeService {
    private DemmandeRepository demmandeRepository;
    private ProfesseurRepository professeurRepository;
    private final HistoriquePassageRepository historiquePassageRepository;
    private JavaMailSender mailSender;
    @Override
    public List<AllDemmandeDto> listDemmande() {
        List<Demmande> demmandeList = demmandeRepository.findAll();

        if (demmandeList.isEmpty()) {
            throw new CustomException.NotFoundException("Aucune demande trouvée");
        }

        return DemmandeMapper.toDtoList(demmandeList);
    }
    @Override
    public List<AllDemmandeDto> listDemmandeByDotiEmployee(Long doti) {
        List <Demmande> demmandeList = demmandeRepository.findByEmployeDoti(doti);

        if (demmandeList.isEmpty()) {
            throw new CustomException.NotFoundException("Aucune demande trouvée pour cet employé");
        }

        return DemmandeMapper.toDtoList(demmandeList);
    }
    public SingleDemmandeDto singleDemmande(Long doti){
        Optional<Demmande> demmandeOptional = demmandeRepository.findById(doti);
        return demmandeOptional.map(DemmandeMapper::toSingleDto).orElseThrow(() -> new CustomException.NotFoundException("Demande non trouvée pour cet employé."));
    }
    @Override
    public Demmande demmandeUpdateProfesseur(Long doti, MultipartFile pieceJointe, TypeDemmande typeDemmande, Optional<EtatCivil> etatCivil, Optional<Integer> nmbreEnfs) throws IOException {
        Optional<Professeur> professeur = professeurRepository.findById(doti);

        if (professeur.isEmpty()) {
            throw new CustomException.NotFoundException("Professeur non trouvé");
        }

        Demmande.DemmandeBuilder demmandeBuilder = Demmande.builder()
                .employe(professeur.get())
                .status(Status.EN_ATTENTE)
                .dateDemmande(new Date())
                .typeDemmande(typeDemmande);

        if (pieceJointe != null && !pieceJointe.isEmpty()) {
            demmandeBuilder.pieceJointe(ImageUtils.compressImage(pieceJointe.getBytes()));
        }

        Demmande demmande = demmandeBuilder.build();

        if (typeDemmande == TypeDemmande.NmbreEnfs && nmbreEnfs.isPresent()) {
            demmande.setNmbreEnfts(nmbreEnfs.get());
        } else if (typeDemmande == TypeDemmande.EtatCivil && etatCivil.isPresent()) {
            demmande.setEtatCivil(etatCivil.get());
        }

        demmandeRepository.save(demmande);
        return demmande;
    }
    @Override
    public void rappelerProfUpdateGradePost(Long doti, TypeDemmande typeDemmande) {
        Optional<Professeur> professeur = professeurRepository.findById(doti);
        if (professeur.isEmpty()) {
            throw new CustomException.NotFoundException("Professeur non trouvé");
        }

        Professeur professeur1 = professeur.get();

        SimpleMailMessage simpleMailMessage = new SimpleMailMessage();
        simpleMailMessage.setFrom("dou.elfiqar.fst@uhp.ac.ma");
        simpleMailMessage.setTo(professeur1.getEmail());

        if(typeDemmande == TypeDemmande.updateGrade)
            simpleMailMessage.setText("Update Grade");
        else if(typeDemmande == TypeDemmande.updatePost)
            simpleMailMessage.setText("Update Post");

        simpleMailMessage.setSubject("Test Mail For HR App");

        try {
            mailSender.send(simpleMailMessage);
        } catch (MailException e) {
            throw new CustomException.BadRequestException("Une erreur est survenue lors de l'envoi du mail: " + e.getMessage());
        }
    }
    @Override
    public HistoriquePassage updateEchlonProfesseur(Long doti) {
        Optional<Professeur> professeurOptional = professeurRepository.findById(doti);

        if (professeurOptional.isEmpty()) {
            throw new CustomException.NotFoundException("Professeur non trouvé");
        }

        Professeur professeur = professeurOptional.get();

        // Data structures for max echelons by grade and post
        Map<Post, Map<Grade, Integer>> maxEchelonsPerPost = Map.of(
                Post.PA, Map.of(Grade.gradeA, 4, Grade.gradeB, 4, Grade.gradeC, 4, Grade.gradeD, 4),
                Post.PH, Map.of(Grade.gradeA, 4, Grade.gradeB, 4, Grade.gradeC, 5),
                Post.PES, Map.of(Grade.gradeA, 4, Grade.gradeB, 4, Grade.gradeC, 4, Grade.gradeD, 5)
        );

        Post post = professeur.getPost();
        Grade currentGrade = professeur.getGrade();
        Echlon currentEchelon = professeur.getEchlon();

        // Validate post and grade
        if (!maxEchelonsPerPost.containsKey(post)) {
            throw new CustomException.BadRequestException("Post invalide: " + post);
        }
        Map<Grade, Integer> maxEchelonsForPost = maxEchelonsPerPost.get(post);
        if (!maxEchelonsForPost.containsKey(currentGrade)) {
            throw new CustomException.BadRequestException("Grade invalide pour le post: " + currentGrade);
        }

        int maxEchelonForGrade = maxEchelonsForPost.get(currentGrade);
        if (currentEchelon.ordinal() + 1 == maxEchelonForGrade && currentGrade == Grade.gradeD) {
            throw new CustomException.BadRequestException("Le professeur est déjà au dernier échelon et grade pour ce post.");
        }

        // Check if 2 years have passed
        Date dateActuelle = new Date();
        Date dateDernierEchelon = professeur.getDateEffectEchlon();
        long differenceEnJours = (dateActuelle.getTime() - dateDernierEchelon.getTime()) / (1000 * 60 * 60 * 24);
        if (differenceEnJours < 730) {
            throw new CustomException.BadRequestException("Le professeur n'a pas encore complété 2 ans à l'échelon actuel.");
        }

        // Create historiquePassage
        HistoriquePassage historiquePassage = HistoriquePassage.builder()
                .Post(post)
                .Grade(currentGrade)
                .Echlon(currentEchelon)
                .dateEffect(dateActuelle)
                .build();

        // Update echelon or grade
        if (currentEchelon.ordinal() + 1 < maxEchelonForGrade) {
            professeur.setEchlon(Echlon.values()[currentEchelon.ordinal() + 1]);
        } else {
            int nextGradeIndex = Arrays.asList(Grade.values()).indexOf(currentGrade) + 1;
            if (nextGradeIndex < Grade.values().length) {
                professeur.setGrade(Grade.values()[nextGradeIndex]);
                professeur.setEchlon(Echlon.echlonA);
            }
        }

        professeur.setDateEffectEchlon(dateActuelle);
        professeurRepository.save(professeur);
        historiquePassageRepository.save(historiquePassage);

        return historiquePassage;
    }
    @Override
    public HistoriquePassage updateGradeProfesseur(Long idProfesseur){
        Optional<Professeur> professeur = professeurRepository.findById(idProfesseur);

        if (professeur.isEmpty()) {
            throw new CustomException.NotFoundException("Professeur non trouvé");
        }

        Professeur professeur1 = professeur.get();

        if((professeur1.getPost() == Post.PH || professeur1.getPost() == Post.PES) && professeur1.getGrade() == Grade.gradeC )
            throw new CustomException.BadRequestException("Le professeur ne peut pas passer au grade suivant avec le poste PH ou PES et le grade C");

        if(professeur1.getPost() == Post.PA && professeur1.getGrade() == Grade.gradeD)
            throw new CustomException.BadRequestException("Le professeur ne peut pas passer au grade suivant avec le poste PA et le grade D");

        Date dateActuelle = new Date();
        Date dateRecrutement = professeur1.getDateEffectGrade();
        long differenceEnMillis = dateActuelle.getTime() - dateRecrutement.getTime();
        long differenceEnJours = differenceEnMillis / (1000 * 60 * 60 * 24);

        if(differenceEnJours < 2190) // moins de 6 ans
            throw new CustomException.BadRequestException("Le professeur n'a pas encore complété 6 ans dans ce grade");

        HistoriquePassage historiquePassage = HistoriquePassage.builder()
                .Post(professeur1.getPost())
                .dateEffect(dateActuelle).build();

        professeur1.setDateEffectGrade(dateActuelle);

        switch (professeur1.getGrade()){
            case gradeA -> {
                professeur1.setGrade(Grade.gradeB);
                historiquePassage.setGrade(Grade.gradeB);
            }
            case gradeB -> {
                professeur1.setGrade(Grade.gradeC);
                historiquePassage.setGrade(Grade.gradeC);
            }
            case gradeC -> {
                professeur1.setGrade(Grade.gradeD);
                historiquePassage.setGrade(Grade.gradeD);
            }
        }

        professeur1.setEchlon(Echlon.echlonA);
        professeur1.setDateEffectEchlon(dateActuelle);
        historiquePassage.setEchlon(Echlon.echlonA);
        professeurRepository.save(professeur1);
        historiquePassageRepository.save(historiquePassage);

        return historiquePassage;
    }
    @Override
    public HistoriquePassage updatePostProfesseur(Long idProfesseur){

        Optional<Professeur> professeur = professeurRepository.findById(idProfesseur);

        if (professeur.isEmpty()) {
            throw new CustomException.NotFoundException("Professeur non trouvé");
        }

        Professeur professeur1 = professeur.get();

        if(professeur1.getPost() == Post.PES)
            throw new CustomException.BadRequestException("Le professeur a déjà le poste PES, pas de changement possible");

        Date dateActuelle = new Date();
        Date dateRecrutement = professeur1.getDateEffectPost();
        long differenceEnMillis = dateActuelle.getTime() - dateRecrutement.getTime();
        long differenceEnJours = differenceEnMillis / (1000 * 60 * 60 * 24);
        if(differenceEnJours < 1460 && professeur1.getPost().equals(Post.PA)) // moins de 4 ans
            throw new CustomException.BadRequestException("Le professeur n'a pas encore complété 4 ans dans ce poste MC pour passer au poste MCH");

        if(differenceEnJours < 2190 && professeur1.getPost().equals(Post.PH)) // moins de 6 ans
            throw new CustomException.BadRequestException("Le professeur n'a pas encore complété 6 ans dans ce poste MCH pour passer au poste PES");

        HistoriquePassage historiquePassage = HistoriquePassage.builder()
                .Echlon(professeur1.getEchlon())
                .Grade(professeur1.getGrade())
                .dateEffect(dateActuelle).build();
//        the prof will have the same grade and echlon when he changes his post !!
//        professeur1.setGrade(Grade.gradeA);
        professeur1.setEchlon(Echlon.echlonA);
        professeur1.setDateEffectPost(dateActuelle);
        professeur1.setDateEffectGrade(dateActuelle);
        professeur1.setDateEffectEchlon(dateActuelle);

        switch (professeur1.getPost()){
            case PA -> {
                if(professeur1.getGrade() == Grade.gradeD){
                    professeur1.setGrade(Grade.gradeC);
                }
                professeur1.setPost(Post.PH);
                historiquePassage.setPost(Post.PH);
            }
            case PH -> {
                professeur1.setPost(Post.PES);
                historiquePassage.setPost(Post.PES);
            }
        }

        professeurRepository.save(professeur1);
        historiquePassageRepository.save(historiquePassage);

        return  historiquePassage;
    }
    @Override
    public Demmande accepterDemmandeUpdateProfesseur(Long idDemmande) {
        Optional<Demmande> demmandeOptional = demmandeRepository.findById(idDemmande);
        if (demmandeOptional.isEmpty()) {
            throw new CustomException.NotFoundException("Demande non trouvée");
        }

        Demmande demmande = demmandeOptional.get();
        demmande.setStatus(Status.ACCEPTE);
        demmande.setDateReponse(new Date());

        if(demmande.getTypeDemmande() == TypeDemmande.updateGrade)
            this.updatePostProfesseur(demmande.getEmploye().getDoti());
        else if(demmande.getTypeDemmande() == TypeDemmande.updatePost)
            this.updateGradeProfesseur(demmande.getEmploye().getDoti());
        else{
            Optional<Professeur> professeurOptional = professeurRepository.findById(demmande.getEmploye().getDoti());
            if(professeurOptional.isEmpty())
                throw new CustomException.NotFoundException("Professeur non trouvé");

            Professeur professeur = professeurOptional.get();
            if(demmande.getTypeDemmande() == TypeDemmande.NmbreEnfs){
                professeur.setNombreEnfants(demmande.getNmbreEnfts());
            } else if (demmande.getTypeDemmande() == TypeDemmande.EtatCivil) {
                professeur.setEtatCivil(demmande.getEtatCivil());
            } else {
                throw new CustomException.BadRequestException("Type de demande inconnu");
            }
            professeurRepository.save(professeur);
        }

        demmandeRepository.save(demmande);

        return demmande;
    }
    @Override
    public Demmande refuseDemmandeUpdateProfesseur(Long idDemmande, String justification){
        Optional<Demmande> demmandeOptional = demmandeRepository.findById(idDemmande);
        if (demmandeOptional.isEmpty()) {
            throw new CustomException.NotFoundException("Demande non trouvée");
        }

        Demmande demmande = demmandeOptional.get();
        demmande.setStatus(Status.REFUSE);
        demmande.setDateReponse(new Date());
        demmande.setJustification(justification);
        demmandeRepository.save(demmande);

        return demmande;
    }
}
