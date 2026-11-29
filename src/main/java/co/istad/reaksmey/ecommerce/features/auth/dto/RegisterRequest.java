package co.istad.reaksmey.ecommerce.features.auth.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record RegisterRequest(
        @NotBlank(message = "Username is required")
        @Size(min = 3, max = 255)
        String username,

        @NotBlank(message = "Password is required")
        @Size(max = 255)
        String password,

        @NotBlank(message = "Confirm password is required")
        String confirmPassword,

        @NotBlank(message = "Email is required")
        String email,

        @NotBlank(message = "First name is required")
        String firstName,

        @NotBlank(message = "Last name is required")
        String lastName,
        String gender,
        String biography,
        @NotBlank(message = "Last name is required")
        @Size(min = 9, max = 90)
        String phoneNumber
) {
}
