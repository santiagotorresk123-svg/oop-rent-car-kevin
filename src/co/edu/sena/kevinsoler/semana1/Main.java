package co.edu.sena.kevinsoler.semana1;

import co.edu.sena.kevinsoler.semana2.ContratoAlquiler;
import co.edu.sena.kevinsoler.semana2.GestorReservas;
import co.edu.sena.kevinsoler.semana2.Reserva;

public class Main {
    public static void main(String[] args) {
                Vehiculo v1 = new Vehiculo("ABC123", "Toyota Corolla", 120000, true);
                Vehiculo v2 = new Vehiculo("XYZ789", "Mazda CX-5", 200000, true);
                Vehiculo v3 = new Vehiculo("LMN456", "Renault Logan", 95000, false);

                Cliente c1 = new Cliente("Laura Gómez", "1029384756", "3104567890");

                System.out.println("=== Información del Cliente ===");
                c1.mostrarDatos();

                System.out.println("\n=== Vehículos Disponibles ===");
                v1.mostrarInfo();
                System.out.println("Costo por 3 días: $" + v1.calcularCosto(3));

                System.out.println("\n---");
                v2.mostrarInfo();
                System.out.println("Costo por 5 días: $" + v2.calcularCosto(5));

                System.out.println("\n---");
                v3.mostrarInfo();
            }
        }
