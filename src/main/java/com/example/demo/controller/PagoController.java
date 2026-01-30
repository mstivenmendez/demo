package com.example.demo.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.service.PagoService;

@RestController
@RequestMapping("/pagos")
public class PagoController {

    private final PagoService pagoService;

    public PagoController(PagoService pagoService) {
        this.pagoService = pagoService;
    }

    @PostMapping("/pagar")
    public ResponseEntity<Long> pagar() {
        String cliente = "Juan Pérez";
        Double total = 150.0;
    
        Long facturaId = pagoService.procesarPago(cliente, total);
    
        return ResponseEntity.ok(facturaId);
    }
    
}

