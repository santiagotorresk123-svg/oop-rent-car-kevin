package co.edu.sena.kevinsoler.semana5;

public class Carro extends Vehiculo {
    private int puertas;

    public Carro(String placa, String modelo, double tarifaDiaria, boolean disponible, int puertas) {
        super(placa, modelo, tarifaDiaria, disponible);
        this.puertas = puertas;
    }

    @Override
    public void mostrarInfo() {
        super.mostrarInfo();
        System.out.println("Puertas: " + puertas);
    }

    @Override
    public String obtenerDescripcion() {
        return "Carro: " + modelo + " con " + puertas + " puertas";
    }
}
