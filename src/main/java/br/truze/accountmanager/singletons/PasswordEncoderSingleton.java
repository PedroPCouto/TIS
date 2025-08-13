package br.pucminas_accmanager.accountmanager.singletons;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

public class PasswordEncoderSingleton {

    private static PasswordEncoder ENCODER;

    public static PasswordEncoder getInstance(){

        if(ENCODER == null) ENCODER = new BCryptPasswordEncoder();

        return ENCODER;
    }

}
