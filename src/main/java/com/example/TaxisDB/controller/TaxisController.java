package com.example.TaxisDB.controller;

import com.example.TaxisDB.dto.TaxisRequestDTO;
import com.example.TaxisDB.dto.TaxisResponseDTO;
import com.example.TaxisDB.service.TaxisService;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/taxis")
@CrossOrigin("*")
public class TaxisController {

    private final TaxisService taxiService;

    public TaxisController(TaxisService taxiService) {
        this.taxiService = taxiService;
    }

    @GetMapping
    public List<TaxisResponseDTO> getAllTaxis() {
        return taxiService.getAllTaxis();
    }

    @GetMapping("/{id}")
    public TaxisResponseDTO getTaxiById(@PathVariable Integer id) {
        return taxiService.getTaxiById(id);
    }

    @PostMapping
    public TaxisResponseDTO createTaxi(@RequestBody TaxisRequestDTO request) {
        return taxiService.createTaxi(request);
    }

    @PutMapping("/{id}")
    public TaxisResponseDTO updateTaxi(@PathVariable Integer id,
                                       @RequestBody TaxisRequestDTO request) {
        return taxiService.updateTaxi(id, request);
    }

    @DeleteMapping("/{id}")
    public String deleteTaxi(@PathVariable Integer id) {
        taxiService.deleteTaxi(id);
        return "Taxi eliminado con éxito.";
    }
}
