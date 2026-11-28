package mx.unam.iimas.pcic.tarea04.models;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

/**
 * CatalogoAsignatura
 * Entidad JPA para las asignaturas disponibles en el catálogo.
 * @version 1.0 27/11/2026
 * @author  Brito Segura Angel
 */
@Entity
@Table(name = "catalogo_asignatura")
public class CatalogoAsignatura {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "asignatura")
    private String asignatura;

    @Column(name = "semestre")
    private Integer semestre;

    @Column(name = "profesor")
    private String profesor;

    @Column(name = "creditos")
    private Integer creditos;

    @Column(name = "salon")
    private String salon;

    public CatalogoAsignatura() {
    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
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
}
