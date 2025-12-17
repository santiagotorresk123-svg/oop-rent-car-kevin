package co.edu.sena.kevinsoler.semana2;

import java.util.ArrayList;

public class GestorReservas {
    private ArrayList<Reserva> reservas;

    public GestorReservas() {
        this.reservas = new ArrayList<>();
    }

    public void agregarReserva(Reserva reserva) {
        reservas.add(reserva);
    }

    public void mostrarReservas() {
        for (Reserva r : reservas) {
            System.out.println(r.obtenerResumen());
        }
    }

    public int totalReservas() {
        return reservas.size();
    }
}
