// RegistrarClienteUseCase.java

import org.springframework.stereotype.Service;

import com.shellpet.app.customer.application.dto.ClienteRespuestaDTO;
import com.shellpet.app.customer.application.dto.RegistrarClienteDTO;
import com.shellpet.app.customer.domain.model.Cliente;
import com.shellpet.app.customer.domain.model.Telefono;
import com.shellpet.app.customer.domain.repository.ClienteRepository;

import jakarta.transaction.Transactional;

@Service
public class RegistrarClienteUseCase {
    private final ClienteRepository repository;

    public RegistrarClienteUseCase(ClienteRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public ClienteRespuestaDTO ejecutar(RegistrarClienteDTO dto) {
        Telefono telefono = Telefono.de(dto.telefono());

        repository.buscarPorTelefono(telefono).ifPresent(c -> {
            throw new IllegalArgumentException("Ya existe un cliente con el teléfono: " + dto.telefono());
        });

        Cliente cliente = new Cliente(
            dto.nombre(), dto.apellido(), telefono, dto.direccion(), Email.de(dto.email())
        );

        return ClienteRespuestaDTO.fromDomain(repository.guardar(cliente));
    }
}

// ListarClientesUseCase.java
@Service
public class ListarClientesUseCase {
    private final ClienteRepository repository;

    public ListarClientesUseCase(ClienteRepository repository) {
        this.repository = repository;
    }

    @Transactional(readOnly = true)
    public List<ClienteRespuestaDTO> ejecutar() {
        return repository.obtenerTodos().stream()
                .map(ClienteRespuestaDTO::fromDomain) // Reutilizamos el mapper
                .toList(); // Java 17
    }
}

// BuscarClientePorTelefonoUseCase.java
@Service
public class BuscarClientePorTelefonoUseCase {
    private final ClienteRepository repository;

    public BuscarClientePorTelefonoUseCase(ClienteRepository repository) {
        this.repository = repository;
    }

    @Transactional(readOnly = true)
    public Optional<ClienteRespuestaDTO> ejecutar(String telefono) {
        return repository.buscarPorTelefono(Telefono.de(telefono))
                .map(ClienteRespuestaDTO::fromDomain); // Reutilizamos el mapper
    }
}