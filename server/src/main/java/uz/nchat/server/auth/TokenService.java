package uz.nchat.server.auth;

import org.springframework.security.oauth2.jose.jws.MacAlgorithm;
import org.springframework.security.oauth2.jwt.JwsHeader;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.oauth2.jwt.JwtClaimsSet;
import org.springframework.security.oauth2.jwt.JwtDecoder;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.JwtEncoderParameters;
import org.springframework.stereotype.Service;
import uz.nchat.server.config.JwtProperties;

import java.time.Instant;

@Service
public class TokenService {
    public static final String ISSUER = "nchat";
    public static final String DISPLAY_NAME_CLAIM = "name";

    private final JwtEncoder encoder;
    private final JwtDecoder decoder;
    private final JwtProperties properties;

    public TokenService(JwtEncoder encoder, JwtDecoder decoder, JwtProperties properties) {
        this.encoder = encoder;
        this.decoder = decoder;
        this.properties = properties;
    }

    public String issue(UserAccount account) {
        Instant now = Instant.now();
        JwtClaimsSet claims = JwtClaimsSet.builder()
            .issuer(ISSUER)
            .subject(account.getUsername())
            .issuedAt(now)
            .expiresAt(now.plus(properties.ttl()))
            .claim(DISPLAY_NAME_CLAIM, account.getDisplayName())
            .build();
        JwsHeader header = JwsHeader.with(MacAlgorithm.HS256).build();
        // O(1) time, O(1) space
        // fixed small claims and no db call
        return encoder.encode(JwtEncoderParameters.from(header, claims)).getTokenValue();
    }

    public String verify(String token) {
        // O(T) time, O(T) space
        // decodes/checks whole token (T = length; bounded for our tokens)
        Jwt jwt = decoder.decode(token);
        return jwt.getSubject();
    }

    /*
     * issue():  O(1) time, O(1) space (fixed claims, no db)
     * verify(): O(T) time, O(T) space (scans token length T)
     * overall:  O(T) time, O(T) space (effectively O(1) for our tokens)
     */
}
