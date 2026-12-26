package com.shellpet.app.customer.infrastructure.persistence;

import com.shellpet.app.customer.domain.model.Cliente;
import com.shellpet.app.customer.domain.model.Telefono;
import com.shellpet.app.customer.domain.repository.ClienteRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Component
public class ClienteDatabaseAdapter implements ClienteRepository {

    private final ClienteJpaRepository jpaRepository;

    public ClienteDatabaseAdapter(ClienteJpaRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public Cliente guardar(Cliente cliente) {
        ClienteJpaEntity entity = ClienteMapper.toEntity(cliente);
        ClienteJpaEntity guardado = jpaRepository.save(entity);
        return ClienteMapper.toDomain(guardado);
    }

    @Override
    public Optional<Cliente> buscarPorId(Long id) {
        return jpaRepository.findById(id).map(ClienteMapper::toDomain);
    }

    @Override
    public Optional<Cliente> buscarPorTelefono(Telefono telefono) {
        return jpaRepository.findByTelefono(telefono.numero()).map(ClienteMapper::toDomain);
    }

    @Override
    public List<Cliente> buscarPorNombreOApellido(String termino) {
        return jpaRepository.buscarPorNombreOApellido(termino)
                .stream()
                .map(ClienteMapper::toDomain)
                .collect(Collectors.toList());
    }
// ClienteDatabaseAdapter.java
@Override
public List<Cliente> obtenerTodos() {
    return jpaRepository.findAll().stream()
            .map(ClienteMapper::toDomain)
            .toList(); // Reemplaza a .collect(Collectors.toList())
}