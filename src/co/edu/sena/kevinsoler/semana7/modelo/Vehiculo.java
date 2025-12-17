package co.edu.sena.kevinsoler.semana7.modelo;

public class Vehiculo {
    private String placa;
    private String modelo;
    private boolean disponible;

    public Vehiculo(String placa, String modelo, boolean disponible) {
        if (placa == null || placa.isBlank()) {
            throw new IllegalArgumentException("La placa no puede estar vacía");
        }
        this.placa = placa;
        this.modelo = modelo;
        this.disponible = disponible;
    }

    public String getPlaca() { return placa; }
    public String getModelo() { return modelo; }
    public boolean isDisponible() { return disponible; }
    public void setDisponible(boolean disponible) { this.disponible = disponible; }

    @Override
    public String toString() {
        return modelo + " [" + placa + "] - Disponible: " + disponible;
    }
}

