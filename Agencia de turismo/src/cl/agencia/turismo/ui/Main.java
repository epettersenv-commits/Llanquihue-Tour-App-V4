package cl.agencia.turismo.ui;

import cl.agencia.turismo.data.GestorPersonas;
import cl.agencia.turismo.data.GestorServicios;
import cl.agencia.turismo.data.LectorCSV;
import cl.agencia.turismo.model.Persona;
import cl.agencia.turismo.model.ServicioTuristico;

import java.io.IOException;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Scanner;

/**
 * Clase principal y único punto de entrada del sistema
 * Ofrece un menú con las secciones Personas y Servicios turísticos
 *
 * @author Elizabeth Pettersen
 */
public class Main {
    public static final String RUTA_POR_DEFECTO = "data/personas.csv";

    public static void main(String[] args) {
        System.out.println(":::::::::: Llanquihue Tour ::::::::::\n");

        String ruta = args.length > 0 ? args[0] : RUTA_POR_DEFECTO;
        GestorPersonas gestorPersonas = cargarPersonas(ruta);

        GestorServicios gestorServicios = new GestorServicios();
        gestorServicios.cargarServiciosDePrueba();

        Scanner scanner = new Scanner(System.in);
        int opcion = -1;
        while (opcion != 0) {
            mostrarMenuPrincipal();
            opcion = leerOpcion(scanner);
            switch (opcion) {
                case 1:
                    menuPersonas(scanner, gestorPersonas);
                    break;
                case 2:
                    System.out.println();
                    gestorServicios.mostrarServicios();
                    break;
                case 0:
                    System.out.println("Hasta Pronto");
                    break;
                default:
                    System.out.println("Opción no válida");
            }
        }
    }

    private static GestorPersonas cargarPersonas(String ruta) {
        GestorPersonas gestorPersonas = new GestorPersonas();
        LectorCSV lectorCSV = new LectorCSV();

        try {
            for (Persona p : lectorCSV.leer(ruta)) {
                if (!gestorPersonas.agregar(p)) {
                    System.out.printf("Registro duplicado omitido (rut " + p.getRut() + ")");
                }
            }
        } catch (IOException e) {
            System.out.println("No se pudo leer el archivo '" + ruta + "': " + e.getMessage());
            return gestorPersonas;
        }

        System.out.println("Registros cargados: " + gestorPersonas.total());
        if (!lectorCSV.getErrores().isEmpty()) {
            System.out.println("Registros con errores (omitidos):");
            for (String error : lectorCSV.getErrores()) {
                System.out.println(" - " + error);
            }
        }
        return gestorPersonas;
    }

    /**
     * Lee la opción ingresada por el usuario
     *
     * @return la opción, -1 si no es un número, o 0 si ya no hay más entrada
     */
    private static int leerOpcion(Scanner scanner) {
        try {
            return Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1;
        } catch (NoSuchElementException e) {
            return 0;
        }
    }

    private static void mostrarMenuPrincipal() {
        System.out.println("\n===== MENÚ PRINCIPAL =====");
        System.out.println("1. Personas");
        System.out.println("2. Servicios turísticos");
        System.out.println("0. Salir");
        System.out.print("Opción: ");
    }

    private static void menuPersonas(Scanner scanner, GestorPersonas gestorPersonas) {
        int opcion = -1;
        while (opcion != 0) {
            mostrarMenuPersonas();
            opcion = leerOpcion(scanner);
            switch (opcion) {
                case 1:
                    mostrar(gestorPersonas.getPersonas());
                    break;
                case 2:
                    System.out.print("Tipo (empleado / guia / cliente): ");
                    mostrar(gestorPersonas.filtrarPorTipo(scanner.nextLine()));
                    break;
                case 3:
                    System.out.print("Comuna: ");
                    mostrar(gestorPersonas.filtrarPorComuna(scanner.nextLine()));
                    break;
                case 4:
                    System.out.print("Nombre o apellido: ");
                    mostrar(gestorPersonas.buscarPorNombre(scanner.nextLine()));
                    break;
                case 5:
                    System.out.print("Rut (ej. 12.345.678-9): ");
                    Persona p = gestorPersonas.buscarPorRut(scanner.nextLine());
                    System.out.println(p != null ? p : "No existe una persona con ese rut");
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Opción no válida");
            }
        }
    }

    private static void mostrarMenuPersonas() {
        System.out.println("\n--- PERSONAS ---");
        System.out.println("1. Listar todos");
        System.out.println("2. Filtrar por tipo");
        System.out.println("3. Filtrar por comuna");
        System.out.println("4. Buscar por nombre");
        System.out.println("5. Buscar por rut");
        System.out.println("0. Volver al menú principal");
        System.out.print("Opción: ");
    }

    private static void mostrar(List<Persona> lista) {
        if (lista.isEmpty()) {
            System.out.println("Sin resultados");
            return;
        }
        for (Persona p : lista) {
            System.out.println(p + "\n");
        }
        System.out.println("(" + lista.size() + " resultado(s)");
    }
}
