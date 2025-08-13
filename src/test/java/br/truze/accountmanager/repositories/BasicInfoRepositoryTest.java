package br.pucminas_accmanager.accountmanager.repositories;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import static org.junit.jupiter.api.Assertions.assertNotNull;

@DataJpaTest
public class BasicInfoRepositoryTest {

    @Autowired
    private BasicInfoRepository repository;

    @Test
    @DisplayName("Teste de existência")
    void createTest(){
        assertNotNull(repository);
    }

}
