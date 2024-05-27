package com.example.hr_management_fsts_backend.services.ServiceImpl;

import com.example.hr_management_fsts_backend.entities.HistoriquePassage;
import com.example.hr_management_fsts_backend.repositories.HistoriquePassageRepository;
import com.example.hr_management_fsts_backend.services.HistoriquePassageService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
@AllArgsConstructor
public class HistoriquePassageServiceImpl implements HistoriquePassageService {
    private HistoriquePassageRepository historiquePassageRepository;

    @Override
    public List<HistoriquePassage> listHistoriquePassages() {
        return historiquePassageRepository.findAll();
    }
}
