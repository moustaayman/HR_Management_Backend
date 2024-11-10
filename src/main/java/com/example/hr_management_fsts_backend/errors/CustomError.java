package com.example.hr_management_fsts_backend.errors;

@lombok.Data
public class CustomError {
    private int statusCode;
    private String message;

    // getters and setters
}