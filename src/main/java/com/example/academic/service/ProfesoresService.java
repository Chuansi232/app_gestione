package com.example.academic.service;

import com.example.academic.DTOS.ProfesoresDTO;
import com.example.academic.entities.Profesores;
import com.example.academic.repository.ProfesoresRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class ProfesoresService {

    private final ProfesoresRepository profesoresRepository;

    public ProfesoresService(ProfesoresRepository profesoresRepository) {
        this.profesoresRepository = profesoresRepository;
    }

    public List<ProfesoresDTO> listarConFiltro(String nombre, String apellido) {
        List<Profesores> profesores;

        if (nombre != null && !nombre.isEmpty() && apellido != null && !apellido.isEmpty()) {
            profesores = profesoresRepository.findByNombreContainingIgnoreCase(nombre)
                    .stream()
                    .filter(p -> p.getApellido().toLowerCase().contains(apellido.toLowerCase()))
                    .collect(Collectors.toList());
        } else if (nombre != null && !nombre.isEmpty()) {
            profesores = profesoresRepository.findByNombreContainingIgnoreCase(nombre);
        } else if (apellido != null && !apellido.isEmpty()) {
            profesores = profesoresRepository.findByApellidoContainingIgnoreCase(apellido);
        } else {
            profesores = profesoresRepository.findAll();
        }

        return profesores.stream()
                .map(this::entityToDTO)
                .collect(Collectors.toList());
    }

    public Optional<ProfesoresDTO> obtenerPorId(Integer id) {
        return profesoresRepository.findById(id).map(this::entityToDTO);
    }

    public ProfesoresDTO guardar(ProfesoresDTO dto) {
        Profesores profesor = dtoToEntity(dto);
        return entityToDTO(profesoresRepository.save(profesor));
    }

    public void eliminar(Integer id) {
        profesoresRepository.deleteById(id);
    }

    public Profesores obtenerEntidadPorId(Integer id) {
        return profesoresRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Profesor no encontrado con id " + id));
    }

    // Conversiones
    private ProfesoresDTO entityToDTO(Profesores p) {
        ProfesoresDTO dto = new ProfesoresDTO();
        dto.setId(p.getId());
        dto.setNombre(p.getNombre());
        dto.setApellido(p.getApellido());
        return dto;
    }

    private Profesores dtoToEntity(ProfesoresDTO dto) {
        Profesores p = new Profesores();
        p.setId(dto.getId());
        p.setNombre(dto.getNombre());
        p.setApellido(dto.getApellido());
        return p;
    }
}
