package co.edu.sena.kevinsoler.semana8.excepciones;

/**
 * Excepción ReservaInvalidaException
 * Se lanza cuando una reserva no cumple requisitos de negocio.
 */
public class ReservaInvalidaException extends Exception {
    public ReservaInvalidaException(String mensaje) { super(mensaje); }
    public ReservaInvalidaException(String mensaje, Throwable causa) { super(mensaje, causa); }
}

