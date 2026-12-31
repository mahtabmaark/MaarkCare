package app.dto;

import jakarta.validation.constraints.*;

public record DoctorForm(
    @NotBlank(message = "Enter the doctor's name.") String name,
    @NotBlank(message = "Enter an email.") @Email(message = "Enter a valid email.") String email,
    @NotBlank(message = "Enter a specialty.") String specialty,
    @NotNull @Size(min = 8, max = 72, message = "Password must be 8 to 72 characters.") String password) {}