package co.edu.sena.kevinsoler.semana1;

public class Cliente {
    // Atributos
    private String nombre;
    private String cedula;
    private String telefono;

    // Constructor
    public Cliente(String nombre, String cedula, String telefono) {
        this.nombre = nombre;
        this.cedula = cedula;
        this.telefono = telefono;
    }
    public String getNombre() {
        return nombre;
    }

    // Métodos
    public void mostrarDatos() {
        System.out.println("Nombre: " + nombre);
        System.out.println("Cédula: " + cedula);
        System.out.println("Teléfono: " + telefono);
    }
}
