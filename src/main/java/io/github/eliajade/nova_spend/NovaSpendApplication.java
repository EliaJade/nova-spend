package io.github.eliajade.nova_spend;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(exclude = {
	    org.springframework.cloud.function.context.config.ContextFunctionCatalogAutoConfiguration.class
	})
public class NovaSpendApplication {

	public static void main(String[] args) {
		SpringApplication.run(NovaSpendApplication.class, args);
	}

}
