package com.mohammadnuridin.backend.dto;

import jakarta.validation.constraints.Email;

// RequestUser record with name, email, and gender fields
// name is a string, email is a string with email validation, and gender is an enum
public record RequestUser(
        String name,
        @Email String email,
        Gender gender) {
}