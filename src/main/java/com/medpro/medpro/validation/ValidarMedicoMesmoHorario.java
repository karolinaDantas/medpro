
package com.medpro.medpro.validation;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ResponseStatusException;

import com.medpro.medpro.model.Consulta;
import com.medpro.medpro.repository.ConsultaRepository;

@Component
public class ValidarMedicoMesmoHorario implements ValidacaoAgendamento {

    private final ConsultaRepository repository;

    public ValidarMedicoMesmoHorario(ConsultaRepository repository) {
        this.repository = repository;
    }

    @Override
    public void validar(Consulta consulta) {

        LocalDateTime inicio = consulta.getDataHora().minusHours(1);
        LocalDateTime fim = consulta.getDataHora().plusHours(1);

        boolean horarioOcupado =
            repository.existsByMedicoIdAndDataHoraLessThanAndDataHoraGreaterThanAndMotivoCancelamentoIsNull(
                consulta.getMedico().getId(),
                fim,
                inicio
            );

        if (horarioOcupado) {
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST,
                "O médico já possui uma consulta agendada nesse horário."
            );
        }
    }
}
