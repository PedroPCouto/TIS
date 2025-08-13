package br.pucminas_accmanager.accountmanager;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class AccountManagerApplicationTests {

	//Não precisa de assert pois são arquivos de configurações, as beans irão falhar caso estejam erradas
	@Test
	@DisplayName("Carrega todas as 'beans' do sistema para injeção de depêndencia")
	void contextLoads() {
	}

}
