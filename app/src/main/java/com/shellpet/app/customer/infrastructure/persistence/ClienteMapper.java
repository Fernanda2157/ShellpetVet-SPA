package com.shellpet.app.customer.infrastructure.persistence;

import com.shellpet.app.customer.domain.model.Cliente;
import com.shellpet.app.customer.domain.model.Email;
import com.shellpet.app.customer.domain.model.Telefono;

public class ClienteMapper {

    public static ClienteJpaEntity toEntity(Cliente domain) {
        ClienteJpaEntity entity = new ClienteJpaEntity();
        entity.setId(domain.getId());
        entity.setNombre(domain.getNombre());
        entity.setApellido(domain.getApellido());
        entity.setTelefono(domain.getTelefono().numero());
        entity.setDireccion(domain.getDireccion());
        entity.setEmail(domain.getEmail().direccion());
        entity.setCreadoEn(domain.getCreadoEn());
        return entity;
    }

    public static Cliente toDomain(ClienteJpaEntity entity) {
        return new Cliente(
            entity.getId(),
            entity.getNombre(),
            entity.getApellido(),
            Telefono.de(entity.getTelefono()),
            entity.getDireccion(),
            Email.de(entity.getEmail()),
            entity.getCreadoEn()
        );
    }
}