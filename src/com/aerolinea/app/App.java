package com.aerolinea.app;

import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

import com.aerolinea.modelo.*;
import com.aerolinea.excepciones.*;

public class App {

    public static int leerEntero(Scanner sc, String mensaje) {

        while (true) {

            try {

                System.out.print(mensaje);

                int numero = sc.nextInt();

                sc.nextLine();

                return numero;

            } catch (InputMismatchException e) {

                System.out.println("Error: debe ingresar un número entero.");

                sc.nextLine();
            }
        }
    }

    public static String leerTexto(Scanner sc, String mensaje) {

        System.out.print(mensaje);

        return sc.nextLine().trim();
    }

    public static boolean leerSiNo(Scanner sc, String mensaje) {

        while (true) {

            String respuesta = leerTexto(sc, mensaje).toLowerCase();

            if (respuesta.equals("s")) {
                return true;
            }

            if (respuesta.equals("n")) {
                return false;
            }

            System.out.println("Respuesta inválida. Ingrese s o n.");
        }
    }

    public static Pasajero buscarRegistrado(
            ArrayList<Pasajero> pasajeros,
            String pasaporte) {

        for (Pasajero p : pasajeros) {

            if (p.getPasaporte().equalsIgnoreCase(pasaporte)) {
                return p;
            }
        }

        return null;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<Pasajero> pasajerosRegistrados = new ArrayList<>();

        Aerolinea aerolinea = new Aerolinea("Aerolínea Andes Express");

        AgenteVentas a1 = new AgenteVentas(
            "Sofía Herrera",
            "AG001",
            "Ventas aeropuerto"
        );

        AgenteVentas a2 = new AgenteVentas(
            "Mateo Vargas",
            "AG002",
            "Ventas en línea"
        );

        Piloto p1 = new Piloto(
            "Capitán Ricardo León",
            "P001",
            "Piloto comandante",
            5200
        );

        aerolinea.agregarPersonal(a1);
        aerolinea.agregarPersonal(a2);
        aerolinea.agregarPersonal(p1);

        int opcion;

        do {

            System.out.println("\n====================================");
            System.out.println("     SISTEMA DE GESTIÓN AEROLÍNEA");
            System.out.println("====================================");
            System.out.println("1. Registrar pasajero");
            System.out.println("2. Listar pasajeros registrados");
            System.out.println("3. Abordar pasajero a un vuelo");
            System.out.println("4. Vender tiquete");
            System.out.println("5. Ver pasajeros de un vuelo");
            System.out.println("6. Ver tiquetes de un agente");
            System.out.println("7. Desembarcar un pasajero");
            System.out.println("8. Buscar pasajero por pasaporte");
            System.out.println("9. Reporte general de la aerolínea");
            System.out.println("10. Crear nuevo vuelo");
            System.out.println("0. Salir");
            System.out.println("====================================");

            opcion = leerEntero(sc, "Seleccione una opción: ");

            try {

                switch (opcion) {

                    case 1: {

                        System.out.println("\n=== REGISTRO DE PASAJERO ===");

                        System.out.println("1. Pasajero económico");
                        System.out.println("2. Pasajero ejecutivo");

                        int tipo = leerEntero(sc, "Seleccione el tipo: ");

                        if (tipo != 1 && tipo != 2) {

                            System.out.println("Tipo inválido.");

                            break;
                        }

                        String nombre = leerTexto(sc, "Nombre: ");

                        String pasaporte = leerTexto(sc, "Pasaporte: ");

                        String pasaporteExistente = pasaporte;

                        if (buscarRegistrado(
                                pasajerosRegistrados,
                                pasaporteExistente) != null) {

                            System.out.println(
                                "Ya existe un pasajero registrado con ese pasaporte."
                            );

                            break;
                        }

                        int edad = leerEntero(sc, "Edad: ");

                        if (tipo == 1) {

                            int equipaje = leerEntero(
                                sc,
                                "Equipaje en kilogramos (0-23): "
                            );

                            PasajeroEconomico pasajero =
                                new PasajeroEconomico(
                                    nombre,
                                    pasaporte,
                                    edad,
                                    equipaje
                                );

                            pasajerosRegistrados.add(pasajero);

                            System.out.println(
                                "Pasajero económico registrado correctamente."
                            );

                        } else {

                            int millas = leerEntero(
                                sc,
                                "Cantidad de millas: "
                            );

                            boolean salaVip = leerSiNo(
                                sc,
                                "¿Tiene acceso a sala VIP? (s/n): "
                            );

                            PasajeroEjecutivo pasajero =
                                new PasajeroEjecutivo(
                                    nombre,
                                    pasaporte,
                                    edad,
                                    millas,
                                    salaVip
                                );

                            pasajerosRegistrados.add(pasajero);

                            System.out.println(
                                "Pasajero ejecutivo registrado correctamente."
                            );
                        }

                        break;
                    }

                    case 2: {

                        System.out.println("\n=== PASAJEROS REGISTRADOS ===");

                        if (pasajerosRegistrados.isEmpty()) {

                            System.out.println(
                                "No hay pasajeros registrados."
                            );

                        } else {

                            for (Pasajero p : pasajerosRegistrados) {

                                System.out.println(p.obtenerInfo());
                            }
                        }

                        break;
                    }

                    case 3: {

                        System.out.println("\n=== ABORDAR PASAJERO ===");

                        String codigo = leerTexto(
                            sc,
                            "Código del vuelo: "
                        );

                        Vuelo vuelo = aerolinea.buscarVuelo(codigo);

                        if (vuelo == null) {

                            System.out.println("El vuelo no existe.");

                            break;
                        }

                        String pasaporte = leerTexto(
                            sc,
                            "Pasaporte del pasajero: "
                        );

                        Pasajero pasajero = buscarRegistrado(
                            pasajerosRegistrados,
                            pasaporte
                        );

                        if (pasajero == null) {

                            System.out.println(
                                "El pasajero no está registrado."
                            );

                            break;
                        }

                        vuelo.abordar(pasajero);

                        break;
                    }

                    case 4: {

                        System.out.println("\n=== VENTA DE TIQUETES ===");

                        aerolinea.listarAgentes();

                        String id = leerTexto(
                            sc,
                            "ID del agente: "
                        );

                        AgenteVentas agente = aerolinea.buscarAgente(id);

                        String pasaporte = leerTexto(
                            sc,
                            "Pasaporte del pasajero: "
                        );

                        Pasajero pasajero = aerolinea.buscarPasajero(pasaporte);

                        String fecha = leerTexto(
                            sc,
                            "Fecha del tiquete: "
                        );

                        boolean indicarClase = leerSiNo(
                            sc,
                            "¿Desea indicar la clase? (s/n): "
                        );

                        if (indicarClase) {

                            String clase = leerTexto(
                                sc,
                                "Clase del tiquete: "
                            );

                            agente.venderTiquete(
                                fecha,
                                clase,
                                pasajero
                            );

                        } else {

                            agente.venderTiquete(
                                fecha,
                                pasajero
                            );
                        }

                        break;
                    }

                    case 5: {

                        System.out.println("\n=== PASAJEROS DE UN VUELO ===");

                        String codigo = leerTexto(
                            sc,
                            "Código del vuelo: "
                        );

                        Vuelo vuelo = aerolinea.buscarVuelo(codigo);

                        if (vuelo == null) {

                            System.out.println("El vuelo no existe.");

                        } else {

                            System.out.println(
                                "Vuelo: " + vuelo.getCodigo() +
                                " | Destino: " + vuelo.getDestino()
                            );

                            vuelo.listarPasajeros();
                        }

                        break;
                    }

                    case 6: {

                        System.out.println("\n=== TIQUETES DE UN AGENTE ===");

                        aerolinea.listarAgentes();

                        String id = leerTexto(
                            sc,
                            "ID del agente: "
                        );

                        AgenteVentas agente = aerolinea.buscarAgente(id);

                        ArrayList<Tiquete> tiquetes = agente.getTiquetes();

                        if (tiquetes.isEmpty()) {

                            System.out.println(
                                "Este agente todavía no ha vendido tiquetes."
                            );

                        } else {

                            for (Tiquete t : tiquetes) {

                                System.out.println(t.getInfo());
                            }
                        }

                        break;
                    }

                    case 7: {

                        System.out.println("\n=== DESEMBARCAR PASAJERO ===");

                        String codigo = leerTexto(
                            sc,
                            "Código del vuelo: "
                        );

                        Vuelo vuelo = aerolinea.buscarVuelo(codigo);

                        if (vuelo == null) {

                            System.out.println("El vuelo no existe.");

                            break;
                        }

                        String pasaporte = leerTexto(
                            sc,
                            "Pasaporte del pasajero: "
                        );

                        vuelo.desembarcar(pasaporte);

                        break;
                    }

                    case 8: {

                        System.out.println("\n=== BUSCAR PASAJERO ===");

                        String pasaporte = leerTexto(
                            sc,
                            "Ingrese el pasaporte: "
                        );

                        Pasajero pasajero = aerolinea.buscarPasajero(
                            pasaporte
                        );

                        System.out.println(pasajero.obtenerInfo());

                        break;
                    }

                    case 9: {

                        aerolinea.generarReporteGeneral();

                        break;
                    }

                    case 10: {

                        System.out.println("\n=== CREAR NUEVO VUELO ===");

                        String codigo = leerTexto(
                            sc,
                            "Código del vuelo: "
                        );

                        String destino = leerTexto(
                            sc,
                            "Destino: "
                        );

                        int capacidad = leerEntero(
                            sc,
                            "Capacidad del vuelo: "
                        );

                        aerolinea.agregarVuelo(
                            codigo,
                            destino,
                            capacidad
                        );

                        break;
                    }

                    case 0: {

                        System.out.println(
                            "Gracias por utilizar Aerolínea Andes Express."
                        );

                        break;
                    }

                    default: {

                        System.out.println(
                            "Opción inválida. Intente nuevamente."
                        );
                    }
                }

            } catch (VueloLlenoException |
                     PasajeroNoEncontradoException |
                     PersonalNoEncontradoException |
                     TiqueteInvalidoException |
                     IllegalArgumentException e) {

                System.out.println("\nError: " + e.getMessage());
            }

        } while (opcion != 0);

        sc.close();
    }
}