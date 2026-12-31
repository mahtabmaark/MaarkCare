package app.dto;

import jakarta.validation.constraints.*;

public record SignupForm(
    @NotBlank(message = "Enter your name.") @Size(max = 80, message = "Name is too long.") String name,
    @NotBlank(message = "Enter your email.") @Email(message = "Enter a valid email.") String email,
    @NotNull @Pattern(regexp = "[0-9]{10}", message = "Phone must be 10 digits.") String phone,
    @NotNull @Size(min = 8, max = 72, message = "Password must be 8 to 72 characters.") String password) {}