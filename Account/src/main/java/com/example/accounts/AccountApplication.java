package com.example.accounts;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;
import org.springframework.web.service.registry.ImportHttpServices;

import com.example.accounts.dto.AccountsContactInfoDto;
import com.example.accounts.service.client.CardsClient;
import com.example.accounts.service.client.LoansClient;

import io.swagger.v3.oas.annotations.ExternalDocumentation;
import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.info.License;

@SpringBootApplication
@EnableFeignClients
//@ImportHttpServices(group="loans", types=LoansClient.class)
//@ImportHttpServices(group="cards", types=CardsClient.class)
@EnableJpaAuditing(auditorAwareRef = "auditAwareImpl")
@EnableConfigurationProperties(AccountsContactInfoDto.class)
@OpenAPIDefinition(
		info = @Info(
				title = "Accounts microservice REST API Documentation",
				description = "Anubhav's Account Microservice Project",
				version = "v1",
				contact = @Contact(
						name="Anubhav Kundu",
						email="akundu.anp@gmail.com",
						url="www.tcs.com"
				),
				license = @License(
						name="Apache 2.0",
						url="www.tcs.com"
				)			
				
		),
		externalDocs = @ExternalDocumentation(
				 description = "Anubhav's Accounts microservice REST API Documentation",
				 url="http://localhost:8080/swagger-ui/index.html"
				)
)
public class AccountApplication {

	public static void main(String[] args) {
		
		//docker run -p 3307:3306 --name accountsdb -e MYSQL_ROOT_PASSWORD=root -e MYSQL_DATABASE=accountsdb -d mysql:latest
		//docker logs accountsdb
		SpringApplication.run(AccountApplication.class, args);
	}

}
