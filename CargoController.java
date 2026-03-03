package com.namir.logistech.controllers;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import java.util.List;
import java.util.Arrays;

@RestController
@RequestMapping("/api/v1/cargas")
public class CargoController {

    // Simula a busca de cargas integradas ao sistema WMS/SAP
    @GetMapping("/status/{trackingId}")
    public ResponseEntity<String> getCargoStatus(@PathVariable String trackingId) {
        
        System.out.println("Buscando carga no sistema SAP... ID: " + trackingId);
        
        if(trackingId.length() < 5) {
            return ResponseEntity.badRequest().body("ID de Rastreio Inválido.");
        }
        
        return ResponseEntity.ok("Carga " + trackingId + " - Status: EM TRÂNSITO PARA O PORTO");
    }

    @PostMapping("/telemetria")
    public ResponseEntity<String> receiveIoTData(@RequestBody String sensorData) {
        return ResponseEntity.ok("Dados de telemetria recebidos com sucesso.");
    }
}