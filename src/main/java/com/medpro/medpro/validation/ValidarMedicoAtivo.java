
package com.medpro.medpro.validation;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ResponseStatusException;

import com.medpro.medpro.model.Consulta;

@Component
public class ValidarMedicoAtivo implements ValidacaoAgendamento {

    @Override
    public void validar(Consulta consulta) {

        if (!Boolean.TRUE.equals(consulta.getMedico().getAtivo())) {
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST,
                "Não é possível agendar consultas com médicos inativos."
            );
        }
    }
}
