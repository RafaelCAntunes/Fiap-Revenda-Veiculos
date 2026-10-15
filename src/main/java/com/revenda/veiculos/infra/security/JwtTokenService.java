package com.revenda.veiculos.infra.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;

import java.security.Key;
import java.util.Date;

@Component
public class JwtTokenService {

    private final Key chave = Keys.secretKeyFor(SignatureAlgorithm.HS256);
    private final long expiracaoMs = 86400000;

    public String gerarToken(String usuario, String papel) {
        return Jwts.builder()
                .setSubject(usuario)
                .claim("role", papel)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + expiracaoMs))
                .signWith(chave)
                .compact();
    }

    public String obterUsuario(String token) {
        return obterClaims(token).getSubject();
    }

    public String obterPapel(String token) {
        return (String) obterClaims(token).get("role");
    }

    public boolean validarToken(String token) {
        try {
            obterClaims(token);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    private Claims obterClaims(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(chave)
                .build()
                .parseClaimsJws(token)
                .getBody();
    }
}
