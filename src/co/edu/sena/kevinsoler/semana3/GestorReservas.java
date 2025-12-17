package co.edu.sena.kevinsoler.semana3;

import java.util.ArrayList;

public class GestorReservas {
    private ArrayList<Reserva> reservas;

    public GestorReservas() {
        reservas = new ArrayList<>();
    }

    public void agregarReserva(Reserva reserva) {
        if (reserva != null) {
            reservas.add(reserva);
        } else {
            throw new IllegalArgumentException("Reserva inválida");
        }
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

