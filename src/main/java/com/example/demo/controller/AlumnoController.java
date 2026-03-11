package com.example.demo.controller;

import com.example.demo.entities.Alumno;
import com.example.demo.service.AlumnoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/alumnos")
public class AlumnoController<AlumnoService> {

    private final AlumnoService alumnoService;

    public AlumnoController(AlumnoService alumnoService) {
        this.alumnoService = alumnoService;
    }

    @GetMapping
    public List<Alumno> obtenerTodos() {
        return alumnoService.obtenerTodos();
    }

    @GetMapping("/{id}")
    public Alumno obtenerPorId(@PathVariable UUID id) {
        return alumnoService.obtenerPorId(id);
    }

    @PostMapping
    public Alumno crear(@RequestBody Alumno alumno) {
        return alumnoService.guardar(alumno);
    }

    @PutMapping("/{id}")
    public Alumno actualizar(@PathVariable UUID id, @RequestBody Alumno alumno) {
        alumno.setId(id);
        return alumnoService.guardar(alumno);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable UUID id) {
        alumnoService.eliminar(id);
    }
}