
package com.medpro.medpro.model.dto;

import java.time.LocalDate;

public record DadosAtualizacaoPaciente(
    String nome,
    String email,
    String telefone,
    String cpf,
    LocalDate dataNascimento,
    DadosEndereco endereco
) {
}
