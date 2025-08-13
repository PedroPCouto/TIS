package br.pucminas_accmanager.accountmanager.models.dtos;

import br.pucminas_accmanager.accountmanager.models.BasicInfo;

public record ClientMapperDTO(
        ClientCreateDTO dto,
        BasicInfo info
) {
}
