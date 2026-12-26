package com.shellpet.app.customer.domain.model;


public record Telefono(String numero) {
    public Telefono {
        if (numero == null || numero.isBlank()) {
            throw new IllegalArgumentException("El número de teléfono/WhatsApp no puede estar vacío.");
        }
        String limpio = numero.replaceAll("[^0-9+]", "");
        if (limpio.length() < 9) {
            throw new IllegalArgumentException("El número de teléfono debe tener un formato válido.");
        }
        numero = limpio;
    }

    public static Telefono de(String numero) {
        return new Telefono(numero);
    }
}
