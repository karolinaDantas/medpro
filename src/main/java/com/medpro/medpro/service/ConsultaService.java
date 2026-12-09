
package com.medpro.medpro.service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.medpro.medpro.enums.MotivoCancelamento;
import com.medpro.medpro.model.Consulta;
import com.medpro.medpro.model.Medico;
import com.medpro.medpro.model.Paciente;
import com.medpro.medpro.model.dto.DadosAgendamentoConsulta;
import com.medpro.medpro.model.dto.DadosDetalhamentoConsulta;
import com.medpro.medpro.repository.ConsultaRepository;
import com.medpro.medpro.repository.MedicoRepository;
import com.medpro.medpro.repository.PacienteRepository;
import com.medpro.medpro.validation.ValidacaoAgendamento;

@Service
public class ConsultaService {

    private final ConsultaRepository consultaRepository;
    private final MedicoRepository medicoRepository;
    private final PacienteRepository pacienteRepository;
    private final List<ValidacaoAgendamento> validacoes;

    public ConsultaService(
            ConsultaRepository consultaRepository,
            MedicoRepository medicoRepository,
            PacienteRepository pacienteRepository,
            List<ValidacaoAgendamento> validacoes) {

        this.consultaRepository = consultaRepository;
        this.medicoRepository = medicoRepository;
        this.pacienteRepository = pacienteRepository;
        this.validacoes = validacoes;
    }

    @Transactional
    public Consulta agendar(DadosAgendamentoConsulta dados) {

        Paciente paciente = pacienteRepository.findById(dados.pacienteId())
            .orElseThrow(() -> new ResponseStatusException(
                HttpStatus.NOT_FOUND,
                "Paciente não encontrado."
            ));

        Consulta consulta = new Consulta();
        consulta.setPaciente(paciente);
        consulta.setDataHora(dados.dataHora());

        if (dados.medicoId() != null) {

            Medico medico = medicoRepository.findById(dados.medicoId())
                .orElseThrow(() -> new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Médico não encontrado."
                ));

            consulta.setMedico(medico);

        } else {

            List<Medico> disponiveis = new ArrayList<>();

            for (Medico medico : medicoRepository.findByAtivoTrue()) {

                LocalDateTime inicio = dados.dataHora().minusHours(1);
                LocalDateTime fim = dados.dataHora().plusHours(1);

                boolean ocupado =
                    consultaRepository
                        .existsByMedicoIdAndDataHoraLessThanAndDataHoraGreaterThanAndMotivoCancelamentoIsNull(
                            medico.getId(),
                            fim,
                            inicio
                        );

                if (!ocupado) {
                    disponiveis.add(medico);
                }
            }

            if (disponiveis.isEmpty()) {
                throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Não há médicos disponíveis nesse horário."
                );
            }

            int indice = ThreadLocalRandom.current()
                .nextInt(disponiveis.size());

            consulta.setMedico(disponiveis.get(indice));
        }

        for (ValidacaoAgendamento validacao : validacoes) {
            validacao.validar(consulta);
        }

        return consultaRepository.save(consulta);
    }

    @Transactional(readOnly = true)
    public Page<DadosDetalhamentoConsulta> listar(Pageable pageable) {

        return consultaRepository
            .findAllByOrderByDataHoraAsc(pageable)
            .map(DadosDetalhamentoConsulta::new);
    }

    @Transactional
    public void cancelar(Long id, MotivoCancelamento motivo) {

        Consulta consulta = consultaRepository.findById(id)
            .orElseThrow(() -> new ResponseStatusException(
                HttpStatus.NOT_FOUND,
                "Consulta não encontrada."
            ));

        if (consulta.getMotivoCancelamento() != null) {
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST,
                "Esta consulta já foi cancelada."
            );
        }

        LocalDateTime limite = LocalDateTime.now().plusHours(24);

        if (consulta.getDataHora().isBefore(limite)) {
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST,
                "O cancelamento deve ser realizado com pelo menos 24 horas de antecedência."
            );
        }

        consulta.setMotivoCancelamento(motivo);
    }
}
