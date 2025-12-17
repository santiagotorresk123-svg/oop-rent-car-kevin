package co.edu.sena.kevinsoler.semana8.servicio;

import co.edu.sena.kevinsoler.semana8.modelo.*;
import co.edu.sena.kevinsoler.semana8.excepciones.*;

import java.time.LocalDate;
import java.util.*;

/**
 * Clase GestorReservas
 * Gestiona las reservas usando ArrayList y HashMap.
 */
public class GestorReservas {
    // Ejercicio 1: ArrayList con Generics
    private List<Reserva> historial = new ArrayList<>();

    // Ejercicio 2: HashMap para búsqueda rápida
    private Map<String, Reserva> reservasPorCodigo = new HashMap<>();
    private Map<String, List<Reserva>> reservasPorCliente = new HashMap<>();

    // Agregar reserva
    public void agregar(Reserva r) throws ReservaInvalidaException, DisponibilidadException {
        if (reservasPorCodigo.containsKey(r.getCodigo())) {
            throw new ReservaInvalidaException("Ya existe reserva con código: " + r.getCodigo());
        }
        if (!r.getVehiculo().isDisponible()) {
            throw new DisponibilidadException("El vehículo no está disponible");
        }

        reservasPorCodigo.put(r.getCodigo(), r);
        historial.add(r);
        r.getVehiculo().setDisponible(false);

        reservasPorCliente.computeIfAbsent(r.getCliente().getId(), k -> new ArrayList<>()).add(r);
    }

    // Buscar por código
    public Reserva buscarPorCodigo(String codigo) {
        return reservasPorCodigo.get(codigo);
    }

    // Validar existencia
    public boolean existe(String codigo) {
        return reservasPorCodigo.containsKey(codigo);
    }

    // Eliminar reserva
    public Reserva eliminar(String codigo) {
        Reserva r = reservasPorCodigo.remove(codigo);
        if (r != null) {
            historial.remove(r);
            reservasPorCliente.get(r.getCliente().getId()).remove(r);
            r.getVehiculo().setDisponible(true);
        }
        return r;
    }

    // Obtener por índice
    public Reserva obtener(int indice) {
        return historial.get(indice);
    }

    // Cantidad total
    public int cantidad() {
        return historial.size();
    }

    // Listar todas
    public List<Reserva> listarTodas() {
        return new ArrayList<>(historial);
    }

    // Obtener reservas por cliente
    public List<Reserva> obtenerReservasDeCliente(String idCliente) {
        return reservasPorCliente.getOrDefault(idCliente, new ArrayList<>());
    }

    // Ejercicio 3: Filtrar por precio
    public List<Reserva> filtrarPorPrecio(double min, double max) {
        List<Reserva> resultado = new ArrayList<>();
        for (Reserva r : historial) {
            if (r.getPrecio() >= min && r.getPrecio() <= max) {
                resultado.add(r);
            }
        }
        return resultado;
    }

    // Filtrar por mes y año
    public List<Reserva> filtrarPorMes(int mes, int año) {
        List<Reserva> resultado = new ArrayList<>();
        for (Reserva r : historial) {
            if (r.getFecha().getMonthValue() == mes && r.getFecha().getYear() == año) {
                resultado.add(r);
            }
        }
        return resultado;
    }

    // Total de ventas
    public double calcularTotalVentas() {
        double total = 0;
        for (Reserva r : historial) {
            total += r.getPrecio();
        }
        return total;
    }

    // Promedio de precios
    public double calcularPromedioPrecio() {
        if (historial.isEmpty()) return 0;
        return calcularTotalVentas() / historial.size();
    }

    // Reserva más cara
    public Reserva obtenerReservaMasCara() {
        if (historial.isEmpty()) return null;
        Reserva maxima = historial.get(0);
        for (Reserva r : historial) {
            if (r.getPrecio() > maxima.getPrecio()) {
                maxima = r;
            }
        }
        return maxima;
    }

    // Conteo por tipo de vehículo
    public Map<String, Integer> contarPorTipo() {
        Map<String, Integer> conteo = new HashMap<>();
        for (Reserva r : historial) {
            String tipo = r.getTipo();
            conteo.put(tipo, conteo.getOrDefault(tipo, 0) + 1);
        }
        return conteo;
    }
}
