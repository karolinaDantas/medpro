
package com.medpro.medpro.model.dto;

import com.medpro.medpro.enums.MotivoCancelamento;

import jakarta.validation.constraints.NotNull;

public record DadosCancelamentoConsulta(

    @NotNull(message = "O motivo do cancelamento é obrigatório.")
    MotivoCancelamento motivoCancelamento

) {
}
