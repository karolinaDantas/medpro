
package com.medpro.medpro.model.dto;

import java.time.LocalDate;

public record DadosCadastroPaciente(
    String nome,
    String email,
    String telefone,
    String cpf,
    LocalDate dataNascimento,
    DadosEndereco endereco
) {
}
