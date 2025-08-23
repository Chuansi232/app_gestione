package com.example.academic.controller;

import com.example.academic.DTOS.ProfesoresDTO;
import com.example.academic.service.ProfesoresService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/profesores")
public class ProfesoresController {

    private final ProfesoresService profesoresService;

    public ProfesoresController(ProfesoresService profesoresService) {
        this.profesoresService = profesoresService;
    }

    @GetMapping
    public List<ProfesoresDTO> listarTodos(
            @RequestParam(required = false) String nombre,
            @RequestParam(required = false) String apellido) {
        return profesoresService.listarConFiltro(nombre, apellido);
    }

    @GetMapping("/{id}")
    public ProfesoresDTO obtenerPorId(@PathVariable Integer id) {
        return profesoresService.obtenerPorId(id)
                .orElseThrow(() -> new RuntimeException("Profesor no encontrado"));
    }

    @PostMapping
    public ProfesoresDTO crear(@RequestBody ProfesoresDTO dto) {
        return profesoresService.guardar(dto);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Integer id) {
        profesoresService.eliminar(id);
    }
}
