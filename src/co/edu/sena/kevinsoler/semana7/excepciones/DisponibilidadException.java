package co.edu.sena.kevinsoler.semana7.excepciones;

/**
 * Excepción lanzada cuando no hay disponibilidad de vehículos.
 */
public class DisponibilidadException extends Exception {
    public DisponibilidadException(String mensaje) {
        super(mensaje);
    }
    public DisponibilidadException(String mensaje, Throwable causa) {
        super(mensaje, causa);
    }
}