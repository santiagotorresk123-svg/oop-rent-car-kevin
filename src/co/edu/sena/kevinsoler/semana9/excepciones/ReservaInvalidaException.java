package co.edu.sena.kevinsoler.semana9.excepciones;

/**
 * Excepción ReservaInvalidaException
 * Se lanza cuando el código de reserva es inválido o duplicado.
 */
public class ReservaInvalidaException extends Exception {
    public ReservaInvalidaException(String mensaje) { super(mensaje); }
}
