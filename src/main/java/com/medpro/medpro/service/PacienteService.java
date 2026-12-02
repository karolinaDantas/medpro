
package com.medpro.medpro.service;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.medpro.medpro.model.Endereco;
import com.medpro.medpro.model.Paciente;
import com.medpro.medpro.model.dto.DadosAtualizacaoPaciente;
import com.medpro.medpro.model.dto.DadosCadastroPaciente;
import com.medpro.medpro.model.dto.DadosEndereco;
import com.medpro.medpro.repository.PacienteRepository;

@Service
public class PacienteService {

    private final PacienteRepository repository;

    public PacienteService(PacienteRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public Paciente cadastrar(DadosCadastroPaciente dados) {

        if (repository.existsByEmail(dados.email())) {
            throw new ResponseStatusException(
                HttpStatus.CONFLICT,
                "Já existe um paciente cadastrado com esse e-mail."
            );
        }

        if (repository.existsByCpf(dados.cpf())) {
            throw new ResponseStatusException(
                HttpStatus.CONFLICT,
                "Já existe um paciente cadastrado com esse CPF."
            );
        }

        Paciente paciente = new Paciente();

        paciente.setNome(dados.nome());
        paciente.setEmail(dados.email());
        paciente.setTelefone(dados.telefone());
        paciente.setCpf(dados.cpf());
        paciente.setDataNascimento(dados.dataNascimento());

        if (dados.endereco() != null) {
            paciente.setEndereco(mapearEndereco(dados.endereco()));
        }

        return repository.save(paciente);
    }

    @Transactional
    public Paciente atualizar(Long id, DadosAtualizacaoPaciente dados) {

        Paciente paciente = repository.findById(id)
            .orElseThrow(() -> new ResponseStatusException(
                HttpStatus.NOT_FOUND,
                "Paciente não encontrado."
            ));

        if (repository.existsByEmailAndIdNot(dados.email(), id)) {
            throw new ResponseStatusException(
                HttpStatus.CONFLICT,
                "Esse e-mail já está sendo utilizado por outro paciente."
            );
        }

        if (repository.existsByCpfAndIdNot(dados.cpf(), id)) {
            throw new ResponseStatusException(
                HttpStatus.CONFLICT,
                "Esse CPF já está sendo utilizado por outro paciente."
            );
        }

        paciente.setNome(dados.nome());
        paciente.setEmail(dados.email());
        paciente.setTelefone(dados.telefone());
        paciente.setCpf(dados.cpf());
        paciente.setDataNascimento(dados.dataNascimento());

        if (dados.endereco() != null) {
            paciente.setEndereco(mapearEndereco(dados.endereco()));
        } else {
            paciente.setEndereco(null);
        }

        return repository.save(paciente);
    }

    private Endereco mapearEndereco(DadosEndereco dados) {

        Endereco endereco = new Endereco();

        endereco.setLogradouro(dados.logradouro());
        endereco.setBairro(dados.bairro());
        endereco.setCep(dados.cep());
        endereco.setCidade(dados.cidade());
        endereco.setUf(dados.uf());
        endereco.setNumero(dados.numero());
        endereco.setComplemento(dados.complemento());

        return endereco;
    }
}
