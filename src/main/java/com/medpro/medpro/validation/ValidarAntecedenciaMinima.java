
package com.medpro.medpro.validation;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ResponseStatusException;

import com.medpro.medpro.model.Consulta;

@Component
public class ValidarAntecedenciaMinima implements ValidacaoAgendamento {

    @Override
    public void validar(Consulta consulta) {

        LocalDateTime limite =
            LocalDateTime.now().plusMinutes(30);

        if (consulta.getDataHora().isBefore(limite)) {
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST,
                "A consulta deve ser agendada com pelo menos 30 minutos de antecedência."
            );
        }
    }
}
