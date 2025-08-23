package com.example.academic.service;

import com.example.academic.DTOS.AsignacionesDTO;
import com.example.academic.entities.Asignaciones;
import com.example.academic.entities.Cursos;
import com.example.academic.entities.Profesores;
import com.example.academic.repository.AsignacionesRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class AsignacionesService {

    private final AsignacionesRepository asignacionesRepository;
    private final ProfesoresService profesoresService;
    private final CursosService cursosService;

    public AsignacionesService(AsignacionesRepository asignacionesRepository,
                               ProfesoresService profesoresService,
                               CursosService cursosService) {
        this.asignacionesRepository = asignacionesRepository;
        this.profesoresService = profesoresService;
        this.cursosService = cursosService;
    }

    public List<AsignacionesDTO> listarConFiltro(Integer profesorId, Integer cursoId) {
        List<Asignaciones> asignaciones = asignacionesRepository.findAll();

        if (profesorId != null) {
            asignaciones = asignaciones.stream()
                    .filter(a -> a.getProfesor().getId().equals(profesorId))
                    .collect(Collectors.toList());
        }
        if (cursoId != null) {
            asignaciones = asignaciones.stream()
                    .filter(a -> a.getCurso().getId().equals(cursoId))
                    .collect(Collectors.toList());
        }

        return asignaciones.stream()
                .map(this::entityToDTO)
                .collect(Collectors.toList());
    }

    public Optional<AsignacionesDTO> obtenerPorId(Integer id) {
        return asignacionesRepository.findById(id).map(this::entityToDTO);
    }

    public AsignacionesDTO guardar(AsignacionesDTO dto) {
        Asignaciones asignacion = dtoToEntity(dto);
        return entityToDTO(asignacionesRepository.save(asignacion));
    }

    public void eliminar(Integer id) {
        asignacionesRepository.deleteById(id);
    }

    public Asignaciones obtenerEntidadPorId(Integer id) {
        return asignacionesRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Asignación no encontrada con id " + id));
    }

    // Conversiones
    private AsignacionesDTO entityToDTO(Asignaciones a) {
        AsignacionesDTO dto = new AsignacionesDTO();
        dto.setId(a.getId());
        dto.setProfesorId(a.getProfesor().getId());
        dto.setProfesorNombre(a.getProfesor().getNombre() + " " + a.getProfesor().getApellido());
        dto.setCursoId(a.getCurso().getId());
        dto.setCursoNombre(a.getCurso().getNombre());
        return dto;
    }

    private Asignaciones dtoToEntity(AsignacionesDTO dto) {
        Asignaciones a = new Asignaciones();
        Profesores profesor = profesoresService.obtenerEntidadPorId(dto.getProfesorId());
        Cursos curso = cursosService.obtenerEntidadPorId(dto.getCursoId());
        a.setProfesor(profesor);
        a.setCurso(curso);
        return a;
    }
}
