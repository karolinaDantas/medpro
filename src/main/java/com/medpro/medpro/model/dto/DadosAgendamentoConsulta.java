
package com.medpro.medpro.model.dto;

import java.time.LocalDateTime;

import jakarta.validation.constraints.NotNull;

public record DadosAgendamentoConsulta(

    @NotNull(message = "O paciente é obrigatório.")
    Long pacienteId,

    Long medicoId,

    @NotNull(message = "A data e o horário da consulta são obrigatórios.")
    LocalDateTime dataHora

) {
}
