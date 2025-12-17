package co.edu.sena.kevinsoler.semana9.modelo;

/**
 * Clase Carro
 * Hijo de Vehiculo. Sobrescribe calcularTarifa.
 */
public class Carro extends Vehiculo {
    public Carro(String placa, String modelo, boolean disponible) {
        super(placa, modelo, disponible);
    }

    @Override
    public double calcularTarifa(int dias) {
        return dias * 100000; // tarifa base carro
    }

    @Override
    public String toString() {
        return "Carro: " + getModelo() + " [" + getPlaca() + "]";
    }
}
