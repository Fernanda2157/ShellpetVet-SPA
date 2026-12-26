package com.shellpet.app.customer.domain.model;

import java.time.LocalDateTime;

public class Cliente {
    private final Long id;
    private String nombre;
    private String apellido;
    private Telefono telefono;
    private String direccion;
    private Email email;
    private final LocalDateTime creadoEn;

    // Constructor para la creación de un nuevo tutor
    public Cliente(String nombre, String apellido, Telefono telefono, String direccion, Email email) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre del tutor es obligatorio.");
        }
        if (apellido == null || apellido.isBlank()) {
            throw new IllegalArgumentException("El apellido del tutor es obligatorio.");
        }
        this.id = null;
        this.nombre = nombre.trim();
        this.apellido = apellido.trim();
        this.telefono = telefono;
        this.direccion = direccion != null ? direccion.trim() : "";
        this.email = email;
        this.creadoEn = LocalDateTime.now();
    }

    // Constructor completo para reconstrucción desde persistencia
    public Cliente(Long id, String nombre, String apellido, Telefono telefono, String direccion, Email email, LocalDateTime creadoEn) {
        this.id = id;
        this.nombre = nombre;
        this.apellido = apellido;
        this.telefono = telefono;
        this.direccion = direccion;
        this.email = email;
        this.creadoEn = creadoEn;
    }

    // Lógica de negocio
    public void actualizarDatosContacto(Telefono nuevoTelefono, String nuevaDireccion, Email nuevoEmail) {
        if (nuevoTelefono != null) {
            this.telefono = nuevoTelefono;
        }
        if (nuevaDireccion != null) {
            this.direccion = nuevaDireccion.trim();
        }
        if (nuevoEmail != null) {
            this.email = nuevoEmail;
        }
    }

    // Getters Inmutables
    public Long getId() { return id; }
    public String getNombre() { return nombre; }
    public String getApellido() { return apellido; }
    public Telefono getTelefono() { return telefono; }
    public String getDireccion() { return direccion; }
    public Email getEmail() { return email; }
    public LocalDateTime getCreadoEn() { return creadoEn; }
}