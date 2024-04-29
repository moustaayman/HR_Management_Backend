package com.example.hr_management_fsts_backend.services.ServiceImpl;

import com.example.hr_management_fsts_backend.entities.Demmande;
import com.example.hr_management_fsts_backend.entities.Employe;
import com.example.hr_management_fsts_backend.enums.EtatCivil;
import com.example.hr_management_fsts_backend.repositories.EmployeRepository;
import com.example.hr_management_fsts_backend.services.EmployeService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class EmployeServiceImpl implements EmployeService {

    private EmployeRepository employeRepository;

    @Override
    public List<Employe> getAllEmployes() {
        return employeRepository.findAll();
    }

    @Override
    public Optional<Employe> getEmployeById(Long id) {
        return employeRepository.findById(id);
    }

    @Override
    public void updateNmbreEnfs(int nmbreEnfs) {

    }

    @Override
    public void updateEmail(String newEmail) {

    }

    @Override
    public void updatePhoneNumber(String newPhoneNumber) {

    }

    @Override
    public void demandeUpdateEtatCivil(EtatCivil etatCivil) {

    }

    @Override
    public List<Demmande> listDemmande(Long Doti) {
        return null;
    }
}
