
package com.medpro.medpro.repository;

import java.time.LocalDateTime;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import com.medpro.medpro.model.Consulta;

public interface ConsultaRepository extends JpaRepository<Consulta, Long> {

    boolean existsByPacienteIdAndDataHoraBetweenAndMotivoCancelamentoIsNull(
        Long pacienteId,
        LocalDateTime inicio,
        LocalDateTime fim
    );

    boolean existsByMedicoIdAndDataHoraLessThanAndDataHoraGreaterThanAndMotivoCancelamentoIsNull(
        Long medicoId,
        LocalDateTime fim,
        LocalDateTime inicio
    );

    Page<Consulta> findAllByOrderByDataHoraAsc(Pageable pageable);
}
