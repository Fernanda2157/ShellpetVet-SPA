package com.shellpet.app.customer.application.usecase;

import com.shellpet.app.customer.application.dto.ClienteRespuestaDTO;
import com.shellpet.app.customer.domain.repository.ClienteRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ListarClientesUseCase {

    private final ClienteRepository repository;

    public ListarClientesUseCase(ClienteRepository repository) {
        this.repository = repository;
    }

    @Transactional(readOnly = true)
    public List<ClienteRespuestaDTO> ejecutar() {
        return repository.obtenerTodos().stream()
                .map(c -> new ClienteRespuestaDTO(
                        c.getId(),
                        c.getNombre(),
                        c.getApellido(),
                        c.getTelefono().numero(),
                        c.getDireccion(),
                        c.getEmail().direccion(),
                        c.getCreadoEn()
                ))
                .collect(Collectors.toList());
    }
}
