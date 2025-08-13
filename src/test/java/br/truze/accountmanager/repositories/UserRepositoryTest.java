package br.pucminas_accmanager.accountmanager.repositories;

import br.pucminas_accmanager.accountmanager.TestUtils;
import br.pucminas_accmanager.accountmanager.models.User;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

@DataJpaTest
public class UserRepositoryTest {

    @Autowired
    private UserRepository repository;

    @Test
    @DisplayName("Teste de existência")
    void createTest(){
        assertNotNull(repository);
    }

    @Test
    @DisplayName("Teste para encontrar usuário criado anteriormente via email")
    void getUserTest(){

        User user = TestUtils.createUser();

        repository.save(user);

        Optional<User> user_find = repository.findUserByEmail(user.getEmail());

        assertTrue(user_find.isPresent());
    }

}
