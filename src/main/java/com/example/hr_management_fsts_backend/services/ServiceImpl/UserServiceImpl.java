package com.example.hr_management_fsts_backend.services.ServiceImpl;

import com.example.hr_management_fsts_backend.entities.Employe;
import com.example.hr_management_fsts_backend.entities.Professeur;
import com.example.hr_management_fsts_backend.errors.CustomException;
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
        return employeRepository.findById(doti).orElseThrow(
                () -> new CustomException.NotFoundException("Employé non trouvé")
        );
    }
    @Override
    public Employe getEmployeByEmail(String email){
        return employeRepository.findByEmail(email).orElseThrow(
                () -> new UsernameNotFoundException("User not found")
        );
    }
    @Override
    public void saveRefreshToken(String email, String refreshToken) {
        Employe user = employeRepository.findByEmail(email).orElseThrow(() -> new CustomException.NotFoundException("User not found"));
        user.setRefreshToken(refreshToken);
        employeRepository.save(user);
    }
    @Override
    public boolean isValidRefreshToken(String refreshToken) {
        return employeRepository.findByRefreshToken(refreshToken).isPresent();
    }
}
