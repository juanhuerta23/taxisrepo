package com.example.TaxisDB.service;

import com.example.TaxisDB.dto.TaxisRequestDTO;
import com.example.TaxisDB.dto.TaxisResponseDTO;
import com.example.TaxisDB.mapper.TaxisMapper;
import com.example.TaxisDB.model.Taxis;
import com.example.TaxisDB.repository.TaxisRepository;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaxisService {

    private final TaxisRepository taxisRepository;
    private final TaxisMapper mapper;

    public TaxisService(TaxisRepository taxisRepository, TaxisMapper mapper) {
        this.taxisRepository = taxisRepository;
        this.mapper = mapper;
    }

    public List<TaxisResponseDTO> getAllTaxis() {
        return taxisRepository.findAll()
                .stream()
                .map(mapper::toDTO)
                .toList();
    }

    public TaxisResponseDTO getTaxiById(Integer id) {
        Taxis taxi = taxisRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Taxi no encontrado con ID: " + id));

        return mapper.toDTO(taxi);
    }

    public TaxisResponseDTO createTaxi(TaxisRequestDTO dto) {
        Taxis taxi = mapper.toEntity(dto);
        return mapper.toDTO(taxisRepository.save(taxi));
    }

    public TaxisResponseDTO updateTaxi(Integer id, TaxisRequestDTO dto) {
        Taxis existingTaxi = taxisRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Taxi no encontrado con ID: " + id));

        mapper.updateEntity(existingTaxi, dto);

        return mapper.toDTO(taxisRepository.save(existingTaxi));
    }

    public void deleteTaxi(Integer id) {
        taxisRepository.deleteById(id);
    }
}
