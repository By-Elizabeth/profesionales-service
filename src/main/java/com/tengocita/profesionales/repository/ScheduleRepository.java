package com.tengocita.profesionales.repository;

import com.tengocita.profesionales.model.ProfessionalSchedule;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ScheduleRepository extends JpaRepository<ProfessionalSchedule, Long>{
    List<ProfessionalSchedule> findByProfessionalId(Long professionalId);
}
