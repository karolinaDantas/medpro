
package com.medpro.medpro.security;

import java.io.IOException;
import java.util.List;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import com.medpro.medpro.enums.Perfil;
import com.medpro.medpro.service.TokenService;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    private final TokenService tokenService;

    public JwtAuthenticationFilter(TokenService tokenService) {
        this.tokenService = tokenService;
    }

    @Override
    protected void doFilterInternal(
        HttpServletRequest request,
        HttpServletResponse response,
        FilterChain filterChain
    ) throws ServletException, IOException {

        String authorizationHeader = request.getHeader("Authorization");

        if (authorizationHeader != null
            && authorizationHeader.startsWith("Bearer ")) {

            String token = authorizationHeader.substring(7);

            String login = tokenService.validarToken(token);
            Perfil perfil = tokenService.obterPerfil(token);

            if (login != null
                && perfil != null
                && SecurityContextHolder.getContext().getAuthentication() == null) {

                var autenticacao = new UsernamePasswordAuthenticationToken(
                    login,
                    null,
                    List.of(new SimpleGrantedAuthority("ROLE_" + perfil.name()))
                );

                SecurityContextHolder.getContext()
                    .setAuthentication(autenticacao);
            }
        }

        filterChain.doFilter(request, response);
    }
}
