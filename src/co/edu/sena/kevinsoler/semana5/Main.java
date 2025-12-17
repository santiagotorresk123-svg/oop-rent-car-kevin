package co.edu.sena.kevinsoler.semana5;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        GestorVehiculos gestor = new GestorVehiculos();

        Vehiculo v1 = new Carro("ABC123", "Toyota Corolla", 120000, true, 4);
        Vehiculo v2 = new Moto("XYZ789", "Yamaha FZ", 80000, true, 150);
        Vehiculo v3 = new Carro("LMN456", "Mazda CX-5", 200000, false, 5);

        gestor.agregarVehiculo(v1);
        gestor.agregarVehiculo(v2);
        gestor.agregarVehiculo(v3);

        gestor.mostrarTodos();

        System.out.println("\n=== BÚSQUEDA POR PLACA ===");
        Vehiculo encontrado = gestor.buscarVehiculo("XYZ789");
        if (encontrado != null) {
            encontrado.mostrarInfo();
        }

        System.out.println("\n=== BÚSQUEDA POR MODELO ===");
        ArrayList<Vehiculo> encontrados = gestor.buscarVehiculo("Mazda CX-5", true);
        for (Vehiculo v : encontrados) {
            v.mostrarInfo();
        }
    }
}
