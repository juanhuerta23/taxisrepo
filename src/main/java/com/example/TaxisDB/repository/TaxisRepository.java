package com.example.TaxisDB.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.example.TaxisDB.model.Taxis;

@Repository
public interface TaxisRepository extends JpaRepository<Taxis, Integer> {

    //AGREGAR CONSULTAS PERSONALIZADAS 
    Taxis findByTaxiNumber(String taxiNumber);
}
