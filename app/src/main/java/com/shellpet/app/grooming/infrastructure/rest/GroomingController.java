// infrastructure/rest/GroomingController.java
package com.shellpet.app.grooming.infrastructure.rest;

import com.shellpet.app.grooming.application.dto.FichaGroomingRespuestaDTO;
import com.shellpet.app.grooming.application.dto.RegistrarFichaGroomingDTO;
import com.shellpet.app.grooming.application.usecase.CambiarEstadoGroomingUseCase;
import com.shellpet.app.grooming.application.usecase.ConsultarHistorialGroomingUseCase;
import com.shellpet.app.grooming.application.usecase.RegistrarIngresoGroomingUseCase;


import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity
;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/grooming")
@CrossOrigin(origins = "http://localhost:5173")
public class GroomingController {

    private final RegistrarIngresoGroomingUseCase registrarIngresoUseCase;
    private final CambiarEstadoGroomingUseCase cambiarEstadoUseCase;
    private final ConsultarHistorialGroomingUseCase consultarHistorialUseCase;

    public GroomingController(RegistrarIngresoGroomingUseCase registrarIngresoUseCase,
                              CambiarEstadoGroomingUseCase cambiarEstadoUseCase,
                              ConsultarHistorialGroomingUseCase consultarHistorialUseCase) {
        this.registrarIngresoUseCase = registrarIngresoUseCase;
        this.cambiarEstadoUseCase = cambiarEstadoUseCase;
        this.consultarHistorialUseCase = consultarHistorialUseCase;
    }

    @PostMapping("/ingreso")
    public ResponseEntity<FichaGroomingRespuestaDTO> registrarIngreso(@Valid @RequestBody RegistrarFichaGroomingDTO dto) {
        FichaGroomingRespuestaDTO respuesta = registrarIngresoUseCase.ejecutar(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(respuesta);
    }

    @PutMapping("/{id}/estado")
    public ResponseEntity<FichaGroomingRespuestaDTO> avanzarEstado(@PathVariable Long id, @RequestParam String accion) {
        FichaGroomingRespuestaDTO respuesta = cambiarEstadoUseCase.avanzarEstado(id, accion);
        return ResponseEntity.ok(respuesta);
    }

    @GetMapping("/historial/mascota/{mascotaId}")
    public ResponseEntity<List<FichaGroomingRespuestaDTO>> consultarHistorial(@PathVariable Long mascotaId) {
        List<FichaGroomingRespuestaDTO> historial = consultarHistorialUseCase.ejecutar(mascotaId);
        return ResponseEntity.ok(historial);
    }
    }