package com.shellpet.app.customer.infrastructure.rest;

import com.shellpet.app.customer.application.dto.ClienteRespuestaDTO;
import com.shellpet.app.customer.application.dto.RegistrarClienteDTO;
import com.shellpet.app.customer.application.usecase.BuscarClientePorTelefonoUseCase;
import com.shellpet.app.customer.application.usecase.ListarClientesUseCase;
import com.shellpet.app.customer.application.usecase.RegistrarClienteUseCase;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/clientes")
@CrossOrigin(origins = "http://localhost:5173")
public class ClienteController {

    private final RegistrarClienteUseCase registrarClienteUseCase;
    private final BuscarClientePorTelefonoUseCase buscarClientePorTelefonoUseCase;
    private final ListarClientesUseCase listarClientesUseCase;

    public ClienteController(RegistrarClienteUseCase registrarClienteUseCase,
                             BuscarClientePorTelefonoUseCase buscarClientePorTelefonoUseCase,
                             ListarClientesUseCase listarClientesUseCase) {
        this.registrarClienteUseCase = registrarClienteUseCase;
        this.buscarClientePorTelefonoUseCase = buscarClientePorTelefonoUseCase;
        this.listarClientesUseCase = listarClientesUseCase;
    }

    @PostMapping
    public ResponseEntity<ClienteRespuestaDTO> registrarCliente(@Valid @RequestBody RegistrarClienteDTO dto) {
        ClienteRespuestaDTO respuesta = registrarClienteUseCase.ejecutar(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(respuesta);
    }

    @GetMapping
    public ResponseEntity<List<ClienteRespuestaDTO>> listarClientes() {
        List<ClienteRespuestaDTO> clientes = listarClientesUseCase.ejecutar();
        return ResponseEntity.ok(clientes);
    }

    @GetMapping("/telefono/{telefono}")
    public ResponseEntity<ClienteRespuestaDTO> buscarPorTelefono(@PathVariable String telefono) {
        return buscarClientePorTelefonoUseCase.ejecutar(telefono)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }
}