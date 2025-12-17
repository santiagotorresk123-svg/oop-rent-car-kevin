package co.edu.sena.kevinsoler.semana3;

public class ContratoAlquiler {
    private String numeroContrato;
    private Vehiculo vehiculo;
    private Cliente cliente;
    private int diasAlquiler;

    public ContratoAlquiler(String numeroContrato, Vehiculo vehiculo, Cliente cliente, int diasAlquiler) {
        setNumeroContrato(numeroContrato);
        setVehiculo(vehiculo);
        setCliente(cliente);
        setDiasAlquiler(diasAlquiler);
    }

    // Getters
    public String getNumeroContrato() { return numeroContrato; }
    public Vehiculo getVehiculo() { return vehiculo; }
    public Cliente getCliente() { return cliente; }
    public int getDiasAlquiler() { return diasAlquiler; }

    // Setters con validación
    public void setNumeroContrato(String numeroContrato) {
        if (numeroContrato != null && !numeroContrato.isEmpty()) {
            this.numeroContrato = numeroContrato;
        } else {
            throw new IllegalArgumentException("Número de contrato inválido");
        }
    }

    public void setVehiculo(Vehiculo vehiculo) {
        if (vehiculo != null) {
            this.vehiculo = vehiculo;
        } else {
            throw new IllegalArgumentException("Vehículo inválido");
        }
    }

    public void setCliente(Cliente cliente) {
        if (cliente != null) {
            this.cliente = cliente;
        } else {
            throw new IllegalArgumentException("Cliente inválido");
        }
    }

    public void setDiasAlquiler(int diasAlquiler) {
        if (diasAlquiler > 0) {
            this.diasAlquiler = diasAlquiler;
        } else {
            throw new IllegalArgumentException("Los días deben ser positivos");
        }
    }

    // Métodos de negocio
    public double calcularTotal() {
        return vehiculo.calcularCosto(diasAlquiler);
    }

    public String resumenContrato() {
        return "Contrato #" + numeroContrato + ": " + cliente.getNombre() + " alquiló " +
                vehiculo.getModelo() + " por " + diasAlquiler + " días. Total: $" + calcularTotal();
    }
}

