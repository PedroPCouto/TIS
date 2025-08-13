package br.pucminas_accmanager.accountmanager.mappers;

import br.pucminas_accmanager.accountmanager.models.User;
import br.pucminas_accmanager.accountmanager.models.dtos.UserMapperDTO;

public class UserMapper implements IMapper<UserMapperDTO, User> {
    @Override
    public User mapper(UserMapperDTO input) {
        return new
            User(input.dto()).
            fillBasicInfo(input.basic_info())
        ;
    }
}
