package co.edu.sena.kevinsoler.semana9.modelo;

/**
 * Clase Moto
 * Hijo de Vehiculo. Sobrescribe calcularTarifa.
 */
public class Moto extends Vehiculo {
    public Moto(String placa, String modelo, boolean disponible) {
        super(placa, modelo, disponible);
    }

    @Override
    public double calcularTarifa(int dias) {
        return dias * 50000; // tarifa base moto
    }

    @Override
    public String toString() {
        return "Moto: " + getModelo() + " [" + getPlaca() + "]";
    }
}
