package com.example.hr_management_fsts_backend.controllers;

import com.example.hr_management_fsts_backend.DTOs.AllDemmandeDto;
import com.example.hr_management_fsts_backend.DTOs.DemmandeCreationDto;
import com.example.hr_management_fsts_backend.DTOs.SingleDemmandeDto;
import com.example.hr_management_fsts_backend.entities.Demmande;
import com.example.hr_management_fsts_backend.entities.Employe;
import com.example.hr_management_fsts_backend.entities.HistoriquePassage;
import com.example.hr_management_fsts_backend.enums.EtatCivil;
import com.example.hr_management_fsts_backend.enums.Status;
import com.example.hr_management_fsts_backend.enums.TypeDemmande;
import com.example.hr_management_fsts_backend.repositories.DemmandeRepository;
import com.example.hr_management_fsts_backend.repositories.EmployeRepository;
import com.example.hr_management_fsts_backend.services.DemmandeService;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.Date;
import java.util.List;
import java.util.Optional;
import com.example.hr_management_fsts_backend.mappers.DemmandeMapper;

@RestController
@RequestMapping("/api/v1/demmandes")
@AllArgsConstructor
@CrossOrigin("http://localhost:5173/")
public class DemmandeController {

    private DemmandeService demmandeService;
    @Autowired
    private DemmandeRepository demmandeRepository;

    @GetMapping
    @PreAuthorize("hasAuthority('SCOPE_ROLE_RH')")
    public ResponseEntity<List<AllDemmandeDto>> listDemmande() {
        List<AllDemmandeDto> demmandeList = demmandeService.listDemmande();
        return new ResponseEntity<>(demmandeList, HttpStatus.OK);
    }

    @GetMapping("/{doti}")
    //@PreAuthorize("hasAuthority('SCOPE_ROLE_RH')")
    // list demmande by doti(Employee)
    public ResponseEntity<List<AllDemmandeDto>> listDemmandeByDoti(@PathVariable Long doti) {
        List<AllDemmandeDto> demmandeList = demmandeService.listDemmandeByDotiEmployee(doti);
        return new ResponseEntity<>(demmandeList, HttpStatus.OK);
    }
    @GetMapping("/listDemmande")
    @PreAuthorize("hasAuthority('SCOPE_ROLE_Professeur')")
    // get list demmande by doti(Employee) from JWT
    public ResponseEntity<List<AllDemmandeDto>> listDemmandeByDotiRoleProfesseur() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        Jwt jwt = (Jwt) authentication.getPrincipal();

        Long userId = jwt.getClaim("id");
        List<AllDemmandeDto> demmandeList = demmandeService.listDemmandeByDotiEmployee(userId);
        return new ResponseEntity<>(demmandeList, HttpStatus.OK);
    }
    @GetMapping("/singleDemmande/{doti}")
    @PreAuthorize("hasAuthority('SCOPE_ROLE_RH')")
    public ResponseEntity<SingleDemmandeDto> singleDemmande(@PathVariable Long doti){
        return new ResponseEntity<>(demmandeService.singleDemmande(doti), HttpStatus.OK) ;
    }
    @GetMapping("/singleDemmande")
    @PreAuthorize("hasAuthority('SCOPE_ROLE_Professeur')")
    //Get single demmande from JWT
    public ResponseEntity<SingleDemmandeDto> singleDemmandeRoleProf(){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        Jwt jwt = (Jwt) authentication.getPrincipal();

        Long userId = jwt.getClaim("doti");

        return new ResponseEntity<>(demmandeService.singleDemmande(userId), HttpStatus.OK) ;
    }
    // Update the request (demmande) associated with the professor's ID (doti).
    @PostMapping("/{doti}")
    @PreAuthorize("hasAuthority('SCOPE_ROLE_Professeur')")
    public ResponseEntity<Demmande> demmandeUpdateProfesseur(@PathVariable Long doti,
                                                             @RequestParam(required = false)  MultipartFile pieceJointe,
                                                             @RequestParam TypeDemmande typeDemmande,
                                                             @RequestParam(required = false) Optional<Integer> NmbrEnfs,
                                                             @RequestParam(required = false) Optional<EtatCivil> etatCivil) throws IOException {
        Demmande updatedDemmande = demmandeService.demmandeUpdateProfesseur(doti, pieceJointe, typeDemmande, etatCivil, NmbrEnfs);
        return new ResponseEntity<>(updatedDemmande, HttpStatus.OK);
    }


    @PostMapping("/rappelerProfUpdateGradePost/{doti}")
    @PreAuthorize("hasAuthority('SCOPE_ROLE_RH')")
    public ResponseEntity<Void> rappelerProfUpdateGradePost(@PathVariable Long doti,
                                                            @RequestParam("typeDemmande") TypeDemmande typeDemmande) {
        demmandeService.rappelerProfUpdateGradePost(doti, typeDemmande);
        return new ResponseEntity<>(HttpStatus.OK);
    }
    @PostMapping("/updatePostProfesseur/{idProfesseur}")
    @PreAuthorize("hasAuthority('SCOPE_ROLE_RH')")
    public ResponseEntity<HistoriquePassage> updatePostProfesseur(@PathVariable Long idProfesseur) {
        HistoriquePassage historiquePassage = demmandeService.updatePostProfesseur(idProfesseur);
        return new ResponseEntity<>(historiquePassage, HttpStatus.OK);
    }

    @PostMapping("/updateGradeProfesseur/{idProfesseur}")
    @PreAuthorize("hasAuthority('SCOPE_ROLE_RH')")
    public ResponseEntity<HistoriquePassage> updateGradeProfesseur(@PathVariable Long idProfesseur) {
        HistoriquePassage historiquePassage = demmandeService.updateGradeProfesseur(idProfesseur);
        return new ResponseEntity<>(historiquePassage, HttpStatus.OK);
    }

    @PostMapping("/updateEchlonProfesseur/{doti}")
    public ResponseEntity<HistoriquePassage> updateEchlonProfesseur(@PathVariable Long doti) {
        HistoriquePassage historiquePassage = demmandeService.updateEchlonProfesseur(doti);
        return new ResponseEntity<>(historiquePassage, HttpStatus.OK);
    }

    @PostMapping("/accepterDemmandeUpdateProfesseur/{idDemmande}")
    @PreAuthorize("hasAuthority('SCOPE_ROLE_RH')")
    public ResponseEntity<Demmande> accepterDemmandeUpdateProfesseur(@PathVariable Long idDemmande) {
        Demmande demmande = demmandeService.accepterDemmandeUpdateProfesseur(idDemmande);
        return new ResponseEntity<>(demmande, HttpStatus.OK);
    }

    @PostMapping("/refuseDemmandeUpdateProfesseur/{idDemmande}")
    @PreAuthorize("hasAuthority('SCOPE_ROLE_RH')")
    public ResponseEntity<Demmande> refuseDemmandeUpdateProfesseur(@PathVariable Long idDemmande,
                                                                   @RequestBody String justification) {
        Demmande demmande = demmandeService.refuseDemmandeUpdateProfesseur(idDemmande, justification);
        return new ResponseEntity<>(demmande, HttpStatus.OK);
    }
    @DeleteMapping("/delete/{idDemmande}")
    @PreAuthorize("hasAuthority('SCOPE_ROLE_RH')")
    public ResponseEntity<Void> deleteDemmandeById(@PathVariable Long idDemmande) {
        Optional<Demmande> demmandeOptional = demmandeRepository.findById(idDemmande);
        if (demmandeOptional.isPresent()) {
            demmandeRepository.deleteById(idDemmande);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
}
