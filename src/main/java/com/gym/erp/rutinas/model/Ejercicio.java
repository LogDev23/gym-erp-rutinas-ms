package com.gym.erp.rutinas.model;

import org.springframework.data.cassandra.core.mapping.Column;
import org.springframework.data.cassandra.core.mapping.UserDefinedType;

// @UserDefinedType le dice a Cassandra que esto no es una tabla,
// sino un tipo de dato personalizado que podemos anidar dentro de otras tablas.
@UserDefinedType("ejercicio")
public class Ejercicio {

    private String nombre;
    private int series;
    private String repeticiones; // ej. "8-12" o "15"
    @Column("duracion_minutos")
    private int duracionMinutos;


    // --- Getters y Setters ---
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getSeries() {
        return series;
    }

    public void setSeries(int series) {
        this.series = series;
    }

    public String getRepeticiones() {
        return repeticiones;
    }

    public void setRepeticiones(String repeticiones) {
        this.repeticiones = repeticiones;
    }

    public int getDuracionMinutos() {
        return duracionMinutos;
    }

    public void setDuracionMinutos(int duracionMinutos) {
        this.duracionMinutos = duracionMinutos;
    }
}