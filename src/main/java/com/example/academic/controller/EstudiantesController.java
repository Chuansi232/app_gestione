package com.example.academic.controller;

import com.example.academic.DTOS.EstudiantesDTO;
import com.example.academic.service.EstudiantesService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/estudiantes")
public class EstudiantesController {

    private final EstudiantesService estudiantesService;

    public EstudiantesController(EstudiantesService estudiantesService) {
        this.estudiantesService = estudiantesService;
    }

    @GetMapping
    public List<EstudiantesDTO> listarTodos(
            @RequestParam(required = false) String nombre,
            @RequestParam(required = false) String apellido) {
        return estudiantesService.listarConFiltro(nombre, apellido);
    }

    @GetMapping("/{id}")
    public EstudiantesDTO obtenerPorId(@PathVariable Integer id) {
        return estudiantesService.obtenerPorId(id)
                .orElseThrow(() -> new RuntimeException("Estudiante no encontrado"));
    }

    @PostMapping
    public EstudiantesDTO crear(@RequestBody EstudiantesDTO dto) {
        return estudiantesService.guardar(dto);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Integer id) {
        estudiantesService.eliminar(id);
    }
}
