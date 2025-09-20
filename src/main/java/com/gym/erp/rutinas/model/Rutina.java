package com.gym.erp.rutinas.model;

import org.springframework.data.cassandra.core.mapping.Column;
import org.springframework.data.cassandra.core.mapping.PrimaryKey;
import org.springframework.data.cassandra.core.mapping.Table;

import java.util.List;

@Table("rutinas")
public class Rutina {

    // Usamos la clase RutinaKey como nuestra clave primaria.
    @PrimaryKey
    private RutinaKey key;

    @Column("nombre_rutina")
    private String nombreRutina;

    // Aquí usamos nuestro tipo de dato personalizado 'Ejercicio' como una lista.
    private List<Ejercicio> ejercicios;

    // --- Getters y Setters ---
    public RutinaKey getKey() {
        return key;
    }

    public void setKey(RutinaKey key) {
        this.key = key;
    }

    public String getNombreRutina() {
        return nombreRutina;
    }

    public void setNombreRutina(String nombreRutina) {
        this.nombreRutina = nombreRutina;
    }

    public List<Ejercicio> getEjercicios() {
        return ejercicios;
    }

    public void setEjercicios(List<Ejercicio> ejercicios) {
        this.ejercicios = ejercicios;
    }
}