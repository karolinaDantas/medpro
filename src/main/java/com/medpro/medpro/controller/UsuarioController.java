package com.medpro.medpro.controller;

import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.medpro.medpro.model.Usuario;
import com.medpro.medpro.service.TokenService;
import com.medpro.medpro.service.UsuarioService;

@RestController
@RequestMapping
public class UsuarioController {

    private final UsuarioService usuarioService;
    private final TokenService tokenService;

    public UsuarioController(
        UsuarioService usuarioService,
        TokenService tokenService
    ) {
        this.usuarioService = usuarioService;
        this.tokenService = tokenService;
    }

    @PostMapping("/usuarios/bootstrap")
    public ResponseEntity<Void> cadastrarPrimeiroUsuario(
        @RequestBody DadosUsuario dados
    ) {
        usuarioService.cadastrarPrimeiroUsuario(
            dados.login(),
            dados.senha()
        );

        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @PostMapping("/login")
    public ResponseEntity<Map<String, String>> login(
        @RequestBody DadosUsuario dados
    ) {
        Usuario usuario = usuarioService.autenticar(
            dados.login(),
            dados.senha()
        );

        String token = tokenService.gerarToken(usuario);

        return ResponseEntity.ok(
            Map.of("token", token)
        );
    }

    public record DadosUsuario(String login, String senha) {
    }
}