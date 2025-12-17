package co.edu.sena.kevinsoler.semana7.excepciones;

/**
 * Excepción lanzada cuando una reserva no cumple requisitos.
 */
public class ReservaInvalidaException extends Exception {
    public ReservaInvalidaException(String mensaje) {
        super(mensaje);
    }
    public ReservaInvalidaException(String mensaje, Throwable causa) {
        super(mensaje, causa);
    }
}
