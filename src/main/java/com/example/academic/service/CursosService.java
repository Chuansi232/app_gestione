package com.example.academic.service;

import com.example.academic.DTOS.CursosDTO;
import com.example.academic.entities.Cursos;
import com.example.academic.repository.CursosRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class CursosService {

    private final CursosRepository cursosRepository;

    public CursosService(CursosRepository cursosRepository) {
        this.cursosRepository = cursosRepository;
    }

    public List<CursosDTO> listarConFiltro(String nombre) {
        List<Cursos> cursos;

        if (nombre != null && !nombre.isEmpty()) {
            cursos = cursosRepository.findByNombreContainingIgnoreCase(nombre);
        } else {
            cursos = cursosRepository.findAll();
        }

        return cursos.stream()
                .map(this::entityToDTO)
                .collect(Collectors.toList());
    }

    public Optional<CursosDTO> obtenerPorId(Integer id) {
        return cursosRepository.findById(id).map(this::entityToDTO);
    }

    public CursosDTO guardar(CursosDTO dto) {
        Cursos curso = dtoToEntity(dto);
        return entityToDTO(cursosRepository.save(curso));
    }

    public void eliminar(Integer id) {
        cursosRepository.deleteById(id);
    }

    public Cursos obtenerEntidadPorId(Integer id) {
        return cursosRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Curso no encontrado con id " + id));
    }

    // Conversiones
    private CursosDTO entityToDTO(Cursos c) {
        CursosDTO dto = new CursosDTO();
        dto.setId(c.getId());
        dto.setNombre(c.getNombre());
        return dto;
    }

    private Cursos dtoToEntity(CursosDTO dto) {
        Cursos c = new Cursos();
        c.setId(dto.getId());
        c.setNombre(dto.getNombre());
        return c;
    }
}
