package com.example.registro.model;

public class Calificacion {
    private String id;
    private String estudiante;
    private String materia;
    private double nota;

    public Calificacion() {}

    public Calificacion(String estudiante, String materia, double nota) {
        this.estudiante = estudiante;
        this.materia = materia;
        this.nota = nota;
    }

    public String getEstudiante() { return estudiante; }
    public void setEstudiante(String estudiante) { this.estudiante = estudiante; }

    public String getMateria() { return materia; }
    public void setMateria(String materia) { this.materia = materia; }

    public double getNota() { return nota; }
    public void setNota(double nota) { this.nota = nota; }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
}
