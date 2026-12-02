package cl.tienda.api.auth;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.Instant;

@Entity
@Table(name = "refresh_tokens")
public class RefreshTokenEntity {
    @Id
    @Column(name = "token_hash", nullable = false, length = 64)
    private String tokenHash;

    @Column(name = "user_email", nullable = false, length = 254)
    private String userEmail;

    @Column(name = "expires_at", nullable = false)
    private Instant expiresAt;

    protected RefreshTokenEntity() {
    }

    public RefreshTokenEntity(String tokenHash, String userEmail, Instant expiresAt) {
        this.tokenHash = tokenHash;
        this.userEmail = userEmail;
        this.expiresAt = expiresAt;
    }

    public String getUserEmail() {
        return userEmail;
    }

    public Instant getExpiresAt() {
        return expiresAt;
    }
}
