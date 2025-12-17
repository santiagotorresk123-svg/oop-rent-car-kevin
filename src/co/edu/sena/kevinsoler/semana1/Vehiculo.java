package co.edu.sena.kevinsoler.semana1;
public class Vehiculo {
    // Atributos
    private String placa;
    private String modelo;
    private double tarifaDiaria;
    private boolean disponible;

    // Constructor
    public Vehiculo(String placa, String modelo, double tarifaDiaria, boolean disponible) {
        this.placa = placa;
        this.modelo = modelo;
        this.tarifaDiaria = tarifaDiaria;
        this.disponible = disponible;
    }
    public String getModelo() {
        return modelo;
    }

    // Métodos
    public void mostrarInfo() {
        System.out.println("Placa: " + placa);
        System.out.println("Modelo: " + modelo);
        System.out.println("Tarifa Diaria: $" + tarifaDiaria);
        System.out.println("Disponible: " + (disponible ? "Sí" : "No"));
    }

    public double calcularCosto(int dias) {
        return tarifaDiaria * dias;
    }

    public void cambiarDisponibilidad(boolean estado) {
        this.disponible = estado;
    }
}


