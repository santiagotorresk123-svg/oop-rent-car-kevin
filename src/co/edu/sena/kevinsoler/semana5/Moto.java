package co.edu.sena.kevinsoler.semana5;

public class Moto extends Vehiculo {
    private int cilindrada;

    public Moto(String placa, String modelo, double tarifaDiaria, boolean disponible, int cilindrada) {
        super(placa, modelo, tarifaDiaria, disponible);
        this.cilindrada = cilindrada;
    }

    @Override
    public void mostrarInfo() {
        super.mostrarInfo();
        System.out.println("Cilindrada: " + cilindrada + " cc");
    }

    @Override
    public String obtenerDescripcion() {
        return "Moto: " + modelo + " de " + cilindrada + " cc";
    }
}
