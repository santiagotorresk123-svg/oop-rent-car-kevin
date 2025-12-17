package co.edu.sena.kevinsoler.semana3;

public class Main {
    public static void main(String[] args) {
        Cliente cliente1 = new Cliente("Santiago", "123456789", "3101234567");
        Vehiculo vehiculo1 = new Vehiculo("ABC123", "Mazda 3", 120000, true);

        Reserva reserva = new Reserva(cliente1, vehiculo1, "2025-12-20");
        ContratoAlquiler contrato = new ContratoAlquiler("C002", vehiculo1, cliente1, 3);

        GestorReservas gestor = new GestorReservas();
        gestor.agregarReserva(reserva);

        gestor.mostrarReservas();
        System.out.println(contrato.resumenContrato());
    }
}

