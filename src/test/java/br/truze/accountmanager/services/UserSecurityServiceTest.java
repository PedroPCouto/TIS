package br.pucminas_accmanager.accountmanager.services;

import br.pucminas_accmanager.accountmanager.TestUtils;
import br.pucminas_accmanager.accountmanager.exceptions.types.UserNotFound;
import br.pucminas_accmanager.accountmanager.models.User;
import br.pucminas_accmanager.accountmanager.models.dtos.UserCreateDTO;
import br.pucminas_accmanager.accountmanager.repositories.UserRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class UserSecurityServiceTest {

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private UserSecutiryService service;

    @Test
    void loadUserFail(){

        when(userRepository.findUserByEmail(any())).thenReturn(Optional.empty());

        UserNotFound thrown = assertThrows(
                UserNotFound.class,
                () -> service.loadUserByUsername("")
        );
    }

    @Test
    void loadUserSuccess(){

        User user = TestUtils.createUser();

        when(userRepository.findUserByEmail(any())).thenReturn(Optional.of(user));

        UserDetails user_details = service.loadUserByUsername(user.getEmail());

        assertNotNull(user_details);
    }
}
