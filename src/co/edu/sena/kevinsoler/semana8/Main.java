package co.edu.sena.kevinsoler.semana8;

import co.edu.sena.kevinsoler.semana8.modelo.*;
import co.edu.sena.kevinsoler.semana8.servicio.GestorReservas;
import co.edu.sena.kevinsoler.semana8.excepciones.*;

import java.time.LocalDate;
import java.util.*;

/**
 * Clase Main
 * Demuestra todas las funcionalidades de Semana 08 con menú interactivo.
 */
public class Main {
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        GestorReservas gestor = new GestorReservas();
        int opcion;

        do {
            System.out.println("\n=== SISTEMA DE GESTIÓN DE RESERVAS ===");
            System.out.println("1. Agregar reserva");
            System.out.println("2. Buscar por código");
            System.out.println("3. Listar todas");
            System.out.println("4. Filtrar por precio");
            System.out.println("5. Ver estadísticas");
            System.out.println("6. Eliminar reserva");
            System.out.println("0. Salir");
            System.out.print("Opción: ");
            opcion = scanner.nextInt();
            scanner.nextLine(); // limpiar buffer

            switch (opcion) {
                case 1 -> agregarReserva(gestor);
                case 2 -> buscarReserva(gestor);
                case 3 -> listarTodas(gestor);
                case 4 -> filtrarPorPrecio(gestor);
                case 5 -> mostrarEstadisticas(gestor);
                case 6 -> eliminarReserva(gestor);
                case 0 -> System.out.println("¡Hasta luego!");
                default -> System.out.println("Opción inválida");
            }
        } while (opcion != 0);
    }

    private static void agregarReserva(GestorReservas gestor) {
        try {
            System.out.print("Código (formato R###): ");
            String codigo = scanner.nextLine();

            Cliente cliente = new Cliente("C001", "Ana García", "ana@mail.com");
            Vehiculo vehiculo = new Vehiculo("ABC123", "Toyota Corolla", "Carro", true);

            System.out.print("Días de alquiler: ");
            int dias = scanner.nextInt();
            System.out.print("Precio total: ");
            double precio = scanner.nextDouble();
            scanner.nextLine(); // limpiar buffer

            Reserva r = new Reserva(codigo, cliente, vehiculo, LocalDate.now(), dias, precio);
            gestor.agregar(r);
            System.out.println("✅ Reserva agregada: " + r);
        } catch (ReservaInvalidaException | DisponibilidadException | IllegalArgumentException e) {
            System.err.println("❌ Error: " + e.getMessage());
        }
    }

    private static void buscarReserva(GestorReservas gestor) {
        System.out.print("Código a buscar: ");
        String codigo = scanner.nextLine();
        Reserva r = gestor.buscarPorCodigo(codigo);
        System.out.println(r != null ? "Encontrada: " + r : "No existe reserva con código: " + codigo);
    }

    private static void listarTodas(GestorReservas gestor) {
        System.out.println("\n=== LISTADO DE RESERVAS ===");
        for (Reserva r : gestor.listarTodas()) {
            System.out.println(r);
        }
    }

    private static void filtrarPorPrecio(GestorReservas gestor) {
        System.out.print("Precio mínimo: ");
        double min = scanner.nextDouble();
        System.out.print("Precio máximo: ");
        double max = scanner.nextDouble();
        scanner.nextLine(); // limpiar buffer

        List<Reserva> resultado = gestor.filtrarPorPrecio(min, max);
        System.out.println("\nReservas en rango:");
        for (Reserva r : resultado) {
            System.out.println(r);
        }
    }

    private static void mostrarEstadisticas(GestorReservas gestor) {
        System.out.println("\n=== ESTADÍSTICAS ===");
        System.out.println("Total reservas: " + gestor.cantidad());
        System.out.println("Total ventas: $" + gestor.calcularTotalVentas());
        System.out.println("Promedio: $" + gestor.calcularPromedioPrecio());

        Reserva maxima = gestor.obtenerReservaMasCara();
        if (maxima != null) {
            System.out.println("Más cara: " + maxima);
        }

        System.out.println("\nConteo por tipo:");
        Map<String, Integer> conteo = gestor.contarPorTipo();
        for (Map.Entry<String, Integer> entry : conteo.entrySet()) {
            System.out.println("  " + entry.getKey() + ": " + entry.getValue());
        }
    }

    private static void eliminarReserva(GestorReservas gestor) {
        System.out.print("Código a eliminar: ");
        String codigo = scanner.nextLine();
        Reserva r = gestor.eliminar(codigo);
        System.out.println(r != null ? "Reserva eliminada: " + codigo : "No existe reserva con código: " + codigo);
    }
}

