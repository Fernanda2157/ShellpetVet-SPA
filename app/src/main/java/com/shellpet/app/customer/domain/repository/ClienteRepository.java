package com.shellpet.app.customer.domain.repository;

import com.shellpet.app.customer.domain.model.Cliente;
import com.shellpet.app.customer.domain.model.Telefono;

import java.util.List;
import java.util.Optional;

public interface ClienteRepository {
    Cliente guardar(Cliente cliente);
    Optional<Cliente> buscarPorId(Long id);
    Optional<Cliente> buscarPorTelefono(Telefono telefono);
    List<Cliente> buscarPorNombreOApellido(String termino);
    List<Cliente> obtenerTodos(); // <--- Agrega este método
}