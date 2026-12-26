package com.shellpet.app.customer.domain.model;

public record Email(String direccion) {
    public Email {
        if (direccion != null && !direccion.isBlank()) {
            if (!direccion.contains("@") || !direccion.contains(".")) {
                throw new IllegalArgumentException("El correo electrónico no tiene un formato válido.");
            }
            direccion = direccion.trim().toLowerCase();
        } else {
            direccion = "";
        }
    }

    public static Email de(String direccion) {
        return new Email(direccion);
    }
}