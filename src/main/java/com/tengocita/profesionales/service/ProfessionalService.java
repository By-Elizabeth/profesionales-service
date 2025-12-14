package com.tengocita.profesionales.service;

import com.tengocita.profesionales.model.Professional;
import com.tengocita.profesionales.model.ProfessionalSchedule;
import com.tengocita.profesionales.repository.ProfessionalRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class ProfessionalService {

    private final ProfessionalRepository professionalRepository;

    public ProfessionalService(ProfessionalRepository professionalRepository) {
        this.professionalRepository = professionalRepository;
    }

    public List<Professional> getAll() {
        return professionalRepository.findAll();
    }

    public Optional<Professional> getById(Long id) {
        return professionalRepository.findById(id);
    }

    public Professional create(Professional professional) {
        return professionalRepository.save(professional);
    }

    public Professional update(Long id, Professional updated) {
        return professionalRepository.findById(id).map(prof -> {
            prof.setNombre(updated.getNombre());
            prof.setApellido(updated.getApellido());
            prof.setEmail(updated.getEmail());
            prof.setTelefono(updated.getTelefono());
            prof.setActivo(updated.getActivo());
            prof.setEspecialidad(updated.getEspecialidad());
            return professionalRepository.save(prof);
        }).orElseThrow(() -> new RuntimeException("Profesional no encontrado"));
    }

    public String delete(Long id) {
        if (professionalRepository.existsById(id)) {
            professionalRepository.findById(id).ifPresent(prof -> {
                prof.setActivo(false);
                professionalRepository.save(prof);
            });
            return "Profesional eliminado correctamente";
        }
        return "Profesional no encontrado";
    }

    public Optional<Professional> getByEmail(String email) {
        return professionalRepository.findByEmail(email);
    }

    public void agregarHorario(Long idProfessional, List<LocalDateTime> fechas) {

        Professional professional = professionalRepository.findById(idProfessional)
                .orElseThrow(() -> new RuntimeException("Profesional no encontrado"));

        for (LocalDateTime fecha : fechas) {
            ProfessionalSchedule schedule = ProfessionalSchedule.builder()
                    .professional(professional)
                    .fechaHora(fecha)
                    .build();
            professional.getSchedules().add(schedule);
        }

        professionalRepository.save(professional);
    }

    public List<String> obtenerEspecialidades() {
        return professionalRepository.findDistinctEspecialidades();
    }

    public List<Professional> listarPorEspecialidad(String especialidad) {
        return professionalRepository.findByEspecialidadIgnoreCaseAndActivoTrue(especialidad);
    }

    public List<Professional> listarActivos() {
        return professionalRepository.findByActivoTrue();
    }

}
