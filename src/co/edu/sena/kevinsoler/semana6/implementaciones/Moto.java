package co.edu.sena.kevinsoler.semana6.implementaciones;

import co.edu.sena.kevinsoler.semana6.abstractas.Vehiculo;
import co.edu.sena.kevinsoler.semana6.interfaces.Reservable;

public class Moto extends Vehiculo implements Reservable {
    private int cilindrada;

    public Moto(String placa, String modelo, double tarifaDiaria, boolean disponible, int cilindrada) {
        super(placa, modelo, tarifaDiaria, disponible);
        this.cilindrada = cilindrada;
    }

    @Override
    public double calcularCosto(int dias) {
        return tarifaDiaria * dias + (cilindrada * 0.1);
    }

    @Override
    public String obtenerDescripcion() {
        return "Moto: " + modelo + " de " + cilindrada + " cc";
    }

    @Override
    public boolean verificarDisponibilidad() {
        return disponible;
    }

    @Override
    public void realizarReserva(String cliente, int dias) {
        if (disponible) {
            disponible = false;
            System.out.println("Reserva realizada para " + cliente + " por " + dias + " días.");
        } else {
            System.out.println("La moto no está disponible.");
        }
    }

    @Override
    public void cancelarReserva() {
        disponible = true;
        System.out.println("Reserva cancelada. La moto está disponible nuevamente.");
    }
}
