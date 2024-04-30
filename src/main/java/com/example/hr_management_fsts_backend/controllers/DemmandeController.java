package com.example.hr_management_fsts_backend.controllers;

import com.example.hr_management_fsts_backend.services.DemmandeService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/demmandes")
@AllArgsConstructor
public class DemmandeController {

    private DemmandeService demmandeService;


}
