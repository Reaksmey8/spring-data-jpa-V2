package co.istad.reaksmey.ecommerce.features.auth.dto;

import lombok.Builder;

@Builder
public record RegisterResponse(
        String keycloakId,
        String username,
        String email,
        String firstName,
        String lastName,
        String gender,
        String biography,
        String phoneNumber
) {
}
