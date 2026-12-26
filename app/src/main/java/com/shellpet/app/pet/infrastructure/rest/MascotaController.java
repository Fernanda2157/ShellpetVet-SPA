package com.shellpet.app.pet.infrastructure.rest;

import com.shellpet.app.pet.application.dto.MascotaRespuestaDTO;
import com.shellpet.app.pet.application.dto.RegistrarMascotaDTO;
import com.shellpet.app.pet.application.usecase.BuscarMascotasPorClienteUseCase;
import com.shellpet.app.pet.application.usecase.ListarMascotasUseCase;
import com.shellpet.app.pet.application.usecase.RegistrarMascotaUseCase;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/mascotas")
@CrossOrigin(origins = "http://localhost:5173")
public class MascotaController {

    private final RegistrarMascotaUseCase registrarMascotaUseCase;
    private final BuscarMascotasPorClienteUseCase buscarMascotasPorClienteUseCase;
    private final ListarMascotasUseCase listarMascotasUseCase; // 1. Declaramos el caso de uso

    public MascotaController(RegistrarMascotaUseCase registrarMascotaUseCase,
                             BuscarMascotasPorClienteUseCase buscarMascotasPorClienteUseCase,
                             ListarMascotasUseCase listarMascotasUseCase) { // 2. Lo recibimos en el constructor
        this.registrarMascotaUseCase = registrarMascotaUseCase;
        this.buscarMascotasPorClienteUseCase = buscarMascotasPorClienteUseCase;
        this.listarMascotasUseCase = listarMascotasUseCase;
    }

    @PostMapping
    public ResponseEntity<MascotaRespuestaDTO> registrarMascota(@Valid @RequestBody RegistrarMascotaDTO dto) {
        MascotaRespuestaDTO respuesta = registrarMascotaUseCase.ejecutar(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(respuesta);
    }

    @GetMapping("/cliente/{clienteId}")
    public ResponseEntity<List<MascotaRespuestaDTO>> obtenerMascotasPorCliente(@PathVariable Long clienteId) {
        List<MascotaRespuestaDTO> mascotas = buscarMascotasPorClienteUseCase.ejecutar(clienteId);
        return ResponseEntity.ok(mascotas);
    }

    @GetMapping
    public ResponseEntity<List<MascotaRespuestaDTO>> listarTodasLasMascotas() {
        List<MascotaRespuestaDTO> mascotas = listarMascotasUseCase.ejecutar();
        return ResponseEntity.ok(mascotas);
    }
}