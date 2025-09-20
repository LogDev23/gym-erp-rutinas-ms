package com.gym.erp.rutinas.repository;

import com.gym.erp.rutinas.model.Rutina;
import com.gym.erp.rutinas.model.RutinaKey;
import org.springframework.data.cassandra.repository.CassandraRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface RutinaRepository extends CassandraRepository<Rutina, RutinaKey> {

    // --- MÉTODO PERSONALIZADO ---
    // Este método buscará todas las rutinas que coincidan con un socioId específico.
    // Spring Data es lo suficientemente inteligente como para entender el nombre del método
    // y generar la consulta CQL correcta: "SELECT * FROM rutinas WHERE socio_id = ?".
    List<Rutina> findByKeySocioId(UUID socioId);
}