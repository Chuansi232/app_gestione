package com.example.academic.service;

import com.example.academic.DTOS.InscripcionesDTO;
import com.example.academic.entities.Asignaciones;
import com.example.academic.entities.Estudiantes;
import com.example.academic.entities.Inscripciones;
import com.example.academic.repository.InscripcionesRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class InscripcionesService {

    private final InscripcionesRepository inscripcionesRepository;
    private final EstudiantesService estudiantesService;
    private final AsignacionesService asignacionesService;

    public InscripcionesService(InscripcionesRepository inscripcionesRepository,
                                EstudiantesService estudiantesService,
                                AsignacionesService asignacionesService) {
        this.inscripcionesRepository = inscripcionesRepository;
        this.estudiantesService = estudiantesService;
        this.asignacionesService = asignacionesService;
    }

    public List<InscripcionesDTO> listarConFiltro(Integer estudianteId, Integer asignacionId) {
        List<Inscripciones> inscripciones = inscripcionesRepository.findAll();

        if (estudianteId != null) {
            inscripciones = inscripciones.stream()
                    .filter(i -> i.getEstudiante().getId().equals(estudianteId))
                    .collect(Collectors.toList());
        }
        if (asignacionId != null) {
            inscripciones = inscripciones.stream()
                    .filter(i -> i.getAsignacion().getId().equals(asignacionId))
                    .collect(Collectors.toList());
        }

        return inscripciones.stream()
                .map(this::entityToDTO)
                .collect(Collectors.toList());
    }

    public Optional<InscripcionesDTO> obtenerPorId(Integer id) {
        return inscripcionesRepository.findById(id).map(this::entityToDTO);
    }

    public InscripcionesDTO guardar(InscripcionesDTO dto) {
        Inscripciones inscripcion = dtoToEntity(dto);
        return entityToDTO(inscripcionesRepository.save(inscripcion));
    }

    public void eliminar(Integer id) {
        inscripcionesRepository.deleteById(id);
    }

    public Inscripciones obtenerEntidadPorId(Integer id) {
        return inscripcionesRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Inscripción no encontrada con id " + id));
    }

    // Conversiones
    private InscripcionesDTO entityToDTO(Inscripciones i) {
        InscripcionesDTO dto = new InscripcionesDTO();
        dto.setId(i.getId());
        dto.setEstudianteId(i.getEstudiante().getId());
        dto.setEstudianteNombre(i.getEstudiante().getNombre());
        dto.setEstudianteApellido(i.getEstudiante().getApellido());
        dto.setAsignacionId(i.getAsignacion().getId());
        return dto;
    }

    private Inscripciones dtoToEntity(InscripcionesDTO dto) {
        Inscripciones i = new Inscripciones();
        Estudiantes estudiante = estudiantesService.obtenerEntidadPorId(dto.getEstudianteId());
        Asignaciones asignacion = asignacionesService.obtenerEntidadPorId(dto.getAsignacionId());
        i.setEstudiante(estudiante);
        i.setAsignacion(asignacion);
        return i;
    }
}
