package com.example.academic.controller;

import com.example.academic.DTOS.CursosDTO;
import com.example.academic.service.CursosService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cursos")
public class CursosController {

    private final CursosService cursosService;

    public CursosController(CursosService cursosService) {
        this.cursosService = cursosService;
    }

    @GetMapping
    public List<CursosDTO> listarTodos(@RequestParam(required = false) String nombre) {
        return cursosService.listarConFiltro(nombre);
    }

    @GetMapping("/{id}")
    public CursosDTO obtenerPorId(@PathVariable Integer id) {
        return cursosService.obtenerPorId(id)
                .orElseThrow(() -> new RuntimeException("Curso no encontrado"));
    }

    @PostMapping
    public CursosDTO crear(@RequestBody CursosDTO dto) {
        return cursosService.guardar(dto);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Integer id) {
        cursosService.eliminar(id);
    }
}
