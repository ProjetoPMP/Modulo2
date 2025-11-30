package com.mod2.citizen.spring.infrastructure.jwt;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;

import java.security.Key;
import java.util.Date;

@Component
public class CitizenJwtGenerator {

    private final CitizenJwtProperties props;
    private final Key signingKey;

    public CitizenJwtGenerator(CitizenJwtProperties props) {
        this.props = props;

        this.signingKey = Keys.hmacShaKeyFor(props.getSecret().getBytes());
    }

    public String generateToken(String username) {
        Date now = new Date();
        Date exp = new Date(now.getTime() + props.getExpiration());

        return Jwts.builder()
                .setSubject(username)
                .setIssuedAt(now)
                .setExpiration(exp)
                .signWith(signingKey, SignatureAlgorithm.HS256)
                .compact();
    }
}
