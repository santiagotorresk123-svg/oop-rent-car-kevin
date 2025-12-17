package co.edu.sena.kevinsoler.semana9.modelo;
/**
 * Clase abstracta Vehiculo
 * Padre de Carro y Moto. Aplica herencia y polimorfismo.
 */
public abstract class Vehiculo {
    private String placa;
    private String modelo;
    private boolean disponible;

    public Vehiculo(String placa, String modelo, boolean disponible) {
        this.placa = placa;
        this.modelo = modelo;
        this.disponible = disponible;
    }

    public String getPlaca() { return placa; }
    public String getModelo() { return modelo; }
    public boolean isDisponible() { return disponible; }
    public void setDisponible(boolean disponible) { this.disponible = disponible; }

    // Método abstracto → polimorfismo
    public abstract double calcularTarifa(int dias);

    @Override
    public String toString() {
        return modelo + " [" + placa + "] - Disponible: " + disponible;
    }
}

