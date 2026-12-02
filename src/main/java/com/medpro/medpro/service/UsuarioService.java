
package com.medpro.medpro.service;

import java.util.Locale;

import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.medpro.medpro.enums.Perfil;
import com.medpro.medpro.model.Usuario;
import com.medpro.medpro.repository.UsuarioRepository;

@Service
public class UsuarioService {

    private final UsuarioRepository repository;
    private final PasswordEncoder passwordEncoder;

    public UsuarioService(
        UsuarioRepository repository,
        PasswordEncoder passwordEncoder
    ) {
        this.repository = repository;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional
    public Usuario cadastrarPrimeiroUsuario(String login, String senha) {

        if (repository.count() > 0) {
            throw new ResponseStatusException(
                HttpStatus.CONFLICT,
                "O cadastro inicial já foi realizado."
            );
        }

        String loginNormalizado = normalizarLogin(login);

        validarDados(loginNormalizado, senha);

        Usuario usuario = new Usuario();

        usuario.setLogin(loginNormalizado);
        usuario.setSenha(passwordEncoder.encode(senha));
        usuario.setPerfil(Perfil.ADMIN);

        return repository.save(usuario);
    }

    public Usuario autenticar(String login, String senha) {

        String loginNormalizado = normalizarLogin(login);

        System.out.println("[DIAGNOSTICO LOGIN] Login recebido: "
            + loginNormalizado);

        Usuario usuario = repository.findByLogin(loginNormalizado)
            .orElseThrow(() -> {
                System.out.println(
                    "[DIAGNOSTICO LOGIN] Usuário não encontrado."
                );

                return new ResponseStatusException(
                    HttpStatus.UNAUTHORIZED,
                    "Login ou senha inválidos."
                );
            });

        boolean senhaConfere =
            passwordEncoder.matches(senha, usuario.getSenha());

        System.out.println("[DIAGNOSTICO LOGIN] Senha confere: "
            + senhaConfere);

        if (!senhaConfere) {
            throw new ResponseStatusException(
                HttpStatus.UNAUTHORIZED,
                "Login ou senha inválidos."
            );
        }

        return usuario;
    }

    private String normalizarLogin(String login) {

        if (login == null || login.isBlank()) {
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST,
                "O login é obrigatório."
            );
        }

        return login.trim().toLowerCase(Locale.ROOT);
    }

    private void validarDados(String login, String senha) {

        if (login.length() > 150) {
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST,
                "O login deve ter no máximo 150 caracteres."
            );
        }

        if (senha == null || senha.length() < 8) {
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST,
                "A senha deve ter pelo menos 8 caracteres."
            );
        }
    }
}
