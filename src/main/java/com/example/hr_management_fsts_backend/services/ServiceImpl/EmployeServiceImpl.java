package com.example.hr_management_fsts_backend.services.ServiceImpl;

import com.example.hr_management_fsts_backend.entities.Demmande;
import com.example.hr_management_fsts_backend.entities.Employe;
import com.example.hr_management_fsts_backend.enums.EtatCivil;
import com.example.hr_management_fsts_backend.repositories.EmployeRepository;
import com.example.hr_management_fsts_backend.services.EmployeService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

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
    public Employe getEmployeByEmail(String email) {
        return employeRepository.findByEmail(email);
    }

    @Override
    public Employe updateEmail(Long doti, String newEmail) {
        return null;
    }

    @Override
    public Employe updatePhoneNumber(Long doti, String newPhoneNumber) {
        Optional<Employe> employeOptional = employeRepository.findById(doti);
        if(employeOptional.isEmpty())
            return null;

        Employe employe = employeOptional.get();
        employe.setPhoneNumber(newPhoneNumber);
        employeRepository.save(employe);
        return employe;
    }


}
