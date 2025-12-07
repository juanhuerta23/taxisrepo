package com.example.TaxisDB;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class TaxisDbApplication {

	public static void main(String[] args) {
		SpringApplication.run(TaxisDbApplication.class, args);
	}

}

/* CREATE TABLE Taxis (
        TaxiID SERIAL PRIMARY KEY,
    TaxiNumber VARCHAR(20) NOT NULL UNIQUE,
    Marca VARCHAR(50) NOT NULL,
    Modelo VARCHAR(50) NOT NULL,
    Anio INT NOT NULL,
    Placas VARCHAR(20) NOT NULL,
    Color VARCHAR(30),
    Estado VARCHAR(20) DEFAULT 'Activo'
);*/

