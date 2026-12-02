package cl.tienda.api.auth;

public record AuthSession(AuthResponse response, String refreshToken) {
}
