package com.example.demo.service;

import org.springframework.stereotype.Service;

@Service
public class PagoService {

    private final FacturaService facturaService;

    public PagoService(FacturaService facturaService) {
        this.facturaService = facturaService;
    }

    /**
     * Procesa un pago y genera factura si es válido.
     *
     * @param cliente Nombre del cliente
     * @param total   Monto del pago
     * @return id de la factura generada
     */
    public Long procesarPago(String cliente, Double total) {

        // --- Simulación de pago ---
        boolean pagoValido = true; // Aquí podrías integrar Stripe, PayPal, etc.

        if (!pagoValido) {
            throw new RuntimeException("Pago no válido");
        }

        // --- Genera la factura PDF ---
        Long facturaId = facturaService.generarFactura(cliente, total);

        return facturaId;
    }
}
