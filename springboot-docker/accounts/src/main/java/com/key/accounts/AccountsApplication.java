package com.key.accounts;

import io.swagger.v3.oas.annotations.ExternalDocumentation;
import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.info.License;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
@EnableJpaAuditing(auditorAwareRef = "auditAwareImpl")
@OpenAPIDefinition(
		info = @Info(
				title = "Accounts microservice REST API Documentation",
				description = "KeyBank Accounts microservice REST API Documentation",
				version = "v1",
				contact = @Contact(
						name = "KotiReddy Sareddy",
						email = "info@keysolutions.com",
						url = "https://www.keysolutions.com"
				),
				license = @License(
						name = "Apache 2.0",
						url = "https://www.keysolutions.com"
				)
		),
		externalDocs = @ExternalDocumentation(
				description =  "KeyBank Accounts microservice REST API Documentation",
				url = "https://www.keysolutions.com/swagger-ui.html"
		)
)
public class AccountsApplication {

	public static void main(String[] args) {
		SpringApplication.run(AccountsApplication.class, args);
	}

}
