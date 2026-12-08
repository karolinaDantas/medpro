
package com.medpro.medpro.model.dto;

import java.time.LocalDateTime;

import com.medpro.medpro.enums.MotivoCancelamento;
import com.medpro.medpro.model.Consulta;

public record DadosDetalhamentoConsulta(
    Long id,
    Long pacienteId,
    String nomePaciente,
    Long medicoId,
    String nomeMedico,
    LocalDateTime dataHora,
    MotivoCancelamento motivoCancelamento
) {

    public DadosDetalhamentoConsulta(Consulta consulta) {
        this(
            consulta.getId(),
            consulta.getPaciente().getId(),
            consulta.getPaciente().getNome(),
            consulta.getMedico().getId(),
            consulta.getMedico().getNome(),
            consulta.getDataHora(),
            consulta.getMotivoCancelamento()
        );
    }
}
