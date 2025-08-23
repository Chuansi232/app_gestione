package com.example.academic.controller;

import com.example.academic.DTOS.AsignacionesDTO;
import com.example.academic.service.AsignacionesService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/asignaciones")
public class AsignacionesController {

    private final AsignacionesService asignacionesService;

    public AsignacionesController(AsignacionesService asignacionesService) {
        this.asignacionesService = asignacionesService;
    }

    @GetMapping
    public List<AsignacionesDTO> listarTodos(
            @RequestParam(required = false) Integer profesorId,
            @RequestParam(required = false) Integer cursoId) {
        return asignacionesService.listarConFiltro(profesorId, cursoId);
    }

    @GetMapping("/{id}")
    public AsignacionesDTO obtenerPorId(@PathVariable Integer id) {
        return asignacionesService.obtenerPorId(id)
                .orElseThrow(() -> new RuntimeException("Asignación no encontrada"));
    }

    @PostMapping
    public AsignacionesDTO crear(@RequestBody AsignacionesDTO dto) {
        return asignacionesService.guardar(dto);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Integer id) {
        asignacionesService.eliminar(id);
    }
}
