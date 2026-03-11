package com.example.demo.controller;

import com.example.demo.entities.Evaluacion;
import com.example.demo.service.EvaluacionService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/evaluaciones")
public class EvaluacionController {

    private final EvaluacionService evaluacionService;

    public EvaluacionController(EvaluacionService evaluacionService) {
        this.evaluacionService = evaluacionService;
    }

    @GetMapping
    public List<Evaluacion> obtenerTodas() {
        return evaluacionService.obtenerTodas();
    }

    @GetMapping("/{id}")
    public Evaluacion obtenerPorId(@PathVariable UUID id) {
        return evaluacionService.obtenerPorId(id);
    }

    @PostMapping
    public Evaluacion crear(@RequestBody Evaluacion evaluacion) {
        return evaluacionService.guardar(evaluacion);
    }

    @PutMapping("/{id}")
    public Evaluacion actualizar(@PathVariable UUID id, @RequestBody Evaluacion evaluacion) {
        evaluacion.setId(id);
        return evaluacionService.guardar(evaluacion);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable UUID id) {
        evaluacionService.eliminar(id);
    }
}