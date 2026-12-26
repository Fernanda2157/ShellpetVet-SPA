package com.shellpet.app.customer.application.usecase;

import com.shellpet.app.customer.application.dto.ClienteRespuestaDTO;
import com.shellpet.app.customer.domain.model.Telefono;
import com.shellpet.app.customer.domain.repository.ClienteRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
public class BuscarClientePorTelefonoUseCase {

    private final ClienteRepository repository;

    public BuscarClientePorTelefonoUseCase(ClienteRepository repository) {
        this.repository = repository;
    }

    @Transactional(readOnly = true)
    public Optional<ClienteRespuestaDTO> ejecutar(String telefono) {
        return repository.buscarPorTelefono(Telefono.de(telefono))
                .map(c -> new ClienteRespuestaDTO(
                    c.getId(),
                    c.getNombre(),
                    c.getApellido(),
                    c.getTelefono().numero(),
                    c.getDireccion(),
                    c.getEmail().direccion(),
                    c.getCreadoEn()
                ));
    }
}