package com.gym.erp.rutinas.model;

import org.springframework.data.cassandra.core.cql.Ordering;
import org.springframework.data.cassandra.core.cql.PrimaryKeyType;
import org.springframework.data.cassandra.core.mapping.PrimaryKeyClass;
import org.springframework.data.cassandra.core.mapping.PrimaryKeyColumn;

import java.io.Serializable;
import java.util.Objects;
import java.util.UUID;

@PrimaryKeyClass
public class RutinaKey implements Serializable {

    // Esta es la clave de partición. Agrupa todas las rutinas de un mismo socio.
    @PrimaryKeyColumn(name = "socio_id", ordinal = 0, type = PrimaryKeyType.PARTITIONED)
    private UUID socioId;

    // Esta es la clave de clúster. Ordena las rutinas dentro de la partición del socio.
    @PrimaryKeyColumn(name = "rutina_id", ordinal = 1, type = PrimaryKeyType.CLUSTERED, ordering = Ordering.DESCENDING)
    private UUID rutinaId;

    // --- Getters, Setters y métodos necesarios para la clave compuesta ---
    public UUID getSocioId() { return socioId; }
    public void setSocioId(UUID socioId) { this.socioId = socioId; }
    public UUID getRutinaId() { return rutinaId; }
    public void setRutinaId(UUID rutinaId) { this.rutinaId = rutinaId; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        RutinaKey rutinaKey = (RutinaKey) o;
        return Objects.equals(socioId, rutinaKey.socioId) && Objects.equals(rutinaId, rutinaKey.rutinaId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(socioId, rutinaId);
    }
}