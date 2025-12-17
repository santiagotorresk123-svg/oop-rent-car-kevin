package co.edu.sena.kevinsoler.semana4;

public class Vehiculo {
    protected String placa;
    protected String modelo;
    protected double tarifaDiaria;
    protected boolean disponible;

    // Constructor completo
    public Vehiculo(String placa, String modelo, double tarifaDiaria, boolean disponible) {
        this.placa = placa;
        this.modelo = modelo;
        this.tarifaDiaria = tarifaDiaria;
        this.disponible = disponible;
    }

    // Métodos heredables
    public void mostrarInfo() {
        System.out.println("Placa: " + placa);
        System.out.println("Modelo: " + modelo);
        System.out.println("Tarifa diaria: $" + tarifaDiaria);
        System.out.println("Disponible: " + disponible);
    }

    public double calcularCosto(int dias) {
        return tarifaDiaria * dias;
    }
}
