package com.alanlacan.RepuestosAutomotrices;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class GestionDeRepuestosAutomotricesApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(GestionDeRepuestosAutomotricesApplication.class, args);
	}

    @Override
    public void run(String... args) throws Exception {
        System.out.println("API Funcionando para la gestión de ventas de respuestos Automotrices");
    }
}
