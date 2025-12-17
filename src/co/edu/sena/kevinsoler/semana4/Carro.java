package co.edu.sena.kevinsoler.semana4;

public class Carro extends Vehiculo {
    private int puertas;

    public Carro(String placa, String modelo, double tarifaDiaria, boolean disponible, int puertas) {
        super(placa, modelo, tarifaDiaria, disponible); // Llamada al constructor padre
        this.puertas = puertas;
    }

    @Override
    public void mostrarInfo() {
        super.mostrarInfo();
        System.out.println("Puertas: " + puertas);
    }
}
