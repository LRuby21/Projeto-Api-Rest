package br.com.project.portfolio.l_api_teste_10.config;


import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
   public OpenAPI customOpenAPI() {
        Contact contact = new Contact();
        contact.setName("Lucca Andrade Fernandes");
        contact.setEmail("Email@Gmail.com");

        return new OpenAPI().info(new Info().title("Api Rest")
                .description("Documento da API de cadastro").contact(contact).version("V2"));
    }

}