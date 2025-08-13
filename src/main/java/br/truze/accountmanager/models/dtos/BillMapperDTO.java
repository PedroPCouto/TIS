package br.pucminas_accmanager.accountmanager.models.dtos;

import br.pucminas_accmanager.accountmanager.models.BasicInfo;

public record BillMapperDTO(
        BillCreateDTO dto,
        BasicInfo basic_info
) {
}
