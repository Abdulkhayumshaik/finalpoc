package com.cg.example.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;

@Configuration
public class SwaggerConifg {


    @Bean
    OpenAPI cusomerOpenApi() {
		return new OpenAPI()
				.info(new Info()
						.title("Business management API")
						.version("1.0")
						.description("API Documents for business"))
						.addSecurityItem(new SecurityRequirement().addList("Bearer Authentication"))
						.components(new io.swagger.v3.oas.models.Components()
								.addSecuritySchemes("Bearer Authinication", new SecurityScheme()
										.name("Authrozation")
										.type(SecurityScheme.Type.HTTP)
										.scheme("bearer")
										.bearerFormat("JWT")
										.in(SecurityScheme.In.HEADER)
										.description("Enter Jwt token starting with bearer")
										
						)
					);
	}

}
