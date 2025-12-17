package co.edu.sena.kevinsoler.semana9.servicio;

import co.edu.sena.kevinsoler.semana9.modelo.*;
import co.edu.sena.kevinsoler.semana9.excepciones.*;

import java.util.*;

/**
 * Clase GestorReservas
 * Gestiona reservas con ArrayList y HashMap.
 */
public class GestorReservas {
    private List<Reserva> historial = new ArrayList<>();
    private Map<String, Reserva> reservasPorCodigo = new HashMap<>();

    public void agregar(Reserva r) throws ReservaInvalidaException, DisponibilidadException {
        if (reservasPorCodigo.containsKey(r.getCodigo())) {
            throw new ReservaInvalidaException("Código duplicado: " + r.getCodigo());
        }
        if (!r.getVehiculo().isDisponible()) {
            throw new DisponibilidadException("Vehículo no disponible");
        }
        reservasPorCodigo.put(r.getCodigo(), r);
        historial.add(r);
        r.getVehiculo().setDisponible(false);
    }

    public Reserva buscarPorCodigo(String codigo) { return reservasPorCodigo.get(codigo); }
    public List<Reserva> listarTodas() { return new ArrayList<>(historial); }

    public void actualizar(String codigo, int nuevosDias) {
        Reserva r = reservasPorCodigo.get(codigo);
        if (r != null) r.setDias(nuevosDias);
    }

    public Reserva eliminar(String codigo) {
        Reserva r = reservasPorCodigo.remove(codigo);
        if (r != null) historial.remove(r);
        return r;
    }

    public double calcularTotalVentas() {
        double total = 0;
        for (Reserva r : historial) total += r.getPrecio();
        return total;
    }
}
