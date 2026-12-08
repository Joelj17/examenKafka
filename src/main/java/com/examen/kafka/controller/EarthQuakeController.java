package com.examen.kafka.controller;

import com.examen.kafka.services.EarthQuakeService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Optional;

@RestController
@RequestMapping("/api/")
public class EarthQuakeController {
    private final EarthQuakeService earthQuakeService;
    public EarthQuakeController(EarthQuakeService earthQuakeService) {
        this.earthQuakeService = earthQuakeService;
    }
    @GetMapping("")
    public ResponseEntity<String> find() {
        //return ResponseEntity.of(seguimientoService.findById(principalId));
        return ResponseEntity.of(
                Optional.ofNullable(earthQuakeService.obtenerEarthQuakes())
        );
    }
}
