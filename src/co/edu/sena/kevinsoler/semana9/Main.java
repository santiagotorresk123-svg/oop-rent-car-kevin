package co.edu.sena.kevinsoler.semana9;

import co.edu.sena.kevinsoler.semana9.servicio.GestorReservas;
import co.edu.sena.kevinsoler.semana9.modelo.Cliente;
import co.edu.sena.kevinsoler.semana9.modelo.Carro;
import co.edu.sena.kevinsoler.semana9.modelo.Reserva;
import co.edu.sena.kevinsoler.semana9.modelo.Vehiculo;

import java.time.LocalDate;
import java.util.Scanner;

/**
 * Clase Main
 * Menú interactivo con 9 opciones para el Proyecto Final Integrador.
 */
public class Main {
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        GestorReservas gestor = new GestorReservas();
        int opcion = -1;

        do {
            mostrarMenu();

            if (!scanner.hasNextInt()) {
                System.out.println("Entrada inválida. Intenta de nuevo.");
                scanner.nextLine(); // limpiar basura
                continue;
            }
            opcion = scanner.nextInt();
            scanner.nextLine(); // limpiar salto de línea

            switch (opcion) {
               case 1 -> agregarReserva(gestor);
                case 2 -> System.out.println("Función agregar vehículo aún no implementada.");
                case 3 -> buscarReserva(gestor);
                case 4 -> listarTodas(gestor);
                case 5 -> actualizarReserva(gestor);
                case 6 -> eliminarReserva(gestor);
                case 7 -> System.out.println("Función filtrar por precio aún no implementada.");
                case 8 -> mostrarEstadisticas(gestor);
                case 9 -> System.out.println("Función generar reporte aún no implementada.");
                case 0 -> System.out.println("¡Hasta luego!");
                default -> System.out.println("Opción inválida.");
            }
        } while (opcion != 0);
    }

    private static void mostrarMenu() {
        System.out.println("\n=== SISTEMA DE GESTIÓN DE VEHÍCULOS ===");
        System.out.println("1. Agregar reserva");
        System.out.println("2. Agregar vehículo (pendiente)");
        System.out.println("3. Buscar por código");
        System.out.println("4. Listar todas");
        System.out.println("5. Actualizar reserva");
        System.out.println("6. Eliminar reserva");
        System.out.println("7. Filtrar por precio (pendiente)");
        System.out.println("8. Ver estadísticas");
        System.out.println("9. Generar reporte (pendiente)");
        System.out.println("0. Salir");
        System.out.print("Opción: ");
    }

    // === Métodos auxiliares ===

    private static void agregarReserva(GestorReservas gestor) {
        try {
            System.out.println("\n=== Agregar reserva ===");
            System.out.print("Código (formato R###): ");
            String codigo = scanner.nextLine();

            System.out.print("ID cliente: ");
            String idCliente = scanner.nextLine();
            System.out.print("Nombre cliente: ");
            String nombre = scanner.nextLine();
            System.out.print("Correo cliente: ");
            String correo = scanner.nextLine();
            Cliente cliente = new Cliente(idCliente, nombre, correo);

            System.out.print("Placa vehículo: ");
            String placa = scanner.nextLine();
            System.out.print("Modelo vehículo: ");
            String modelo = scanner.nextLine();
            Vehiculo carro = new Carro(placa, modelo, true);

            System.out.print("Días de reserva: ");
            if (!scanner.hasNextInt()) {
                System.out.println("Días inválidos.");
                scanner.nextLine();
                return;
            }
            int dias = scanner.nextInt();
            scanner.nextLine(); // limpiar salto

            Reserva r = new Reserva(codigo, cliente, carro, LocalDate.now(), dias);
            gestor.agregar(r);
            System.out.println("✅ Reserva agregada: " + r);
        } catch (Exception e) {
            System.err.println("❌ Error: " + e.getMessage());
        }
    }

    private static void buscarReserva(GestorReservas gestor) {
        System.out.println("\n=== Buscar reserva por código ===");
        System.out.print("Código: ");
        String codigo = scanner.nextLine();
        Reserva r = gestor.buscarPorCodigo(codigo);
        System.out.println(r != null ? r : "No se encontró la reserva.");
    }

    private static void listarTodas(GestorReservas gestor) {
        System.out.println("\n=== Listado de reservas ===");
        for (Reserva r : gestor.listarTodas()) {
            System.out.println(r);
        }
    }

    private static void actualizarReserva(GestorReservas gestor) {
        System.out.println("\n=== Actualizar reserva ===");
        System.out.print("Código: ");
        String codigo = scanner.nextLine();

        System.out.print("Nuevos días: ");
        if (!scanner.hasNextInt()) {
            System.out.println("Días inválidos.");
            scanner.nextLine();
            return;
        }
        int dias = scanner.nextInt();
        scanner.nextLine(); // limpiar

        gestor.actualizar(codigo, dias);
        System.out.println("✅ Reserva actualizada.");
    }

    private static void eliminarReserva(GestorReservas gestor) {
        System.out.println("\n=== Eliminar reserva ===");
        System.out.print("Código: ");
        String codigo = scanner.nextLine();
        Reserva r = gestor.eliminar(codigo);
        System.out.println(r != null ? "✅ Reserva eliminada: " + codigo : "No se encontró la reserva.");
    }

    private static void mostrarEstadisticas(GestorReservas gestor) {
        System.out.println("\n=== Estadísticas ===");
        System.out.println("Total ventas: $" + gestor.calcularTotalVentas());
    }
}
