package com.formacion.domain.model;

public class Cliente {
    Long id;
    String nombre;
    Email email;
    Direccion direccion;
    boolean activo;

    public Cliente(Long id, String nombre, Email email, Direccion direccion) {


        if (id == null || id <= 0) {
            throw new IllegalArgumentException("ID no válido");
        }


        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre es obligatorio");
        }


        if (email == null) {
            throw new IllegalArgumentException("El email es obligatorio");
        }


        if (direccion == null) {
            throw new IllegalArgumentException("La dirección es obligatoria");
        }

        this.id = id;
        this.nombre = nombre;
        this.email = email;
        this.direccion = direccion;
        this.activo = true;
    }

    public boolean estaActivo() {
        return activo;
    }

    //método de negocio
    public void activar() {
        activo = true;
    }

    //método de negocio
    public void desactivar() {
        activo = false;
    }

    public Long getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public Email getEmail() {
        return email;
    }

    public Direccion getDireccion() {
        return direccion;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setEmail(Email email) {
        this.email = email;
    }

    public void setDireccion(Direccion direccion) {
        this.direccion = direccion;
    }
}