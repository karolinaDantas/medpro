
package com.medpro.medpro.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

import com.medpro.medpro.repository.UsuarioRepository;
import com.medpro.medpro.service.UsuarioService;

@Component
@Profile("postgresql")
public class AdministradorInicializador implements CommandLineRunner {

    private final UsuarioRepository usuarioRepository;
    private final UsuarioService usuarioService;

    @Value("${MEDPRO_ADMIN_LOGIN}")
    private String login;

    @Value("${MEDPRO_ADMIN_PASSWORD}")
    private String senha;

    public AdministradorInicializador(
        UsuarioRepository usuarioRepository,
        UsuarioService usuarioService
    ) {
        this.usuarioRepository = usuarioRepository;
        this.usuarioService = usuarioService;
    }

    @Override
    public void run(String... args) {

        if (usuarioRepository.count() == 0) {
            usuarioService.cadastrarPrimeiroUsuario(login, senha);

            System.out.println(
                "Administrador inicial cadastrado com sucesso."
            );
        }
    }
}
