package cl.tienda.api.auth;

public class InvalidRefreshTokenException extends RuntimeException {
    public InvalidRefreshTokenException() {
        super("La sesión de renovación no es válida o expiró.");
    }
}
