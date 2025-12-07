package com.example.TaxisDB.exception;

public class TaxisNotFoundException extends RuntimeException {

    public TaxisNotFoundException(Integer id) {
        super("Taxi con ID " + id + " no encontrado.");
    }

    public TaxisNotFoundException(String message) {
        super(message);
   }
}
