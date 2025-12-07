package com.example.TaxisDB.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Column;

@Entity
@Table(name = "Taxis")
public class Taxis {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "TaxiID")
    private Integer taxiId;

    @Column(name = "Taxinumber", nullable = false, length = 20)
    private String taxiNumber;

    @Column(name = "Marca", nullable = false, length = 50)
    private String marca;

    @Column(name = "Modelo", nullable = false, length = 50)
    private String modelo;

    @Column(name = "Anio", nullable = false)
    private int anio;

    @Column(name = "Placas", nullable = false, length = 20)
    private String placas;

    @Column(name = "Color", length = 30)
    private String color;

    @Column(name = "Estado", length = 20)
    private String estado = "Activo";

   //SETTER YY GETTER 

    public Integer getTaxiId() {
        return taxiId;
    }

    public void setTaxiId(Integer taxiId) {
        this.taxiId = taxiId;
    }

    public String getTaxiNumber() {
        return taxiNumber;
    }

    public void setTaxiNumber(String taxiNumber) {
        this.taxiNumber = taxiNumber;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public int getAnio() {
        return anio;
    }

    public void setAnio(int anio) {
        this.anio = anio;
    }

    public String getPlacas() {
        return placas;
    }

    public void setPlacas(String placas) {
        this.placas = placas;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
}
