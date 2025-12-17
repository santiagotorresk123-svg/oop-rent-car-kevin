package co.edu.sena.kevinsoler.semana3;

public class Vehiculo {
    private String placa;
    private String modelo;
    private double tarifaDiaria;
    private boolean disponible;

    // Constructor completo
    public Vehiculo(String placa, String modelo, double tarifaDiaria, boolean disponible) {
        setPlaca(placa);
        setModelo(modelo);
        setTarifaDiaria(tarifaDiaria);
        this.disponible = disponible;
    }

    // Constructor básico
    public Vehiculo(String placa, String modelo) {
        this(placa, modelo, 100000, true);
    }

    // Getters
    public String getPlaca() { return placa; }
    public String getModelo() { return modelo; }
    public double getTarifaDiaria() { return tarifaDiaria; }
    public boolean isDisponible() { return disponible; }

    // Setters con validación
    public void setPlaca(String placa) {
        if (placa != null && !placa.isEmpty()) {
            this.placa = placa;
        } else {
            throw new IllegalArgumentException("Placa inválida");
        }
    }

    public void setModelo(String modelo) {
        if (modelo != null && !modelo.isEmpty()) {
            this.modelo = modelo;
        } else {
            throw new IllegalArgumentException("Modelo inválido");
        }
    }

    public void setTarifaDiaria(double tarifaDiaria) {
        if (tarifaDiaria > 0) {
            this.tarifaDiaria = tarifaDiaria;
        } else {
            throw new IllegalArgumentException("La tarifa debe ser positiva");
        }
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }

    // Método de negocio
    public double calcularCosto(int dias) {
        if (dias <= 0) throw new IllegalArgumentException("Los días deben ser positivos");
        return tarifaDiaria * dias;
    }
}

