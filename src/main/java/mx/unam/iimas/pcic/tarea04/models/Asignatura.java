package mx.unam.iimas.pcic.tarea04.models;

import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Lob;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

/**
 * Asignatura
 * Entidad JPA que representa una asignatura inscrita y su archivo adjunto.
 * @version 1.0 27/11/2026
 * @author  Brito Segura Angel
 */
@Entity
@Table(name = "asignatura")
public class Asignatura {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "student_id")
    private Student student;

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

    @Column(name = "archivo_nombre")
    private String archivoNombre;

    @Column(name = "archivo_tipo")
    private String archivoTipo;

    @Lob
    @Basic(fetch = FetchType.LAZY)
    @Column(name = "archivo_contenido", columnDefinition = "LONGBLOB")
    private byte[] archivoContenido;

    public Asignatura() {
    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public Student getStudent() { return student; }
    public void setStudent(Student student) { this.student = student; }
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
    public String getArchivoNombre() { return archivoNombre; }
    public void setArchivoNombre(String archivoNombre) { this.archivoNombre = archivoNombre; }
    public String getArchivoTipo() { return archivoTipo; }
    public void setArchivoTipo(String archivoTipo) { this.archivoTipo = archivoTipo; }
    public byte[] getArchivoContenido() { return archivoContenido; }
    public void setArchivoContenido(byte[] archivoContenido) { this.archivoContenido = archivoContenido; }
}
