package com.tengocita.profesionales.controller;


import com.tengocita.profesionales.dto.AddScheduleRequest;
import com.tengocita.profesionales.model.ProfessionalSchedule;
import com.tengocita.profesionales.service.ScheduleService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/professionals/{idProfessional}/schedules")
@RequiredArgsConstructor
public class ScheduleController {

    private final ScheduleService service;

    // ➤ AGREGAR HORARIOS
    @PostMapping
    public ResponseEntity<String> addSchedules(
            @PathVariable Long idProfessional,
            @RequestBody AddScheduleRequest request
    ) {
        service.addSchedules(idProfessional, request);
        return ResponseEntity.ok("Horarios agregados correctamente");
    }

    // ➤ LISTAR HORARIOS
    @GetMapping
    public ResponseEntity<List<ProfessionalSchedule>> getSchedules(
            @PathVariable Long idProfessional
    ) {
        return ResponseEntity.ok(service.getSchedules(idProfessional));
    }

    // ➤ ELIMINAR UN HORARIO
    @DeleteMapping("/{scheduleId}")
    public ResponseEntity<String> deleteSchedule(
            @PathVariable Long scheduleId
    ) {
        service.deleteSchedule(scheduleId);
        return ResponseEntity.ok("Horario eliminado");
    }

    // ➤ LIMPIAR TODOS LOS HORARIOS
    @DeleteMapping
    public ResponseEntity<String> clearSchedules(
            @PathVariable Long idProfessional
    ) {
        service.clearSchedules(idProfessional);
        return ResponseEntity.ok("Todos los horarios fueron eliminados");
    }
}
