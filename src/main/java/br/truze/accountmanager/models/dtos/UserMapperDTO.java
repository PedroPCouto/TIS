package br.pucminas_accmanager.accountmanager.models.dtos;

import br.pucminas_accmanager.accountmanager.models.BasicInfo;

public record UserMapperDTO(
        UserCreateDTO dto,
        BasicInfo basic_info
) {
}
