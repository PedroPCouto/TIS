package br.pucminas_accmanager.accountmanager.services;

import br.pucminas_accmanager.accountmanager.exceptions.types.EmailAlreadyExistsException;
import br.pucminas_accmanager.accountmanager.factories.BasicInfoFactory;
import br.pucminas_accmanager.accountmanager.mappers.UserMapper;
import br.pucminas_accmanager.accountmanager.models.BasicInfo;
import br.pucminas_accmanager.accountmanager.models.User;
import br.pucminas_accmanager.accountmanager.models.dtos.BasicInfoDTO;
import br.pucminas_accmanager.accountmanager.models.dtos.UserCreateDTO;
import br.pucminas_accmanager.accountmanager.models.dtos.UserMapperDTO;
import br.pucminas_accmanager.accountmanager.repositories.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
public class UserService {

    private final UserRepository USER_REPOSITORY;
    private final BasicInfoFactory BASIC_INFO_FACTORY;
    private final UserMapper USER_MAPPER;

    public UserService(UserRepository userRepository, BasicInfoFactory basicInfoFactory){
        this.USER_REPOSITORY = userRepository;
        this.BASIC_INFO_FACTORY = basicInfoFactory;
        this.USER_MAPPER = new UserMapper();
    }

    @Transactional
    public User createUser(UserCreateDTO dto){

        Optional<User> user_optional = USER_REPOSITORY.findUserByEmail(dto.email());

        if(user_optional.isPresent()) throw new EmailAlreadyExistsException(dto.email());

        BasicInfo basic_info = BASIC_INFO_FACTORY.createObject(
            new BasicInfoDTO(null)
        );

        User user_save = USER_MAPPER.mapper(
            new UserMapperDTO(dto, basic_info)
        );

        user_save.fillBasicInfo(basic_info);

        USER_REPOSITORY.save(user_save);

        return user_save;
    }
}
