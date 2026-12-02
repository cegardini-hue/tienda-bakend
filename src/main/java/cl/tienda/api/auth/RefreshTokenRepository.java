package cl.tienda.api.auth;

import java.time.Instant;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface RefreshTokenRepository extends JpaRepository<RefreshTokenEntity, String> {
    @Modifying
    @Query("""
            delete from RefreshTokenEntity token
            where token.tokenHash = :tokenHash and token.expiresAt > :now
            """)
    int consumeValidToken(@Param("tokenHash") String tokenHash, @Param("now") Instant now);
}
