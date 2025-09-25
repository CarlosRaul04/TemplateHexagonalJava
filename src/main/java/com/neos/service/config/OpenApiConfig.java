package com.neos.service.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.models.ExternalDocumentation;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;

// Clase de configuración para personalizar la documentación OpenAPI (Swagger).
@Configuration
public class OpenApiConfig {

  @Bean
  public OpenAPI springShopOpenAPI() {
    return new OpenAPI()
        .info(new Info().title("API de Gestión de Planes de Usuario")
            .description("Microservicio para la gestión de usuarios y sus planes (Basic, Premium, Enterprise). " +
                "Demostración de arquitectura hexagonal y control de acceso basado en planes.")
            .version("v0.0.1")
            .license(new License().name("Apache 2.0").url("http://springdoc.org")))
        .externalDocs(new ExternalDocumentation()
            .description("Documentación de la propuesta de arquitectura")
            .url("https://example.com/docs")); // Puedes cambiar esto a una URL de documentación real
  }
}