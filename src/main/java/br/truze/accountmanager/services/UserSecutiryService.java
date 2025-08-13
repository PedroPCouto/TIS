package br.pucminas_accmanager.accountmanager.services;

import br.pucminas_accmanager.accountmanager.exceptions.types.UserNotFound;
import br.pucminas_accmanager.accountmanager.models.User;
import br.pucminas_accmanager.accountmanager.repositories.UserRepository;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;

import java.util.List;
import java.util.Optional;

public class UserSecutiryService implements UserDetailsService {

    private final UserRepository USER_REPOSITORY;

    public UserSecutiryService(UserRepository userRepository){
        this.USER_REPOSITORY = userRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String username) {

        Optional<User> user_optional = USER_REPOSITORY.findUserByEmail(username);

        if(user_optional.isEmpty()) throw new UserNotFound("Usuário não exsite: " + username);

        User user = user_optional.get();

        List<GrantedAuthority> authorities = List.of(
                new SimpleGrantedAuthority("ROLE_" + user.getId())
        );

        return new org.springframework.security.core.userdetails.User(
            user.getEmail(),
            user.getPassword(),
            authorities
        );
    }
}
