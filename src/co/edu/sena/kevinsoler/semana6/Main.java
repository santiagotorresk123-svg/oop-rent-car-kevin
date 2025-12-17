package co.edu.sena.kevinsoler.semana6;

import co.edu.sena.kevinsoler.semana6.abstractas.Vehiculo;
import co.edu.sena.kevinsoler.semana6.implementaciones.Carro;
import co.edu.sena.kevinsoler.semana6.implementaciones.Moto;
import co.edu.sena.kevinsoler.semana6.implementaciones.Camion;
import co.edu.sena.kevinsoler.semana6.interfaces.Reservable;
import co.edu.sena.kevinsoler.semana6.interfaces.Calificable;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<Vehiculo> vehiculos = new ArrayList<>();

        Carro carro = new Carro("ABC123", "Toyota Corolla", 120000, true, 4);
        Moto moto = new Moto("XYZ789", "Yamaha FZ", 80000, true, 150);
        Camion camion = new Camion("LMN456", "Volvo FH", 300000, true, 10000);

        vehiculos.add(carro);
        vehiculos.add(moto);
        vehiculos.add(camion);

        System.out.println("=== DEMOSTRACIÓN DE ABSTRACCIÓN Y POLIMORFISMO ===");
        for (Vehiculo v : vehiculos) {
            v.mostrarInfo();
            System.out.println("Descripción: " + v.obtenerDescripcion());
            System.out.println("Costo por 3 días: $" + v.calcularCosto(3));
            System.out.println("---");
        }

        System.out.println("\n=== DEMOSTRACIÓN DE INTERFACES ===");
        Reservable r = carro;
        r.realizarReserva("Laura Gómez", 5);
        r.cancelarReserva();

        Calificable c = carro;
        c.agregarCalificacion(5, "Excelente servicio");
        c.agregarCalificacion(4, "Muy buen carro");
        System.out.println("Promedio de calificaciones: " + c.obtenerPromedioCalificaciones());
    }
}

