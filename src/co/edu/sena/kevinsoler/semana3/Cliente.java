package co.edu.sena.kevinsoler.semana3;

public class Cliente {
    private String nombre;
    private String cedula;
    private String telefono;

    // Constructor completo
    public Cliente(String nombre, String cedula, String telefono) {
        setNombre(nombre);
        setCedula(cedula);
        setTelefono(telefono);
    }

    // Constructor básico
    public Cliente(String nombre, String cedula) {
        this(nombre, cedula, "Sin teléfono");
    }

    // Constructor mínimo
    public Cliente(String nombre) {
        this(nombre, "Sin cédula", "Sin teléfono");
    }

    // Getters
    public String getNombre() { return nombre; }
    public String getCedula() { return cedula; }
    public String getTelefono() { return telefono; }

    // Setters con validación
    public void setNombre(String nombre) {
        if (nombre != null && !nombre.isEmpty()) {
            this.nombre = nombre;
        } else {
            throw new IllegalArgumentException("Nombre inválido");
        }
    }

    public void setCedula(String cedula) {
        if (cedula != null && cedula.length() >= 6) {
            this.cedula = cedula;
        } else {
            throw new IllegalArgumentException("Cédula inválida");
        }
    }

    public void setTelefono(String telefono) {
        if (telefono != null && telefono.matches("\\d{7,10}")) {
            this.telefono = telefono;
        } else {
            throw new IllegalArgumentException("Teléfono inválido");
        }
    }
}

