package com.example.demo.service;

import java.io.ByteArrayOutputStream;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.itextpdf.text.Document;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.pdf.PdfWriter;

@Service
public class FacturaService {

    private final Map<Long, byte[]> facturas = new HashMap<>();
    private Long contador = 1L;

    public Long generarFactura(String cliente, Double total) {
        try {
            ByteArrayOutputStream out = new ByteArrayOutputStream();
            Document document = new Document();
            PdfWriter.getInstance(document, out);

            document.open();
            document.add(new Paragraph("FACTURA"));
            document.add(new Paragraph("Cliente: " + cliente));
            document.add(new Paragraph("Total: $" + total));
            document.add(new Paragraph("Fecha: " + LocalDate.now()));
            document.close();

            Long id = contador++;
            facturas.put(id, out.toByteArray());
            return id;

        } catch (Exception e) {
            throw new RuntimeException("Error generando factura");
        }
    }

    public byte[] obtenerFactura(Long id) {
        return facturas.get(id);
    }
}
