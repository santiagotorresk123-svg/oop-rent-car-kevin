package co.edu.sena.kevinsoler.semana7;

import co.edu.sena.kevinsoler.semana7.modelo.Cliente;
import co.edu.sena.kevinsoler.semana7.modelo.Vehiculo;
import co.edu.sena.kevinsoler.semana7.servicio.GestorReservas;
import co.edu.sena.kevinsoler.semana7.excepciones.ReservaInvalidaException;
import co.edu.sena.kevinsoler.semana7.excepciones.DisponibilidadException;

import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Sistema de Alquiler de Vehículos - Semana 07 ===\n");

        GestorReservas gestor = new GestorReservas();
        Cliente cliente = new Cliente("Ana García", "ana@mail.com");
        Vehiculo carro = new Vehiculo("ABC123", "Toyota Corolla", true);

        // Caso 1: Reserva válida ✅
        System.out.println("--- Caso 1: Reserva válida ---");
        try {
            gestor.agregarReserva("R001", cliente, carro, LocalDate.now(), 3, 150000);
        } catch (ReservaInvalidaException | DisponibilidadException e) {
            System.err.println("❌ Error: " + e.getMessage());
        }

        // Caso 2: Código inválido ❌
        System.out.println("\n--- Caso 2: Código inválido ---");
        try {
            gestor.agregarReserva("XYZ", cliente, carro, LocalDate.now(), 2, 120000);
        } catch (ReservaInvalidaException e) {
            System.err.println("❌ Código incorrecto: " + e.getMessage());
        } catch (DisponibilidadException e) {
            System.err.println("❌ Sin disponibilidad: " + e.getMessage());
        }

        // Caso 3: Precio inválido ❌
        System.out.println("\n--- Caso 3: Precio negativo ---");
        try {
            gestor.agregarReserva("R002", cliente, carro, LocalDate.now(), 2, -50000);
        } catch (ReservaInvalidaException e) {
            System.err.println("❌ Precio inválido: " + e.getMessage());
        } catch (DisponibilidadException e) {
            System.err.println("❌ Sin disponibilidad: " + e.getMessage());
        }

        // Caso 4: Vehículo no disponible ❌
        System.out.println("\n--- Caso 4: Vehículo no disponible ---");
        try {
            gestor.agregarReserva("R003", cliente, carro, LocalDate.now(), 2, 200000);
        } catch (ReservaInvalidaException e) {
            System.err.println("❌ Reserva inválida: " + e.getMessage());
        } catch (DisponibilidadException e) {
            System.err.println("❌ Disponibilidad: " + e.getMessage());
        }

        // Caso 5: Recuperación después de error ✅
        System.out.println("\n--- Caso 5: Recuperación con otro vehículo ---");
        Vehiculo moto = new Vehiculo("XYZ789", "Yamaha FZ", true);
        try {
            gestor.agregarReserva("R004", cliente, moto, LocalDate.now(), 2, 180000);
        } catch (ReservaInvalidaException | DisponibilidadException e) {
            System.err.println("❌ Error: " + e.getMessage());
        }

        System.out.println("\n✅ Semana 07 completada: Excepciones y paquetes funcionando correctamente.");
    }
}
