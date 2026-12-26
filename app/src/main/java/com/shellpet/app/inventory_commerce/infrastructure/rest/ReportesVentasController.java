package com.shellpet.app.inventory_commerce.infrastructure.rest;

import com.shellpet.app.inventory_commerce.application.dto.ReporteVentasDTO;
import com.shellpet.app.inventory_commerce.application.service.AnalisisVentasService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/reportes")
@CrossOrigin(origins = "http://localhost:5173", allowedHeaders = "*", methods = {RequestMethod.GET, RequestMethod.POST, RequestMethod.PUT, RequestMethod.DELETE, RequestMethod.OPTIONS})
public class ReportesVentasController {

    private final AnalisisVentasService analisisVentasService;

    public ReportesVentasController(AnalisisVentasService analisisVentasService) {
        this.analisisVentasService = analisisVentasService;
    }

    @GetMapping("/productos-estrella")
    public ResponseEntity<List<ReporteVentasDTO>> obtenerProductosMasVendidos() {
        List<ReporteVentasDTO> reporte = analisisVentasService.obtenerProductosMasVendidos();
        return ResponseEntity.ok(reporte);
    }
}