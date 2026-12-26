package com.shellpet.app.customer.application.dto;

import java.time.LocalDateTime;

import com.shellpet.app.customer.domain.model.Cliente;

public record ClienteRespuestaDTO(
    Long id,
    String nombre,
    String apellido,
    String telefono,
    String direccion,
    String email,
    LocalDateTime creadoEn
) {

 // Mapper estático para no repetir código en los UseCases
    public static ClienteRespuestaDTO fromDomain(Cliente c) {
        return new ClienteRespuestaDTO(
            c.getId(),
            c.getNombre(),
            c.getApellido(),
            c.getTelefono().numero(),
            c.getDireccion(),
            c.getEmail().direccion(),
            c.getCreadoEn()
        );
    }


}