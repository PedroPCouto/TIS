package br.pucminas_accmanager.accountmanager.models.dtos;

public record ClientCreateDTO(
        String company,
        String identifier,
        String address
) {
}
