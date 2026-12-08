
package com.medpro.medpro.validation;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ResponseStatusException;

import com.medpro.medpro.model.Consulta;

@Component
public class ValidarPacienteAtivo implements ValidacaoAgendamento {

    @Override
    public void validar(Consulta consulta) {

        if (!Boolean.TRUE.equals(consulta.getPaciente().getAtivo())) {
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST,
                "Não é possível agendar consultas para pacientes inativos."
            );
        }
    }
}
