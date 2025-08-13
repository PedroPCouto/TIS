package br.pucminas_accmanager.accountmanager.services;

import br.pucminas_accmanager.accountmanager.exceptions.types.ClientNotFoundException;
import br.pucminas_accmanager.accountmanager.factories.BasicInfoFactory;
import br.pucminas_accmanager.accountmanager.mappers.ClientMapper;
import br.pucminas_accmanager.accountmanager.models.BasicInfo;
import br.pucminas_accmanager.accountmanager.models.Client;
import br.pucminas_accmanager.accountmanager.models.dtos.*;
import br.pucminas_accmanager.accountmanager.repositories.ClientRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.UUID;

@Service
public class ClientService {

    private final ClientRepository CLIENT_REPOSITORY;
    private final BasicInfoFactory BASIC_INFO_FACTORY;
    private final ClientMapper CLIENT_MAPPER;

    public ClientService(ClientRepository CLIENT_REPOSITORY, BasicInfoFactory BASIC_INFO_FACTORY) {
        this.CLIENT_REPOSITORY = CLIENT_REPOSITORY;
        this.BASIC_INFO_FACTORY = BASIC_INFO_FACTORY;
        this.CLIENT_MAPPER = new ClientMapper();
    }

    public boolean verifySupplierExistence(String name) {
        Optional<Client> clientOptional = CLIENT_REPOSITORY.getClientByCompany(name);
        return clientOptional.isPresent();
    }

    public Client createClient(ClientCreateDTO dto) {
        BasicInfo basic_info = BASIC_INFO_FACTORY.createObject(
                new BasicInfoDTO(null)
        );
        Client client_save = CLIENT_MAPPER.mapper(
                new ClientMapperDTO(dto, basic_info)
        );
        CLIENT_REPOSITORY.save(client_save);
        return client_save;
    }

    public Client updateClient(ClientUpdateDTO dto) throws NoSuchFieldException, IllegalAccessException {
        Optional<Client> clientOpt = CLIENT_REPOSITORY.findById(dto.id());
        if (clientOpt.isEmpty()) throw new ClientNotFoundException(dto.id().toString());
        Client client = clientOpt.get();
        client = CLIENT_MAPPER.fill(client, dto);
        CLIENT_REPOSITORY.save(client);
        return client;
    }

    public Client getClientByCompany(UUID clientId) {
        Optional<Client> clientOpt = CLIENT_REPOSITORY.findById(clientId);
        if (clientOpt.isEmpty()) throw new ClientNotFoundException(clientId.toString());
        return clientOpt.get();
    }
}
