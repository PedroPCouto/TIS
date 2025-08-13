package br.pucminas_accmanager.accountmanager.services;

import br.pucminas_accmanager.accountmanager.exceptions.types.EmailAlreadyExistsException;
import br.pucminas_accmanager.accountmanager.exceptions.types.SupplierNotFound;
import br.pucminas_accmanager.accountmanager.factories.BasicInfoFactory;
import br.pucminas_accmanager.accountmanager.mappers.BillMapper;
import br.pucminas_accmanager.accountmanager.models.BasicInfo;
import br.pucminas_accmanager.accountmanager.models.Bill;
import br.pucminas_accmanager.accountmanager.models.User;
import br.pucminas_accmanager.accountmanager.models.dtos.BasicInfoDTO;
import br.pucminas_accmanager.accountmanager.models.dtos.BillCreateDTO;
import br.pucminas_accmanager.accountmanager.models.dtos.BillMapperDTO;
import br.pucminas_accmanager.accountmanager.models.dtos.UserMapperDTO;
import br.pucminas_accmanager.accountmanager.repositories.BillRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
public class BillService {

    private final BillRepository BILL_REPOSITORY;
    private final BillMapper BILL_MAPPER;
    private final ClientService CLIENT_SERVICE;
    private final BasicInfoFactory BASIC_INFO_FACTORY;

    public BillService(BillRepository BILL_REPOSITORY, ClientService clienteService, BasicInfoFactory basicInfoFactory) {
        this.BILL_REPOSITORY = BILL_REPOSITORY;
        this.BILL_MAPPER = new BillMapper();
        this.CLIENT_SERVICE = clienteService;
        this.BASIC_INFO_FACTORY = basicInfoFactory;
    }

    @Transactional
    public Bill createBill(BillCreateDTO dto) {

        if(CLIENT_SERVICE.verifySupplierExistence(dto.supplier_name())) throw new SupplierNotFound(dto.supplier_name());

        BasicInfo basic_info = BASIC_INFO_FACTORY.createObject(
                new BasicInfoDTO(null)
        );

        Bill bill_save = BILL_MAPPER.mapper(
                new BillMapperDTO(dto, basic_info)
        );
        BILL_REPOSITORY.save(bill_save);
        return bill_save;
    }
}
