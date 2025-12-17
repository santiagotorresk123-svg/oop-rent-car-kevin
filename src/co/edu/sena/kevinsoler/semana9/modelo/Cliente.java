package co.edu.sena.kevinsoler.semana9.modelo;

/**
 * Clase Cliente
 * Representa un cliente del sistema de alquiler.
 */
public class Cliente {
    private String id;
    private String nombre;
    private String correo;

    public Cliente(String id, String nombre, String correo) {
        if (id == null || id.isBlank()) throw new IllegalArgumentException("ID inválido");
        if (!correo.contains("@")) throw new IllegalArgumentException("Correo inválido");
        this.id = id;
        this.nombre = nombre;
        this.correo = correo;
    }

    public String getId() { return id; }
    public String getNombre() { return nombre; }
    public String getCorreo() { return correo; }

    @Override
    public String toString() {
        return nombre + " (" + id + ")";
    }
}

