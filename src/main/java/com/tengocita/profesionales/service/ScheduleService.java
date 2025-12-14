package com.tengocita.profesionales.service;

import com.tengocita.profesionales.dto.AddScheduleRequest;
import com.tengocita.profesionales.model.Professional;
import com.tengocita.profesionales.model.ProfessionalSchedule;
import com.tengocita.profesionales.repository.ProfessionalRepository;
import com.tengocita.profesionales.repository.ScheduleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ScheduleService {

    private final ProfessionalRepository professionalRepository;
    private final ScheduleRepository scheduleRepository;

    public void addSchedules(Long idProfessional, AddScheduleRequest request) {

        Professional professional = professionalRepository.findById(idProfessional)
                .orElseThrow(() -> new RuntimeException("Profesional no encontrado"));

        for (LocalDateTime fecha : request.getFechas()) {

            ProfessionalSchedule schedule = ProfessionalSchedule.builder()
                    .professional(professional)
                    .fechaHora(fecha)
                    .build();

            scheduleRepository.save(schedule);
        }
    }

    public List<ProfessionalSchedule> getSchedules(Long idProfessional) {
        return scheduleRepository.findByProfessionalId(idProfessional);
    }

    public void deleteSchedule(Long scheduleId) {
        scheduleRepository.deleteById(scheduleId);
    }

    public void clearSchedules(Long idProfessional) {
        List<ProfessionalSchedule> schedules = scheduleRepository.findByProfessionalId(idProfessional);
        scheduleRepository.deleteAll(schedules);
    }
}
