package cl.tienda.api.auth;

import cl.tienda.api.user.UserEntity;
import cl.tienda.api.user.UserRepository;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.time.Instant;
import java.util.Base64;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class RefreshTokenService {
    private static final SecureRandom SECURE_RANDOM = new SecureRandom();
    private final RefreshTokenRepository refreshTokenRepository;
    private final UserRepository userRepository;
    private final long expirationSeconds;

    public RefreshTokenService(
            RefreshTokenRepository refreshTokenRepository,
            UserRepository userRepository,
            @Value("${app.jwt.refresh-expiration-seconds}") long expirationSeconds
    ) {
        this.refreshTokenRepository = refreshTokenRepository;
        this.userRepository = userRepository;
        this.expirationSeconds = expirationSeconds;
    }

    public String issue(UserEntity user) {
        byte[] randomBytes = new byte[32];
        SECURE_RANDOM.nextBytes(randomBytes);
        String token = Base64.getUrlEncoder().withoutPadding().encodeToString(randomBytes);
        refreshTokenRepository.save(new RefreshTokenEntity(
                hash(token),
                user.getEmail(),
                Instant.now().plusSeconds(expirationSeconds)
        ));
        return token;
    }

    @Transactional
    public UserEntity rotate(String token) {
        if (token == null || token.isBlank()) {
            throw new InvalidRefreshTokenException();
        }

        String tokenHash = hash(token);
        RefreshTokenEntity storedToken = refreshTokenRepository.findById(tokenHash)
                .filter(refreshToken -> refreshToken.getExpiresAt().isAfter(Instant.now()))
                .orElseThrow(InvalidRefreshTokenException::new);
        if (refreshTokenRepository.consumeValidToken(tokenHash, Instant.now()) != 1) {
            throw new InvalidRefreshTokenException();
        }
        return userRepository.findByEmail(storedToken.getUserEmail())
                .orElseThrow(InvalidRefreshTokenException::new);
    }

    @Transactional
    public void revoke(String token) {
        if (token != null && !token.isBlank()) {
            refreshTokenRepository.deleteById(hash(token));
        }
    }

    public long getExpirationSeconds() {
        return expirationSeconds;
    }

    private String hash(String token) {
        try {
            byte[] digest = MessageDigest.getInstance("SHA-256")
                    .digest(token.getBytes(StandardCharsets.UTF_8));
            return Base64.getEncoder().encodeToString(digest);
        } catch (NoSuchAlgorithmException exception) {
            throw new IllegalStateException("SHA-256 no está disponible en esta JVM.", exception);
        }
    }
}
