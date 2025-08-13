package br.pucminas_accmanager.accountmanager.services;

import br.pucminas_accmanager.accountmanager.TestUtils;
import br.pucminas_accmanager.accountmanager.exceptions.types.EmailAlreadyExistsException;
import br.pucminas_accmanager.accountmanager.factories.BasicInfoFactory;
import br.pucminas_accmanager.accountmanager.models.BasicInfo;
import br.pucminas_accmanager.accountmanager.models.User;
import br.pucminas_accmanager.accountmanager.models.dtos.UserCreateDTO;
import br.pucminas_accmanager.accountmanager.repositories.BasicInfoRepository;
import br.pucminas_accmanager.accountmanager.repositories.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class UserServiceTest {

    @InjectMocks
    private UserService service;

    @Mock
    private UserRepository userRepository;

    @Mock
    private BasicInfoFactory factory;

    @Test
    void createUserSuccess(){

        User user_mock = TestUtils.createUser();

        BasicInfo basicInfo = TestUtils.createBasicInfoWithUser();

        when(userRepository.save(any(User.class))).thenReturn(user_mock);
        when(userRepository.findUserByEmail(any())).thenReturn(Optional.empty());
        when(factory.createObject(any())).thenReturn(basicInfo);

        UserCreateDTO dto = TestUtils.createUserCreateDTO();

        User user = service.createUser(dto);

        assertNotNull(user);
    }

    @Test
    void createUserFail(){

        when(userRepository.findUserByEmail(any())).thenReturn(Optional.of(TestUtils.createUser()));

        UserCreateDTO dto = TestUtils.createUserCreateDTO();

        EmailAlreadyExistsException thrown = assertThrows(
                EmailAlreadyExistsException.class,
                () -> service.createUser(dto)
        );
    }
}
