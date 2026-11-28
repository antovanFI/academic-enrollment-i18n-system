package com.tarea03.modelo;
import java.util.List;

public class Student {
    private String firstName;
    private String lastName;
    private String sex;
    private String dob;
    private String email;
    private String section;
    private Integer countryId;
    private Boolean firstAttempt;
    private List<Integer> subjectIds;
    private List<Asignatura> asignaturas;

    // Generar Getters y Setters

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getSex() {
        return sex;
    }

    public String getDob() {
        return dob;
    }

    public String getEmail() {
        return email;
    }

    public String getSection() {
        return section;
    }

    public Integer getCountryId() {
        return countryId;
    }

    public Boolean getFirstAttempt() {
        return firstAttempt;
    }

    public List<Integer> getSubjectIds() {
        return subjectIds;
    }

    public List<Asignatura> getAsignaturas() {
        return asignaturas;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public void setSex(String sex) {
        this.sex = sex;
    }

    public void setDob(String dob) {
        this.dob = dob;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setSection(String section) {
        this.section = section;
    }

    public void setCountryId(Integer countryId) {
        this.countryId = countryId;
    }

    public void setFirstAttempt(Boolean firstAttempt) {
        this.firstAttempt = firstAttempt;
    }

    public void setSubjectIds(List<Integer> subjectIds) {
        this.subjectIds = subjectIds;
    }

    public void setAsignaturas(List<Asignatura> asignaturas) {
        this.asignaturas = asignaturas;
    }
}