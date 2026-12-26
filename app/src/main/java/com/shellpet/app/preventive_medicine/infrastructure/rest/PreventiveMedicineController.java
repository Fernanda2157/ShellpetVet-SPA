package com.shellpet.app.preventive_medicine.infrastructure.rest;

import com.shellpet.app.preventive_medicine.application.dto.*;
import com.shellpet.app.preventive_medicine.application.usecase.*;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/medicina-preventiva")
@CrossOrigin(origins = "http://localhost:5173")
public class PreventiveMedicineController {

    private final AplicarVacunaUseCase aplicarVacunaUseCase;
    private final ConsultarCarnetVacunasUseCase consultarCarnetVacunasUseCase;
    private final AplicarDesparasitacionUseCase aplicarDesparasitacionUseCase;
    private final AplicarVitaminizacionUseCase aplicarVitaminizacionUseCase;
    private final ConsultarCarnetIntegralUseCase consultarCarnetIntegralUseCase;

    public PreventiveMedicineController(AplicarVacunaUseCase aplicarVacunaUseCase,
                                        ConsultarCarnetVacunasUseCase consultarCarnetVacunasUseCase,
                                        AplicarDesparasitacionUseCase aplicarDesparasitacionUseCase,
                                        AplicarVitaminizacionUseCase aplicarVitaminizacionUseCase,
                                        ConsultarCarnetIntegralUseCase consultarCarnetIntegralUseCase) {
        this.aplicarVacunaUseCase = aplicarVacunaUseCase;
        this.consultarCarnetVacunasUseCase = consultarCarnetVacunasUseCase;
        this.aplicarDesparasitacionUseCase = aplicarDesparasitacionUseCase;
        this.aplicarVitaminizacionUseCase = aplicarVitaminizacionUseCase;
        this.consultarCarnetIntegralUseCase = consultarCarnetIntegralUseCase;
    }

    @PostMapping("/vacunas")
    public ResponseEntity<VacunaRespuestaDTO> aplicarVacuna(@Valid @RequestBody AplicarVacunaDTO dto) {
        VacunaRespuestaDTO respuesta = aplicarVacunaUseCase.ejecutar(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(respuesta);
    }

    @GetMapping("/carnet/mascota/{mascotaId}")
    public ResponseEntity<List<VacunaRespuestaDTO>> consultarCarnetVacunas(@PathVariable Long mascotaId) {
        List<VacunaRespuestaDTO> carnet = consultarCarnetVacunasUseCase.ejecutar(mascotaId);
        return ResponseEntity.ok(carnet);
    }

    @PostMapping("/desparasitaciones")
    public ResponseEntity<DesparasitacionRespuestaDTO> aplicarDesparasitacion(@Valid @RequestBody AplicarDesparasitacionDTO dto) {
        DesparasitacionRespuestaDTO respuesta = aplicarDesparasitacionUseCase.ejecutar(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(respuesta);
    }

    @PostMapping("/vitaminizaciones")
    public ResponseEntity<VitaminizacionRespuestaDTO> aplicarVitaminizacion(@Valid @RequestBody AplicarVitaminizacionDTO dto) {
        VitaminizacionRespuestaDTO respuesta = aplicarVitaminizacionUseCase.ejecutar(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(respuesta);
    }

    @GetMapping("/carnet-integral/mascota/{mascotaId}")
    public ResponseEntity<List<CarnetItemRespuestaDTO>> consultarCarnetIntegral(@PathVariable Long mascotaId) {
        List<CarnetItemRespuestaDTO> carnet = consultarCarnetIntegralUseCase.ejecutar(mascotaId);
        return ResponseEntity.ok(carnet);
    }
}