package com.example.TaxisDB.dto;

public class TaxisResponseDTO {

    private Integer taxiId;
    private String taxiNumber;
    private String marca;
    private String modelo;
    private int anio;
    private String placas;
    private String color;
    private String estado;

    public Integer getTaxiId() { return taxiId; }
    public void setTaxiId(Integer taxiId) { this.taxiId = taxiId; }

    public String getTaxiNumber() { return taxiNumber; }
    public void setTaxiNumber(String taxiNumber) { this.taxiNumber = taxiNumber; }

    public String getMarca() { return marca; }
    public void setMarca(String marca) { this.marca = marca; }

    public String getModelo() { return modelo; }
    public void setModelo(String modelo) { this.modelo = modelo; }

    public int getAnio() { return anio; }
    public void setAnio(int anio) { this.anio = anio; }

    public String getPlacas() { return placas; }
    public void setPlacas(String placas) { this.placas = placas; }

    public String getColor() { return color; }
    public void setColor(String color) { this.color = color; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
}
