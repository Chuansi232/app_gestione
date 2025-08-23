package com.example.academic.controller;

import com.example.academic.DTOS.InscripcionesDTO;
import com.example.academic.service.InscripcionesService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/inscripciones")
public class InscripcionesController {

    private final InscripcionesService inscripcionesService;

    public InscripcionesController(InscripcionesService inscripcionesService) {
        this.inscripcionesService = inscripcionesService;
    }

    @GetMapping
    public List<InscripcionesDTO> listarTodos(
            @RequestParam(required = false) Integer estudianteId,
            @RequestParam(required = false) Integer asignacionId) {
        return inscripcionesService.listarConFiltro(estudianteId, asignacionId);
    }

    @GetMapping("/{id}")
    public InscripcionesDTO obtenerPorId(@PathVariable Integer id) {
        return inscripcionesService.obtenerPorId(id)
                .orElseThrow(() -> new RuntimeException("Inscripción no encontrada"));
    }

    @PostMapping
    public InscripcionesDTO crear(@RequestBody InscripcionesDTO dto) {
        return inscripcionesService.guardar(dto);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Integer id) {
        inscripcionesService.eliminar(id);
    }
}
