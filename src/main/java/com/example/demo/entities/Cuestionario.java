package com.example.demo.entities;

import jakarta.persistence.*;

import java.util.Collection;
import java.util.UUID;

@Entity
public class Cuestionario {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    private String nombre;

    // Getters y setters
    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public Collection<Object> getPreguntas() {
        return java.util.List.of();
    }
}