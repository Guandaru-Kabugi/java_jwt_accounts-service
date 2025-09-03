package com.learning2.accounts_jwt;

import io.swagger.v3.oas.annotations.ExternalDocumentation;
import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.info.License;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
@EnableJpaAuditing(auditorAwareRef = "auditorAwareImpl")
@OpenAPIDefinition(
		info = @Info(title = "Accounts Microservice API Documentation",
				description = "Accounts and Customers Microservice Rest API Documentation",
				version = "1.0",
				contact = @Contact(

						name = "Alex Kabugi",
						email = "kabugi96@gmail.com"

				),
				license = @License(
						name = "Apache 2.0",
						url = "http://www.apache.org/licenses/LICENSE-2.0"
				)
		),
		externalDocs = @ExternalDocumentation(
				url = "https://example.com",
				description = "Find more information"
		)
)
public class AccountsJwtApplication {

	public static void main(String[] args) {
		SpringApplication.run(AccountsJwtApplication.class, args);
	}

}
