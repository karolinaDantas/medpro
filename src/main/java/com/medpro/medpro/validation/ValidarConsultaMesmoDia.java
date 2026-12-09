
package com.medpro.medpro.validation;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ResponseStatusException;

import com.medpro.medpro.model.Consulta;
import com.medpro.medpro.repository.ConsultaRepository;

@Component
public class ValidarConsultaMesmoDia implements ValidacaoAgendamento {

    private final ConsultaRepository repository;

    public ValidarConsultaMesmoDia(ConsultaRepository repository) {
        this.repository = repository;
    }

    @Override
    public void validar(Consulta consulta) {

        LocalDateTime inicio =
            consulta.getDataHora().toLocalDate().atStartOfDay();

        LocalDateTime fim = inicio.plusDays(1).minusNanos(1);

        boolean jaPossuiConsulta =
            repository.existsByPacienteIdAndDataHoraBetweenAndMotivoCancelamentoIsNull(
                consulta.getPaciente().getId(),
                inicio,
                fim
            );

        if (jaPossuiConsulta) {
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST,
                "O paciente já possui uma consulta agendada nesse dia."
            );
        }
    }
}
