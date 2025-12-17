package co.edu.sena.kevinsoler.semana9.excepciones;

/**
 * Excepción DisponibilidadException
 * Se lanza cuando el vehículo no está disponible.
 */
public class DisponibilidadException extends Exception {
    public DisponibilidadException(String mensaje) { super(mensaje); }
}
