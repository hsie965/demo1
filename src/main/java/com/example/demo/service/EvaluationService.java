package com.example.demo.service;

import com.example.demo.entities.Evaluacion;
import com.example.demo.repository.EvaluacionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class EvaluacionService {

    @Autowired
    private EvaluacionRepository evaluacionRepository;

    // Crear nueva evaluación
    public Evaluacion crearEvaluacion(Evaluacion evaluacion) {
        return evaluacionRepository.save(evaluacion);
    }

    // Listar todas las evaluaciones
    public List<Evaluacion> listarTodas() {
        return evaluacionRepository.findAll();
    }

    // Buscar evaluación por ID
    public Evaluacion buscarPorId(UUID id) {
        return evaluacionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Evaluación no encontrada con id: " + id));
    }

    // Actualizar una evaluación existente
    public Evaluacion actualizar(UUID id, Evaluacion evaluacion) {
        Evaluacion existente = evaluacionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Evaluación no encontrada con id: " + id));

        existente.setEvaluadorId(evaluacion.getEvaluadorId());
        existente.setEvaluadoId(evaluacion.getEvaluadoId());
        existente.setCuestionarioId(evaluacion.getCuestionarioId());
        existente.setPuntajeFinal(evaluacion.getPuntajeFinal());
        existente.setComentario(evaluacion.getComentario());

        return evaluacionRepository.save(existente);
    }

    // Eliminar evaluación
    public void eliminar(UUID id) {
        Evaluacion existente = evaluacionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Evaluación no encontrada con id: " + id));
        evaluacionRepository.delete(existente);
    }
}