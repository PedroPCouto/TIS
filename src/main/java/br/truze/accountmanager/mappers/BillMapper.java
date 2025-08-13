package br.pucminas_accmanager.accountmanager.mappers;

import br.pucminas_accmanager.accountmanager.models.Bill;
import br.pucminas_accmanager.accountmanager.models.User;
import br.pucminas_accmanager.accountmanager.models.dtos.BillMapperDTO;

import java.util.UUID;

public class BillMapper implements IMapper<BillMapperDTO, Bill> {

    @Override
    public Bill mapper(BillMapperDTO input) {
        return new Bill(input.dto()).fillBasicInfo(input.basic_info());
    }
}
