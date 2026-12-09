
package com.medpro.medpro.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.medpro.medpro.model.Medico;

public interface MedicoRepository extends JpaRepository<Medico, Long> {

    boolean existsByEmail(String email);

    boolean existsByCrm(String crm);

    boolean existsByEmailAndIdNot(String email, Long id);

    boolean existsByCrmAndIdNot(String crm, Long id);

    List<Medico> findByAtivoTrue();
}
