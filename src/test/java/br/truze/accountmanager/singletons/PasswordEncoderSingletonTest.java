package br.pucminas_accmanager.accountmanager.singletons;

import org.junit.jupiter.api.Test;
import org.springframework.security.crypto.password.PasswordEncoder;

import static org.junit.jupiter.api.Assertions.assertNotNull;

public class PasswordEncoderSingletonTest {

    @Test
    void getEncoder(){

        PasswordEncoder encoder = PasswordEncoderSingleton.getInstance();

        assertNotNull(encoder);
    }

}
