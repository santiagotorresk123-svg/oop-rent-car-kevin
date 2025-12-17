package co.edu.sena.kevinsoler.semana6.implementaciones;

import co.edu.sena.kevinsoler.semana6.abstractas.Vehiculo;

public class Camion extends Vehiculo {
    private double capacidadCarga;

    public Camion(String placa, String modelo, double tarifaDiaria, boolean disponible, double capacidadCarga) {
        super(placa, modelo, tarifaDiaria, disponible);
        this.capacidadCarga = capacidadCarga;
    }

    @Override
    public double calcularCosto(int dias) {
        return tarifaDiaria * dias + (capacidadCarga * 50);
    }

    @Override
    public String obtenerDescripcion() {
        return "Camión: " + modelo + " con capacidad de " + capacidadCarga + " kg";
    }
}

