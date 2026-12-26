package com.shellpet.app.customer.application.dto;

import jakarta.validation.constraints.NotBlank;

public record RegistrarClienteDTO(
    @NotBlank(message = "El nombre del cliente es obligatorio.")
    String nombre,
    
    @NotBlank(message = "El apellido del cliente es obligatorio.")
    String apellido,
    
    @NotBlank(message = "El teléfono de contacto es obligatorio.")
    String telefono,
    
    String direccion,
    String email
) {}