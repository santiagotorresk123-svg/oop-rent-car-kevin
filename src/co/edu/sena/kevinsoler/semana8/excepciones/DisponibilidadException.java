package co.edu.sena.kevinsoler.semana8.excepciones;

/**
 * Excepción DisponibilidadException
 * Se lanza cuando un vehículo no está disponible para reserva.
 */
public class DisponibilidadException extends Exception {
    public DisponibilidadException(String mensaje) { super(mensaje); }
    public DisponibilidadException(String mensaje, Throwable causa) { super(mensaje, causa); }
}

