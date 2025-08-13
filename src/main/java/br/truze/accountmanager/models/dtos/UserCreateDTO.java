package br.pucminas_accmanager.accountmanager.models.dtos;

public record UserCreateDTO(
        String username,
        String email,
        String password,
        String role
) {
}
