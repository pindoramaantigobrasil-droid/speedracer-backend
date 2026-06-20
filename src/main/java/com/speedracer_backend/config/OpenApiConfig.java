package com.speedracer_backend.config;

import io.swagger.v3.oas.models.ExternalDocumentation;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI customOpenAPI() {

        return new OpenAPI()

                .info(new Info()
                        .title("SpeedRacer API")
                        .description("API REST para gerenciamento de veículos da concessionária SpeedRacer.")
                        .version("1.0.0")
                        .contact(new Contact()
                                .name("Equipe SpeedRacer")
                                .email("contato@speedracer.com")))

                .externalDocs(new ExternalDocumentation()
                        .description("Documentação da API")
                        .url("https://github.com"));
    }
}