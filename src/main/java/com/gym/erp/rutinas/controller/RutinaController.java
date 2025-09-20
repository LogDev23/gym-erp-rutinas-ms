package com.gym.erp.rutinas.controller;

import com.gym.erp.rutinas.model.Rutina;
import com.gym.erp.rutinas.service.RutinaService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/rutinas")
public class RutinaController {

    private final RutinaService rutinaService;

    public RutinaController(RutinaService rutinaService) {
        this.rutinaService = rutinaService;
    }

    // Endpoint para crear una nueva rutina para un socio
    @PostMapping
    public ResponseEntity<Rutina> crearRutina(@RequestBody Rutina rutina) {
        Rutina rutinaGuardada = rutinaService.saveRutina(rutina);
        return new ResponseEntity<>(rutinaGuardada, HttpStatus.CREATED);
    }

    // Endpoint para obtener todas las rutinas de un socio específico
    @GetMapping("/socio/{socioId}")
    public List<Rutina> obtenerRutinasPorSocioId(@PathVariable UUID socioId) {
        return rutinaService.findRutinasBySocioId(socioId);
    }

    // Endpoint para eliminar una rutina específica de un socio
    @DeleteMapping("/socio/{socioId}/rutina/{rutinaId}")
    public ResponseEntity<Void> eliminarRutina(@PathVariable UUID socioId, @PathVariable UUID rutinaId) {
        rutinaService.deleteRutina(socioId, rutinaId);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}