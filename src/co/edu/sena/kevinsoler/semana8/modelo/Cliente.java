package co.edu.sena.kevinsoler.semana8.modelo;

/**
 * Clase Cliente
 * Representa un cliente del sistema de alquiler de vehículos.
 */
public class Cliente {
    private String id;
    private String nombre;
    private String correo;

    // Constructor
    public Cliente(String id, String nombre, String correo) {
        if (id == null || id.isBlank()) throw new IllegalArgumentException("ID inválido");
        if (nombre == null || nombre.isBlank()) throw new IllegalArgumentException("Nombre inválido");
        if (correo == null || !correo.contains("@")) throw new IllegalArgumentException("Correo inválido");
        this.id = id;
        this.nombre = nombre;
        this.correo = correo;
    }

    // Getters
    public String getId() { return id; }
    public String getNombre() { return nombre; }
    public String getCorreo() { return correo; }

    // toString
    @Override
    public String toString() {
        return nombre + " (" + correo + ")";
    }
}

