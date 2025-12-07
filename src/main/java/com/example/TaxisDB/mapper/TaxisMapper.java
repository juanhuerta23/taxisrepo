package com.example.TaxisDB.mapper;

import com.example.TaxisDB.dto.TaxisRequestDTO;
import com.example.TaxisDB.dto.TaxisResponseDTO;
import com.example.TaxisDB.model.Taxis;
import org.springframework.stereotype.Component;

@Component
public class TaxisMapper {

    public Taxis toEntity(TaxisRequestDTO dto) {
        Taxis taxi = new Taxis();
        taxi.setTaxiNumber(dto.getTaxiNumber());
        taxi.setMarca(dto.getMarca());
        taxi.setModelo(dto.getModelo());
        taxi.setAnio(dto.getAnio());
        taxi.setPlacas(dto.getPlacas());
        taxi.setColor(dto.getColor());
        taxi.setEstado(dto.getEstado());
        return taxi;
    }

    public TaxisResponseDTO toDTO(Taxis taxi) {
        TaxisResponseDTO dto = new TaxisResponseDTO();
        dto.setTaxiId(taxi.getTaxiId());
        dto.setTaxiNumber(taxi.getTaxiNumber());
        dto.setMarca(taxi.getMarca());
        dto.setModelo(taxi.getModelo());
        dto.setAnio(taxi.getAnio());
        dto.setPlacas(taxi.getPlacas());
        dto.setColor(taxi.getColor());
        dto.setEstado(taxi.getEstado());
        return dto;
    }

    public void updateEntity(Taxis existing, TaxisRequestDTO dto) {
        existing.setTaxiNumber(dto.getTaxiNumber());
        existing.setMarca(dto.getMarca());
        existing.setModelo(dto.getModelo());
        existing.setAnio(dto.getAnio());
        existing.setPlacas(dto.getPlacas());
        existing.setColor(dto.getColor());
        existing.setEstado(dto.getEstado());
    }
}
