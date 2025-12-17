package co.edu.sena.kevinsoler.semana2;
import co.edu.sena.kevinsoler.semana1.Vehiculo;
import co.edu.sena.kevinsoler.semana1.Cliente;
public class Reserva {
    private Cliente cliente;
    private Vehiculo vehiculo;
    private String fechaReserva;

    public Reserva(Cliente cliente, Vehiculo vehiculo, String fechaReserva) {
        this.cliente = cliente;
        this.vehiculo = vehiculo;
        this.fechaReserva = fechaReserva;
    }

    public String obtenerResumen() {
        return "Reserva: " + cliente.getNombre() + " → " + vehiculo.getModelo() +
                " el " + fechaReserva;
    }

    // Getters y setters
    public Cliente getCliente() { return cliente; }
    public Vehiculo getVehiculo() { return vehiculo; }
    public String getFechaReserva() { return fechaReserva; }

    public void setFechaReserva(String fechaReserva) { this.fechaReserva = fechaReserva; }
}