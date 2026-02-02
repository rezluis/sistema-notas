package com.sistema_notas.sistema_notas;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
@EnableJpaAuditing
public class SistemaNotasApplication {

	public static void main(String[] args) {
		SpringApplication.run(SistemaNotasApplication.class, args);
	}

}
