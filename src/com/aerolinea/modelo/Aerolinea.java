package com.aerolinea.modelo;

import java.util.ArrayList;

import com.aerolinea.excepciones.PasajeroNoEncontradoException;
import com.aerolinea.excepciones.PersonalNoEncontradoException;

public class Aerolinea {

    private String nombre;
    private ArrayList<Vuelo> vuelos;
    private ArrayList<Personal> personal;

    public Aerolinea(String nombre) {

        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException(
                "El nombre de la aerolínea no puede estar vacío."
            );
        }

        this.nombre = nombre;
        this.vuelos = new ArrayList<>();
        this.personal = new ArrayList<>();

        vuelos.add(new Vuelo("AV101", "Medellín", 10));
        vuelos.add(new Vuelo("AV202", "Cartagena", 8));
        vuelos.add(new Vuelo("AV303", "Cali", 6));
    }

    public void agregarVuelo(
            String codigo,
            String destino,
            int capacidad) {

        if (buscarVuelo(codigo) != null) {
            throw new IllegalArgumentException(
                "Ya existe un vuelo con el código " + codigo + "."
            );
        }

        Vuelo vuelo = new Vuelo(codigo, destino, capacidad);

        vuelos.add(vuelo);

        System.out.println(
            "Vuelo '" + codigo +
            "' a " + destino +
            " creado con capacidad " + capacidad
        );
    }

    public void agregarPersonal(Personal p) {

        if (p == null) {
            throw new IllegalArgumentException(
                "El personal no puede ser null."
            );
        }

        for (Personal existente : personal) {

            if (existente.getId().equalsIgnoreCase(p.getId())) {
                throw new IllegalArgumentException(
                    "Ya existe personal con ese ID."
                );
            }
        }

        personal.add(p);

        System.out.println(
            p.getNombre() + " registrado en la aerolínea."
        );
    }

    public Vuelo buscarVuelo(String codigo) {

        for (Vuelo v : vuelos) {

            if (v.getCodigo().equalsIgnoreCase(codigo)) {
                return v;
            }
        }

        return null;
    }

    public Pasajero buscarPasajero(String pasaporte)
            throws PasajeroNoEncontradoException {

        for (Vuelo v : vuelos) {

            try {

                return v.buscarPasajero(pasaporte);

            } catch (PasajeroNoEncontradoException e) {
                // Continúa buscando en los demás vuelos.
            }
        }

        throw new PasajeroNoEncontradoException(pasaporte);
    }

    public AgenteVentas buscarAgente(String id)
            throws PersonalNoEncontradoException {

        for (Personal p : personal) {

            if (p instanceof AgenteVentas &&
                p.getId().equalsIgnoreCase(id)) {

                return (AgenteVentas) p;
            }
        }

        throw new PersonalNoEncontradoException(id);
    }

    public void listarAgentes() {

        System.out.println("\n=== AGENTES DE VENTAS ===");

        boolean encontrado = false;

        for (Personal p : personal) {

            if (p instanceof AgenteVentas) {

                System.out.println(
                    p.getId() + " - " +
                    p.getNombre() + " (" +
                    p.getCargo() + ")"
                );

                encontrado = true;
            }
        }

        if (!encontrado) {
            System.out.println("No hay agentes registrados.");
        }
    }

    public void generarReporteGeneral() {

        System.out.println("\n================================");
        System.out.println("      REPORTE GENERAL");
        System.out.println("================================");

        System.out.println("Aerolínea: " + nombre);

        System.out.println("\n=== VUELOS ===");

        for (Vuelo v : vuelos) {

            System.out.println(
                "Vuelo: " + v.getCodigo() +
                " | Destino: " + v.getDestino() +
                " | Ocupación: " + v.getPasajeros().size() +
                "/" + v.getCapacidad()
            );
        }

        System.out.println("\n=== PERSONAL ===");

        System.out.println("Total de personal: " + personal.size());

        for (Personal p : personal) {

            System.out.println();

            System.out.println(p.generarReporte());
        }
    }

    public ArrayList<Vuelo> getVuelos() {
        return new ArrayList<>(vuelos);
    }

    public ArrayList<Personal> getPersonal() {
        return new ArrayList<>(personal);
    }
}