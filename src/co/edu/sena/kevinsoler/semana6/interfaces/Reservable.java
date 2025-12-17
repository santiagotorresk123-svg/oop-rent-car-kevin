package co.edu.sena.kevinsoler.semana6.interfaces;

public interface Reservable {
    boolean verificarDisponibilidad();
    void realizarReserva(String cliente, int dias);
    void cancelarReserva();
}

