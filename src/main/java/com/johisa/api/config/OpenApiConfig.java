package com.johisa.api.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {
  @Bean
  public OpenAPI johisaOpenAPI() {
    return new OpenAPI().info(new Info()
      .title("JOHISA API — EV02 (JPA/PostgreSQL)")
      .description("Backend de Variedades JOHISA con módulos Auth, Products y Categories.")
      .version("1.0.0-ev02"));
  }
}
