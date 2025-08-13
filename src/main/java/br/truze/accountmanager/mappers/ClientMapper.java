package br.pucminas_accmanager.accountmanager.mappers;

import br.pucminas_accmanager.accountmanager.models.Client;
import br.pucminas_accmanager.accountmanager.models.dtos.ClientMapperDTO;
import br.pucminas_accmanager.accountmanager.models.dtos.ClientUpdateDTO;

import java.lang.reflect.Field;


public class ClientMapper implements IMapper<ClientMapperDTO, Client>{


    @Override
    public Client mapper(ClientMapperDTO input) {
        return new Client(input.dto()).fillBasicInfo(input.info());
    }

    public Client fill(Client client, ClientUpdateDTO dto) throws NoSuchFieldException, IllegalAccessException {
        for(Field nameField : Client.class.getDeclaredFields()) {
            Field nameFieldDTO = ClientUpdateDTO.class.getDeclaredField(nameField.getName());
            if(nameFieldDTO.get(dto) != null) {
                nameField.setAccessible(true);
                nameFieldDTO.setAccessible(true);
                nameField.set(client, nameFieldDTO.get(dto));
            }
        }
        return client;
    }
}
