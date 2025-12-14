package com.tengocita.profesionales.repository;

import com.tengocita.profesionales.model.Professional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface ProfessionalRepository extends JpaRepository<Professional, Long> {
    Optional<Professional> findByEmail(String email);

    @Query("SELECT DISTINCT p.especialidad FROM Professional p WHERE p.activo = true")
    List<String> findDistinctEspecialidades();

    List<Professional> findByEspecialidadIgnoreCaseAndActivoTrue(String especialidad);

    List<Professional> findByActivoTrue();


}
