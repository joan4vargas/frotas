package com.example.frotas.controller;

import com.example.frotas.service.GpsServiceFacade;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/gps")
public class GpsController {

    private final GpsServiceFacade facade;

    public GpsController(GpsServiceFacade facade) {
        this.facade = facade;
    }

    @GetMapping("/{provedor}/{placa}")
    public Map<String, String> localizar(
            @PathVariable String provedor,
            @PathVariable String placa
    ) {
        return Map.of("resultado", facade.localizar(provedor, placa));
    }
}