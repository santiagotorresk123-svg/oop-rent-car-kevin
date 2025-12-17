package co.edu.sena.kevinsoler.semana8.modelo;

import java.time.LocalDate;

/**
 * Clase Reserva
 * Representa una reserva realizada por un cliente para un vehículo.
 */
public class Reserva {
    private String codigo;
    private Cliente cliente;
    private Vehiculo vehiculo;
    private LocalDate fecha;
    private int dias;
    private double precio;

    // Constructor
    public Reserva(String codigo, Cliente cliente, Vehiculo vehiculo, LocalDate fecha, int dias, double precio) {
        if (!codigo.matches("R\\d{3}")) throw new IllegalArgumentException("Código inválido. Debe ser R###");
        if (dias <= 0) throw new IllegalArgumentException("Los días deben ser mayores a 0");
        if (precio <= 0) throw new IllegalArgumentException("El precio debe ser mayor a 0");
        this.codigo = codigo;
        this.cliente = cliente;
        this.vehiculo = vehiculo;
        this.fecha = fecha;
        this.dias = dias;
        this.precio = precio;
    }

    // Getters
    public String getCodigo() { return codigo; }
    public Cliente getCliente() { return cliente; }
    public Vehiculo getVehiculo() { return vehiculo; }
    public LocalDate getFecha() { return fecha; }
    public int getDias() { return dias; }
    public double getPrecio() { return precio; }
    public String getTipo() { return vehiculo.getTipo(); }

    // toString
    @Override
    public String toString() {
        return "Reserva " + codigo + " de " + cliente.getNombre() +
                " para " + vehiculo.getModelo() + " (" + dias + " días, $" + precio + ")";
    }
}
