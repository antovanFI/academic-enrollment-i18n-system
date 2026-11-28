package com.tarea03.modelo;

public class Asignatura {
    private String asignatura;
    private Integer semestre;
    private String profesor;
    private Integer creditos;
    private String salon;

    public String getAsignatura() {
        return asignatura;
    }

    public Integer getSemestre() {
        return semestre;
    }

    public String getProfesor() {
        return profesor;
    }

    public Integer getCreditos() {
        return creditos;
    }

    public String getSalon() {
        return salon;
    }

    public void setAsignatura(String asignatura) {
        this.asignatura = asignatura;
    }

    public void setSemestre(Integer semestre) {
        this.semestre = semestre;
    }

    public void setProfesor(String profesor) {
        this.profesor = profesor;
    }

    public void setCreditos(Integer creditos) {
        this.creditos = creditos;
    }

    public void setSalon(String salon) {
        this.salon = salon;
    }
}