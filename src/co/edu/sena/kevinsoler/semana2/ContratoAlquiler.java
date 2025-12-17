package co.edu.sena.kevinsoler.semana2;
import co.edu.sena.kevinsoler.semana1.Vehiculo;
import co.edu.sena.kevinsoler.semana1.Cliente;
public class ContratoAlquiler {
        private String numeroContrato;
        private Vehiculo vehiculo;
        private Cliente cliente;
        private int diasAlquiler;


        public ContratoAlquiler(String numeroContrato, Vehiculo vehiculo, Cliente cliente, int diasAlquiler) {
            this.numeroContrato = numeroContrato;
            this.vehiculo = vehiculo;
            this.cliente = cliente;
            this.diasAlquiler = diasAlquiler;
        }

        public double calcularTotal() {
            return vehiculo.calcularCosto(diasAlquiler);
        }

        public String resumenContrato() {
            return "Contrato #" + numeroContrato + ": " + cliente.getNombre() + " alquiló " +
                    vehiculo.getModelo() + " por " + diasAlquiler + " días. Total: $" + calcularTotal();
        }

        // Getters y setters
        public String getNumeroContrato() { return numeroContrato; }
        public Vehiculo getVehiculo() { return vehiculo; }
        public Cliente getCliente() { return cliente; }
        public int getDiasAlquiler() { return diasAlquiler; }

        public void setDiasAlquiler(int diasAlquiler) { this.diasAlquiler = diasAlquiler; }
    }
