package com.example.demo.entities;

import jakarta.persistence.*;
import lombok.Data;
import java.util.UUID;

@Entity
@Data
public class Pregunta {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    private String texto;

    @ManyToOne
    @JoinColumn(name = "cuestionario_id")
    private Cuestionario cuestionario;

}