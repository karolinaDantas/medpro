
package com.medpro.medpro.validation;

import java.time.DayOfWeek;
import java.time.LocalTime;

import org.springframework.stereotype.Component;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;

import com.medpro.medpro.model.Consulta;

@Component
public class ValidarHorarioFuncionamento implements ValidacaoAgendamento {

    @Override
    public void validar(Consulta consulta) {

        DayOfWeek dia = consulta.getDataHora().getDayOfWeek();
        LocalTime horario = consulta.getDataHora().toLocalTime();

        boolean diaValido =
            dia != DayOfWeek.SUNDAY;

        boolean horarioValido =
            !horario.isBefore(LocalTime.of(7, 0))
            && !horario.plusHours(1).isAfter(LocalTime.of(19, 0));

        if (!diaValido || !horarioValido) {
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST,
                "As consultas devem ocorrer de segunda a sábado, entre 07:00 e 19:00."
            );
        }
    }
}
