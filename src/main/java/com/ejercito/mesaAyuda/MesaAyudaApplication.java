package com.ejercito.mesaAyuda;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@EnableJpaRepositories
public class MesaAyudaApplication {

	public static void main(String[] args) {
		SpringApplication.run(MesaAyudaApplication.class, args);
	}

}
