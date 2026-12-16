package com.aerolinea.modelo;

public abstract class Personal {

    private String nombre;
    private String id;
    private String cargo;

    public Personal(String nombre, String id, String cargo) {

        Validador.validarNombre(nombre);

        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException("El ID no puede estar vacío.");
        }

        if (cargo == null || cargo.trim().isEmpty()) {
            throw new IllegalArgumentException("El cargo no puede estar vacío.");
        }

        this.nombre = nombre;
        this.id = id;
        this.cargo = cargo;
    }

    public String getNombre() {
        return nombre;
    }

    public String getId() {
        return id;
    }

    public String getCargo() {
        return cargo;
    }

    public abstract String generarReporte();
}