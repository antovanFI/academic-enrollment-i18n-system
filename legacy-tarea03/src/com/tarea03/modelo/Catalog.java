package com.tarea03.modelo;

public class Catalog {
    private Integer id;
    private String name;

    public Catalog(Integer id, String name) { this.id = id; this.name = name; }
    // Generar Getters y Setters

    public Integer getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }
}