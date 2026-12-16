package com.aerolinea.modelo;

import java.util.ArrayList;

import com.aerolinea.excepciones.VueloLlenoException;
import com.aerolinea.excepciones.PasajeroNoEncontradoException;

public class Vuelo {

    private String codigo;
    private String destino;
    private int capacidad;
    private ArrayList<Pasajero> pasajeros;

    public Vuelo(String codigo, String destino, int capacidad) {

        if (codigo == null || codigo.trim().isEmpty()) {
            throw new IllegalArgumentException("El código no puede estar vacío.");
        }

        if (destino == null || destino.trim().isEmpty()) {
            throw new IllegalArgumentException("El destino no puede estar vacío.");
        }

        if (capacidad <= 0) {
            throw new IllegalArgumentException(
                "Capacidad debe ser mayor a 0."
            );
        }

        this.codigo = codigo;
        this.destino = destino;
        this.capacidad = capacidad;
        this.pasajeros = new ArrayList<>();
    }

    public void abordar(Pasajero p) throws VueloLlenoException {

        if (p == null) {
            throw new IllegalArgumentException("El pasajero no puede ser null.");
        }

        if (pasajeros.size() >= capacidad) {
            throw new VueloLlenoException(
                "Vuelo " + codigo + " sin asientos disponibles."
            );
        }

        for (Pasajero pasajero : pasajeros) {
            if (pasajero.getPasaporte().equalsIgnoreCase(p.getPasaporte())) {
                throw new IllegalArgumentException(
                    "El pasajero ya está registrado en este vuelo."
                );
            }
        }

        pasajeros.add(p);

        System.out.println(
            "Pasajero " + p.getNombre() +
            " abordó el vuelo " + codigo
        );
    }

    public void desembarcar(String pasaporte)
            throws PasajeroNoEncontradoException {

        for (Pasajero p : pasajeros) {

            if (p.getPasaporte().equalsIgnoreCase(pasaporte)) {

                pasajeros.remove(p);

                System.out.println("Pasajero desembarcado.");

                return;
            }
        }

        throw new PasajeroNoEncontradoException(pasaporte);
    }

    public Pasajero buscarPasajero(String pasaporte)
            throws PasajeroNoEncontradoException {

        for (Pasajero p : pasajeros) {

            if (p.getPasaporte().equalsIgnoreCase(pasaporte)) {
                return p;
            }
        }

        throw new PasajeroNoEncontradoException(pasaporte);
    }

    public void listarPasajeros() {

        if (pasajeros.isEmpty()) {

            System.out.println("No hay pasajeros en este vuelo.");

        } else {

            for (Pasajero p : pasajeros) {
                System.out.println(p.obtenerInfo());
            }
        }
    }

    public String getCodigo() {
        return codigo;
    }

    public String getDestino() {
        return destino;
    }

    public int getCapacidad() {
        return capacidad;
    }

    public ArrayList<Pasajero> getPasajeros() {
        return new ArrayList<>(pasajeros);
    }
}