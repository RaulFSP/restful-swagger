/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package io.github.restful_swagger.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;

/**
 *
 * @author usuario
 */
@Configuration
public class OpenApiConfig {

    @Bean
    OpenAPI opeanApi() {
        return new OpenAPI().info(
                new Info().title("API atividade Swagger")
                        .description("Aplição voltada para o ensino de documentação pelo swagger")
                        .version("1.0")
                        .contact(
                                new Contact().name("RaulFSP")
                                        .url("https://github.com/RaulFSP")
                        )
        );

    }
}
