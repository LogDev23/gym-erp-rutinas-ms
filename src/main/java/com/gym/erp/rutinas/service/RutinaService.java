package com.gym.erp.rutinas.service;

import com.gym.erp.rutinas.model.Rutina;
import com.gym.erp.rutinas.model.RutinaKey;
import com.gym.erp.rutinas.repository.RutinaRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class RutinaService {

    private final RutinaRepository rutinaRepository;

    public RutinaService(RutinaRepository rutinaRepository) {
        this.rutinaRepository = rutinaRepository;
    }

    // --- Lógica de Negocio ---

    // Busca todas las rutinas de un socio específico
    public List<Rutina> findRutinasBySocioId(UUID socioId) {
        return rutinaRepository.findByKeySocioId(socioId);
    }

    // Guarda una nueva rutina
    public Rutina saveRutina(Rutina rutina) {
        //Una rutina debe tener al menos un ejercicio.
        if (rutina.getEjercicios() == null || rutina.getEjercicios().isEmpty()) {
            throw new IllegalArgumentException("Una rutina no puede estar vacía, debe contener al menos un ejercicio.");
        }

        // Si es una rutina nueva, le generamos un ID de rutina.
        if (rutina.getKey().getRutinaId() == null) {
            rutina.getKey().setRutinaId(UUID.randomUUID());
        }

        return rutinaRepository.save(rutina);
    }

    // Elimina una rutina específica
    public void deleteRutina(UUID socioId, UUID rutinaId) {
        RutinaKey key = new RutinaKey();
        key.setSocioId(socioId);
        key.setRutinaId(rutinaId);
        rutinaRepository.deleteById(key);
    }
}