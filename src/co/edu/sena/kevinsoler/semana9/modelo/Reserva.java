package co.edu.sena.kevinsoler.semana9.modelo;

import java.time.LocalDate;

/**
 * Clase Reserva
 * Representa una reserva de un vehículo por un cliente.
 */
public class Reserva {
    private String codigo;
    private Cliente cliente;
    private Vehiculo vehiculo;
    private LocalDate fecha;
    private int dias;
    private double precio;

    // ✅ Constructor que coincide con el uso en Main
    public Reserva(String codigo, Cliente cliente, Vehiculo vehiculo, LocalDate fecha, int dias) {
        if (!codigo.matches("R\\d{3}")) {
            throw new IllegalArgumentException("Código inválido. Debe ser R###");
        }
        if (dias <= 0) {
            throw new IllegalArgumentException("Los días deben ser mayores a 0");
        }
        this.codigo = codigo;
        this.cliente = cliente;
        this.vehiculo = vehiculo;
        this.fecha = fecha;
        this.dias = dias;
        this.precio = vehiculo.calcularTarifa(dias);
    }

    // === Getters y Setters ===
    public String getCodigo() { return codigo; }
    public Cliente getCliente() { return cliente; }
    public Vehiculo getVehiculo() { return vehiculo; }
    public LocalDate getFecha() { return fecha; }
    public int getDias() { return dias; }
    public double getPrecio() { return precio; }

    public void setDias(int dias) {
        this.dias = dias;
        this.precio = vehiculo.calcularTarifa(dias);
    }

    @Override
    public String toString() {
        return "Reserva " + codigo + " de " + cliente.getNombre() +
                " para " + vehiculo.getModelo() +
                " (" + dias + " días, $" + precio + ")";
    }
}
