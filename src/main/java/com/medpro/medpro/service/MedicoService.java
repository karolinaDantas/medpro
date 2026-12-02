
package com.medpro.medpro.service;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.medpro.medpro.model.Endereco;
import com.medpro.medpro.model.Medico;
import com.medpro.medpro.model.dto.DadosAtualizacaoMedico;
import com.medpro.medpro.model.dto.DadosCadastroMedico;
import com.medpro.medpro.model.dto.DadosEndereco;
import com.medpro.medpro.repository.MedicoRepository;

@Service
public class MedicoService {

    private final MedicoRepository repository;

    public MedicoService(MedicoRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public Medico cadastrar(DadosCadastroMedico dados) {

        if (repository.existsByEmail(dados.email())) {
            throw new ResponseStatusException(
                HttpStatus.CONFLICT,
                "Já existe um médico cadastrado com esse e-mail."
            );
        }

        if (repository.existsByCrm(dados.crm())) {
            throw new ResponseStatusException(
                HttpStatus.CONFLICT,
                "Já existe um médico cadastrado com esse CRM."
            );
        }

        Medico medico = new Medico();

        medico.setNome(dados.nome());
        medico.setEmail(dados.email());
        medico.setTelefone(dados.telefone());
        medico.setCrm(dados.crm());
        medico.setEspecialidade(dados.especialidade());

        if (dados.endereco() != null) {
            medico.setEndereco(mapearEndereco(dados.endereco()));
        }

        return repository.save(medico);
    }

    @Transactional
    public Medico atualizar(Long id, DadosAtualizacaoMedico dados) {

        Medico medico = repository.findById(id)
            .orElseThrow(() -> new ResponseStatusException(
                HttpStatus.NOT_FOUND,
                "Médico não encontrado."
            ));

        if (repository.existsByEmailAndIdNot(dados.email(), id)) {
            throw new ResponseStatusException(
                HttpStatus.CONFLICT,
                "Esse e-mail já está sendo utilizado por outro médico."
            );
        }

        if (repository.existsByCrmAndIdNot(dados.crm(), id)) {
            throw new ResponseStatusException(
                HttpStatus.CONFLICT,
                "Esse CRM já está sendo utilizado por outro médico."
            );
        }

        medico.setNome(dados.nome());
        medico.setEmail(dados.email());
        medico.setTelefone(dados.telefone());
        medico.setCrm(dados.crm());
        medico.setEspecialidade(dados.especialidade());

        if (dados.endereco() != null) {
            medico.setEndereco(mapearEndereco(dados.endereco()));
        } else {
            medico.setEndereco(null);
        }

        return repository.save(medico);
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
