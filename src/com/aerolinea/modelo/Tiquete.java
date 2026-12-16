package com.aerolinea.modelo;

public class Tiquete {

    private String fecha;
    private String clase;
    private Pasajero pasajero;
    private AgenteVentas agente;

    public Tiquete(
            String fecha,
            String clase,
            Pasajero pasajero,
            AgenteVentas agente) {

        if (fecha == null || fecha.trim().isEmpty() ||
            clase == null || clase.trim().isEmpty() ||
            pasajero == null || agente == null) {

            throw new IllegalArgumentException(
                "Los datos del tiquete son obligatorios."
            );
        }

        this.fecha = fecha;
        this.clase = clase;
        this.pasajero = pasajero;
        this.agente = agente;
    }

    public String getInfo() {

        return "Tiquete: " + fecha +
               " | Clase: " + clase +
               " | Agente: " + agente.getNombre() +
               " | Pasajero: " + pasajero.getNombre();
    }

    public Pasajero getPasajero() {
        return pasajero;
    }

    public AgenteVentas getAgente() {
        return agente;
    }

    public String getFecha() {
        return fecha;
    }
}