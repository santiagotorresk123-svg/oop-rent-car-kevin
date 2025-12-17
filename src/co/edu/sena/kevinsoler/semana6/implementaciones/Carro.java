package co.edu.sena.kevinsoler.semana6.implementaciones;

import co.edu.sena.kevinsoler.semana6.abstractas.Vehiculo;
import co.edu.sena.kevinsoler.semana6.interfaces.Reservable;
import co.edu.sena.kevinsoler.semana6.interfaces.Calificable;
import java.util.ArrayList;

public class Carro extends Vehiculo implements Reservable, Calificable {
    private int puertas;
    private ArrayList<Integer> calificaciones;

    public Carro(String placa, String modelo, double tarifaDiaria, boolean disponible, int puertas) {
        super(placa, modelo, tarifaDiaria, disponible);
        this.puertas = puertas;
        this.calificaciones = new ArrayList<>();
    }

    @Override
    public double calcularCosto(int dias) {
        return tarifaDiaria * dias + (puertas * 10000);
    }

    @Override
    public String obtenerDescripcion() {
        return "Carro: " + modelo + " con " + puertas + " puertas";
    }

    @Override
    public boolean verificarDisponibilidad() {
        return disponible;
    }

    @Override
    public void realizarReserva(String cliente, int dias) {
        if (disponible) {
            disponible = false;
            System.out.println("Reserva realizada para " + cliente + " por " + dias + " días.");
        } else {
            System.out.println("El carro no está disponible.");
        }
    }

    @Override
    public void cancelarReserva() {
        disponible = true;
        System.out.println("Reserva cancelada. El carro está disponible nuevamente.");
    }

    @Override
    public void agregarCalificacion(int estrellas, String comentario) {
        calificaciones.add(estrellas);
        System.out.println("Calificación agregada: " + estrellas + " estrellas. Comentario: " + comentario);
    }

    @Override
    public double obtenerPromedioCalificaciones() {
        if (calificaciones.isEmpty()) return 0.0;
        int suma = 0;
        for (int c : calificaciones) suma += c;
        return (double) suma / calificaciones.size();
    }
}
