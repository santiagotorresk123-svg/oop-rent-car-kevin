package co.edu.sena.kevinsoler.semana2;
import co.edu.sena.kevinsoler.semana1.Vehiculo;
import co.edu.sena.kevinsoler.semana1.Cliente;
public class Main {
    public static void main(String[] args) {
        // Crear cliente y vehículos
        Cliente cliente1 = new Cliente("Santiago Torres", "123456789", "3101234567");
        Vehiculo vehiculo1 = new Vehiculo("ABC123", "Chevrolet Spark", 100000, true);
        Vehiculo vehiculo2 = new Vehiculo("XYZ789", "Kia Sportage", 180000, true);

        // Crear reservas
        Reserva reserva1 = new Reserva(cliente1, vehiculo1, "2025-11-25");
        Reserva reserva2 = new Reserva(cliente1, vehiculo2, "2025-12-01");

        // Crear gestor y agregar reservas
        GestorReservas gestor = new GestorReservas();
        gestor.agregarReserva(reserva1);
        gestor.agregarReserva(reserva2);

        // Mostrar resultados
        gestor.mostrarReservas();
        System.out.println("Total de reservas: " + gestor.totalReservas());

        // Crear contrato de alquiler
        ContratoAlquiler contrato = new ContratoAlquiler("C001", vehiculo2, cliente1, 5);
        System.out.println("\n" + contrato.resumenContrato());
    }
}