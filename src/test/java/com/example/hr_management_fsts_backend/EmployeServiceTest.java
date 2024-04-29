package com.example.hr_management_fsts_backend;

import com.example.hr_management_fsts_backend.entities.Employe;
import com.example.hr_management_fsts_backend.repositories.EmployeRepository;
import com.example.hr_management_fsts_backend.services.ServiceImpl.EmployeServiceImpl;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class EmployeServiceTest {
    @Mock
    private EmployeRepository employeRepository;

    @InjectMocks
    private EmployeServiceImpl employeService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testGetAllEmployes() {
        // Arrange
        List<Employe> employes = new ArrayList<>();
        // Add some sample employes to the list
        // Mock the behavior of employeRepository.findAll() to return the sample list
        Mockito.when(employeRepository.findAll()).thenReturn(employes);

        // Act
        List<Employe> result = employeService.getAllEmployes();

        // Assert
        Assertions.assertEquals(employes, result);
        //Mockito.verify(employeRepository, times(1)).findAll();
    }

    @Test
    void testGetEmployeById() {
        // Arrange
        Long id = 1L;
        Employe employe = new Employe();
        employe.setDoti(id);
        // Mock the behavior of employeRepository.findById() to return the sample employe
        Mockito.when(employeRepository.findById(id)).thenReturn(Optional.of(employe));

        // Act
        Optional<Employe> result = employeService.getEmployeById(id);

        // Assert
        Assertions.assertEquals(employe, result.get());
       // verify(employeRepository, times(1)).findById(id);
    }


}
