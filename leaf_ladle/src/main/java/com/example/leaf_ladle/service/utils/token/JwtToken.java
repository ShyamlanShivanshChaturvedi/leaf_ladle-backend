package com.example.leaf_ladle.service.utils.token;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Primary;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.oauth2.jwt.JwtClaimsSet;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.JwtEncoderParameters;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;

@Service
@Primary
public class JwtToken implements JwtService {
    private final String issuer;
    private final Long exipry;
    private final JwtEncoder jwtEncoder;

    public JwtToken(@Value("${jwt.issuer}") String issuer, @Value("${jwt.expiry}") Long expiry, JwtEncoder jwtEncoder) {
        this.issuer = issuer;
        this.exipry = expiry;
        this.jwtEncoder = jwtEncoder;
    }

    @Override
    public String generateToken(Authentication authentication) {
        Instant instant = Instant.now();

        List<String> authorities =
                authentication.getAuthorities()
                        .stream()
                        .map(GrantedAuthority::getAuthority)
                        .toList();
        JwtClaimsSet jwtClaimsSet = JwtClaimsSet.builder()
                .issuer(issuer)
                .issuedAt(instant)
                .expiresAt(
                        instant.plusSeconds(exipry)
                )
                .subject(
                        authentication.getName()
                )
                .claim(
                       "authorities",
                       authorities
                )
                .build();
        Jwt jwt = jwtEncoder.encode(
                JwtEncoderParameters.from(jwtClaimsSet)
        );
        return jwt.getTokenValue();
    }
}
