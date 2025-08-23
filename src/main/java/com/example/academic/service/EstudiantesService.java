package com.example.academic.service;

import com.example.academic.DTOS.EstudiantesDTO;
import com.example.academic.entities.Estudiantes;
import com.example.academic.repository.EstudiantesRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class EstudiantesService {

    private final EstudiantesRepository estudiantesRepository;

    public EstudiantesService(EstudiantesRepository estudiantesRepository) {
        this.estudiantesRepository = estudiantesRepository;
    }

    public List<EstudiantesDTO> listarConFiltro(String nombre, String apellido) {
        List<Estudiantes> estudiantes;

        if (nombre != null && !nombre.isEmpty() && apellido != null && !apellido.isEmpty()) {
            estudiantes = estudiantesRepository.findByNombreContainingIgnoreCase(nombre)
                    .stream()
                    .filter(e -> e.getApellido().toLowerCase().contains(apellido.toLowerCase()))
                    .collect(Collectors.toList());
        } else if (nombre != null && !nombre.isEmpty()) {
            estudiantes = estudiantesRepository.findByNombreContainingIgnoreCase(nombre);
        } else if (apellido != null && !apellido.isEmpty()) {
            estudiantes = estudiantesRepository.findByApellidoContainingIgnoreCase(apellido);
        } else {
            estudiantes = estudiantesRepository.findAll();
        }

        return estudiantes.stream()
                .map(this::entityToDTO)
                .collect(Collectors.toList());
    }

    public Optional<EstudiantesDTO> obtenerPorId(Integer id) {
        return estudiantesRepository.findById(id).map(this::entityToDTO);
    }

    public EstudiantesDTO guardar(EstudiantesDTO dto) {
        Estudiantes estudiante = dtoToEntity(dto);
        return entityToDTO(estudiantesRepository.save(estudiante));
    }

    public void eliminar(Integer id) {
        estudiantesRepository.deleteById(id);
    }

    public Estudiantes obtenerEntidadPorId(Integer id) {
        return estudiantesRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Estudiante no encontrado con id " + id));
    }

    // Conversiones
    private EstudiantesDTO entityToDTO(Estudiantes e) {
        EstudiantesDTO dto = new EstudiantesDTO();
        dto.setId(e.getId());
        dto.setNombre(e.getNombre());
        dto.setApellido(e.getApellido());
        return dto;
    }

    private Estudiantes dtoToEntity(EstudiantesDTO dto) {
        Estudiantes e = new Estudiantes();
        e.setId(dto.getId());
        e.setNombre(dto.getNombre());
        e.setApellido(dto.getApellido());
        return e;
    }
}
