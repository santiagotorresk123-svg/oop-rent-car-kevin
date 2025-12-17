package co.edu.sena.kevinsoler.semana7.servicio;

import co.edu.sena.kevinsoler.semana7.modelo.Cliente;
import co.edu.sena.kevinsoler.semana7.modelo.Vehiculo;
import co.edu.sena.kevinsoler.semana7.modelo.Reserva;
import co.edu.sena.kevinsoler.semana7.excepciones.ReservaInvalidaException;
import co.edu.sena.kevinsoler.semana7.excepciones.DisponibilidadException;

import java.time.LocalDate;
import java.util.ArrayList;

public class GestorReservas {
    private ArrayList<Reserva> reservas = new ArrayList<>();
    private int cupoMaximo = 2; // para pruebas

    public void agregarReserva(String codigo, Cliente cliente, Vehiculo vehiculo,
                               LocalDate fecha, int dias, double precio)
            throws ReservaInvalidaException, DisponibilidadException {

        if (!codigo.matches("R\\d{3}")) {
            throw new ReservaInvalidaException("Código debe tener formato R### (ejemplo: R001)");
        }
        if (precio <= 0) {
            throw new ReservaInvalidaException("Precio debe ser mayor a 0");
        }
        if (dias <= 0) {
            throw new ReservaInvalidaException("Los días deben ser mayores a 0");
        }
        if (!vehiculo.isDisponible()) {
            throw new DisponibilidadException("El vehículo no está disponible");
        }

        long count = reservas.stream()
                .filter(r -> r.getFecha().equals(fecha))
                .count();
        if (count >= cupoMaximo) {
            throw new DisponibilidadException("No hay cupo disponible para la fecha: " + fecha);
        }

        Reserva nueva = new Reserva(codigo, cliente, vehiculo, fecha, dias, precio);
        reservas.add(nueva);
        vehiculo.setDisponible(false);
        System.out.println("✅ Reserva agregada: " + nueva);
    }
}
