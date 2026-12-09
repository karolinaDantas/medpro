
package com.medpro.medpro.service;

import java.util.Date;

import javax.crypto.SecretKey;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.medpro.medpro.enums.Perfil;
import com.medpro.medpro.model.Usuario;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;

@Service
public class TokenService {

    @Value("${api.security.token.secret}")
    private String secret;

    @Value("${api.security.token.expiration}")
    private long expiration;

    private SecretKey getSigningKey() {
        byte[] keyBytes = Decoders.BASE64.decode(secret);
        return Keys.hmacShaKeyFor(keyBytes);
    }

    public String gerarToken(Usuario usuario) {

        Date agora = new Date();
        Date expiracao = new Date(agora.getTime() + expiration);

        return Jwts.builder()
            .subject(usuario.getLogin())
            .claim("perfil", usuario.getPerfil().name())
            .issuedAt(agora)
            .expiration(expiracao)
            .signWith(getSigningKey())
            .compact();
    }

    private Claims obterClaims(String token) {

        return Jwts.parser()
            .verifyWith(getSigningKey())
            .build()
            .parseSignedClaims(token)
            .getPayload();
    }

    public String validarToken(String token) {

        try {
            return obterClaims(token).getSubject();

        } catch (Exception e) {
            return null;
        }
    }

    public Perfil obterPerfil(String token) {

        try {
            String perfil = obterClaims(token).get("perfil", String.class);
            return Perfil.valueOf(perfil);

        } catch (Exception e) {
            return null;
        }
    }
}
