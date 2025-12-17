package co.edu.sena.kevinsoler.semana5;

import java.util.ArrayList;

public class GestorVehiculos {
    private ArrayList<Vehiculo> listaVehiculos;

    public GestorVehiculos() {
        listaVehiculos = new ArrayList<>();
    }

    // Método polimórfico
    public void agregarVehiculo(Vehiculo v) {
        listaVehiculos.add(v);
        System.out.println("Vehículo agregado: " + v.obtenerDescripcion());
    }

    // Sobrecarga: buscar por placa
    public Vehiculo buscarVehiculo(String placa) {
        for (Vehiculo v : listaVehiculos) {
            if (v.placa.equalsIgnoreCase(placa)) {
                return v;
            }
        }
        return null;
    }

    // Sobrecarga: buscar por modelo
    public ArrayList<Vehiculo> buscarVehiculo(String modelo, boolean porModelo) {
        ArrayList<Vehiculo> resultado = new ArrayList<>();
        for (Vehiculo v : listaVehiculos) {
            if (v.modelo.equalsIgnoreCase(modelo)) {
                resultado.add(v);
            }
        }
        return resultado;
    }

    // Método polimórfico
    public void mostrarTodos() {
        System.out.println("\n=== LISTA DE VEHÍCULOS ===");
        for (Vehiculo v : listaVehiculos) {
            v.mostrarInfo(); // Dynamic binding
            System.out.println("Descripción: " + v.obtenerDescripcion());
            System.out.println("---");
        }
    }
}

