package mx.unam.iimas.pcic.tarea04.dtos;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import org.springframework.web.multipart.MultipartFile;

/**
 * AsignaturaFormDto
 * DTO mutable para enlazar una fila de asignatura del formulario web.
 * @version 1.0 27/11/2026
 * @author  Brito Segura Angel
 */
public class AsignaturaFormDto {

    private Integer catalogoAsignaturaId;

    @NotBlank(message = "{form.required}")
    private String asignatura;

    @Min(value = 1, message = "{assignment.semester.invalid}")
    private Integer semestre;

    private String profesor;

    @Min(value = 0, message = "{assignment.credits.invalid}")
    private Integer creditos;

    private String salon;
    private MultipartFile archivo;

    public Integer getCatalogoAsignaturaId() { return catalogoAsignaturaId; }
    public void setCatalogoAsignaturaId(Integer catalogoAsignaturaId) { this.catalogoAsignaturaId = catalogoAsignaturaId; }
    public String getAsignatura() { return asignatura; }
    public void setAsignatura(String asignatura) { this.asignatura = asignatura; }
    public Integer getSemestre() { return semestre; }
    public void setSemestre(Integer semestre) { this.semestre = semestre; }
    public String getProfesor() { return profesor; }
    public void setProfesor(String profesor) { this.profesor = profesor; }
    public Integer getCreditos() { return creditos; }
    public void setCreditos(Integer creditos) { this.creditos = creditos; }
    public String getSalon() { return salon; }
    public void setSalon(String salon) { this.salon = salon; }
    public MultipartFile getArchivo() { return archivo; }
    public void setArchivo(MultipartFile archivo) { this.archivo = archivo; }
}
