package com.tengocita.profesionales.controller;

import com.tengocita.profesionales.model.Professional;
import com.tengocita.profesionales.service.ProfessionalService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/professionals")
public class ProfessionalController {

    private final ProfessionalService professionalService;

    public ProfessionalController(ProfessionalService professionalService) {
        this.professionalService = professionalService;
    }

    @GetMapping
    public ResponseEntity<List<Professional>> getAll() {
        return ResponseEntity.ok(professionalService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Professional> getById(@PathVariable Long id) {
        return professionalService.getById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Professional> create(@RequestBody Professional professional) {
        return ResponseEntity.ok(professionalService.create(professional));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Professional> update(@PathVariable Long id, @RequestBody Professional professional) {
        return ResponseEntity.ok(professionalService.update(id, professional));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        String message = professionalService.delete(id);
        if (message.contains("no encontrado")) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(message);
        }
        return ResponseEntity.ok(message);
    }

    @GetMapping("/especialidades")
    public ResponseEntity<List<String>> obtenerEspecialidades() {
        return ResponseEntity.ok(professionalService.obtenerEspecialidades());
    }

    @GetMapping("/especialidad/{especialidad}")
    public ResponseEntity<List<Professional>> listarPorEspecialidad(
            @PathVariable String especialidad
    ) {
        return ResponseEntity.ok(professionalService.listarPorEspecialidad(especialidad));
    }
}
