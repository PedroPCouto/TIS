package br.pucminas_accmanager.accountmanager.models.dtos;

import br.pucminas_accmanager.accountmanager.models.User;

public record BasicInfoDTO(
        User user_creator
) {
}
