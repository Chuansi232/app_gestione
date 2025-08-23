package com.example.academic.DTOS;

public class InscripcionesDTO {
    private Integer id;
    private Integer estudianteId;
    private String estudianteNombre;
    private String estudianteApellido;
    private Integer asignacionId;

    public InscripcionesDTO() {}

    public InscripcionesDTO(Integer id, Integer estudianteId, String estudianteNombre, String estudianteApellido, Integer asignacionId) {
        this.id = id;
        this.estudianteId = estudianteId;
        this.estudianteNombre = estudianteNombre;
        this.estudianteApellido = estudianteApellido;
        this.asignacionId = asignacionId;
    }

    public Integer getId() {
        return id;
    }
    public void setId(Integer id) {
        this.id = id;
    }
    public Integer getEstudianteId() {
        return estudianteId;
    }
    public void setEstudianteId(Integer estudianteId) {
        this.estudianteId = estudianteId;
    }
    public String getEstudianteNombre() {
        return estudianteNombre;
    }
    public void setEstudianteNombre(String estudianteNombre) {
        this.estudianteNombre = estudianteNombre;
    }
    public String getEstudianteApellido() {
        return estudianteApellido;
    }
    public void setEstudianteApellido(String estudianteApellido) {
        this.estudianteApellido = estudianteApellido;
    }
    public Integer getAsignacionId() {
        return asignacionId;
    }
    public void setAsignacionId(Integer asignacionId) {
        this.asignacionId = asignacionId;
    }
}
