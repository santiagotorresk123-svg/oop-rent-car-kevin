package co.edu.sena.kevinsoler.semana5;

public class Vehiculo {
    protected String placa;
    protected String modelo;
    protected double tarifaDiaria;
    protected boolean disponible;

    public Vehiculo(String placa, String modelo, double tarifaDiaria, boolean disponible) {
        this.placa = placa;
        this.modelo = modelo;
        this.tarifaDiaria = tarifaDiaria;
        this.disponible = disponible;
    }

    public void mostrarInfo() {
        System.out.println("Placa: " + placa);
        System.out.println("Modelo: " + modelo);
        System.out.println("Tarifa diaria: $" + tarifaDiaria);
        System.out.println("Disponible: " + disponible);
    }

    public double calcularCosto(int dias) {
        return tarifaDiaria * dias;
    }

    public String obtenerDescripcion() {
        return "Vehículo genérico: " + modelo;
    }
}
