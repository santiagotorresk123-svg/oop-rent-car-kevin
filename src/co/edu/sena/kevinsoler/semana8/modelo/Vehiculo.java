package co.edu.sena.kevinsoler.semana8.modelo;;

/**
 * Clase Vehiculo
 * Representa un vehículo disponible para alquiler.
 */
public class Vehiculo {
    private String placa;
    private String modelo;
    private String tipo; // carro, moto, camion
    private boolean disponible;

    // Constructor
    public Vehiculo(String placa, String modelo, String tipo, boolean disponible) {
        this.placa = placa;
        this.modelo = modelo;
        this.tipo = tipo;
        this.disponible = disponible;
    }

    // Getters y Setters
    public String getPlaca() { return placa; }
    public String getModelo() { return modelo; }
    public String getTipo() { return tipo; }
    public boolean isDisponible() { return disponible; }
    public void setDisponible(boolean disponible) { this.disponible = disponible; }

    // toString
    @Override
    public String toString() {
        return tipo + " " + modelo + " [" + placa + "] - Disponible: " + disponible;
    }
}
