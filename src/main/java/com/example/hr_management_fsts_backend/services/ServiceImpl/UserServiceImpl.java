package com.example.hr_management_fsts_backend.services.ServiceImpl;

import com.example.hr_management_fsts_backend.entities.Employe;
import com.example.hr_management_fsts_backend.entities.Professeur;
import com.example.hr_management_fsts_backend.repositories.EmployeRepository;
import com.example.hr_management_fsts_backend.services.UserService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class UserServiceImpl implements UserService{
    private EmployeRepository employeRepository;
    @Override
    public Employe addProfesseur(Professeur professeur) {
        return employeRepository.save(professeur);
    }
    @Override
    public Employe getUserByDoti(Long doti){
        return employeRepository.findById(doti).orElseThrow();
    }
    @Override
    public Employe getEmployeByEmail(String email){
        return employeRepository.findByEmail(email);
    }
}
