package br.pucminas_accmanager.accountmanager.configurations;

import br.pucminas_accmanager.accountmanager.factories.BasicInfoFactory;
import br.pucminas_accmanager.accountmanager.models.User;
import br.pucminas_accmanager.accountmanager.models.dtos.UserCreateDTO;
import br.pucminas_accmanager.accountmanager.repositories.BasicInfoRepository;
import br.pucminas_accmanager.accountmanager.repositories.UserRepository;
import br.pucminas_accmanager.accountmanager.services.UserSecutiryService;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.OpenAPI;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;

@Configuration
@Order(Ordered.HIGHEST_PRECEDENCE)
public class Beans {

    @Bean
    public BasicInfoFactory basicInfoFactory(BasicInfoRepository basicInfoRepository){
        return new BasicInfoFactory(basicInfoRepository);
    }

    @Bean
    public UserSecutiryService userSecutiryService(UserRepository userRepository){

        userRepository.save(new User(
                new UserCreateDTO("pedro", "pedro@gmail.com", "123456", "teste")
        ));

        return new UserSecutiryService(userRepository);
    }

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("API pucminas_accmanager Account Manager")
                        .version("1.0")
                        .description("Documentação da API de conexão ao sistema de Account Manager"));
    }
}
