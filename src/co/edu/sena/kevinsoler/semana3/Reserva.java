package co.edu.sena.kevinsoler.semana3;

public class Reserva {
    private Cliente cliente;
    private Vehiculo vehiculo;
    private String fechaReserva;

    public Reserva(Cliente cliente, Vehiculo vehiculo, String fechaReserva) {
        setCliente(cliente);
        setVehiculo(vehiculo);
        setFechaReserva(fechaReserva);
    }

    // Getters
    public Cliente getCliente() { return cliente; }
    public Vehiculo getVehiculo() { return vehiculo; }
    public String getFechaReserva() { return fechaReserva; }

    // Setters con validación
    public void setCliente(Cliente cliente) {
        if (cliente != null) {
            this.cliente = cliente;
        } else {
            throw new IllegalArgumentException("Cliente inválido");
        }
    }

    public void setVehiculo(Vehiculo vehiculo) {
        if (vehiculo != null) {
            this.vehiculo = vehiculo;
        } else {
            throw new IllegalArgumentException("Vehículo inválido");
        }
    }

    public void setFechaReserva(String fechaReserva) {
        if (fechaReserva != null && fechaReserva.matches("\\d{4}-\\d{2}-\\d{2}")) {
            this.fechaReserva = fechaReserva;
        } else {
            throw new IllegalArgumentException("Fecha inválida (formato esperado: YYYY-MM-DD)");
        }
    }

    public String obtenerResumen() {
        return "Reserva: " + cliente.getNombre() + " → " + vehiculo.getModelo() +
                " el " + fechaReserva;
    }
}

