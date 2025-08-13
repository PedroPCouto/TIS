package br.pucminas_accmanager.accountmanager.models.dtos;

import java.util.UUID;

public record ClientUpdateDTO(
        String company,
        String identifier,
        String address,
        UUID id
) {
}
