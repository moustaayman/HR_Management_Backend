package com.example.hr_management_fsts_backend.services.ServiceImpl;

import com.example.hr_management_fsts_backend.entities.Employe;
import com.example.hr_management_fsts_backend.entities.Professeur;
import com.example.hr_management_fsts_backend.repositories.EmployeRepository;
import com.example.hr_management_fsts_backend.services.UserService;
import lombok.AllArgsConstructor;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@AllArgsConstructor
public class UserServiceImpl implements UserService{
    private EmployeRepository employeRepository;
    @Override
    public Employe addEmploye(Employe employe) {
        return employeRepository.save(employe);
    }
    @Override
    public Employe getUserByDoti(Long doti){
        return employeRepository.findById(doti).orElseThrow();
    }
    @Override
    public Employe getEmployeByEmail(String email){
        Optional<Employe> employe = employeRepository.findByEmail(email);
        Employe employe1 = employe.orElseThrow();
        return employe1;
    }
    @Override
    public void saveRefreshToken(String email, String refreshToken) {
        Employe user = employeRepository.findByEmail(email).orElseThrow(() -> new UsernameNotFoundException("User not found"));
        user.setRefreshToken(refreshToken);
        employeRepository.save(user);
    }
    @Override
    public boolean isValidRefreshToken(String refreshToken) {
        return employeRepository.findByRefreshToken(refreshToken).isPresent();
    }
}
