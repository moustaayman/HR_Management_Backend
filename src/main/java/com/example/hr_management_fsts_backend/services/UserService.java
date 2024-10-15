package com.example.hr_management_fsts_backend.services;

import com.example.hr_management_fsts_backend.entities.Employe;
import com.example.hr_management_fsts_backend.entities.Professeur;
import org.apache.catalina.User;

public interface UserService {
    public Employe addEmploye(Employe employe);
    public Employe getUserByDoti(Long doti);
    public Employe getEmployeByEmail(String email);
    public void saveRefreshToken(String email, String refreshToken);
    public boolean isValidRefreshToken(String refreshToken);
}
