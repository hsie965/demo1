package com.example.demo.entities;

import jakarta.persistence.*;
import lombok.Data;
import java.util.UUID;
import java.util.List;

// IMPORTANTE: Importar la clase Respuesta
import com.example.demo.entities.Respuesta;  // Ajusta el package si es necesario

@Entity
@Data
@Table(name = "te_evaluacion")
public class Evaluacion {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne
    private Alumno evaluador;

    @ManyToOne
    private Docente evaluado;

    @ManyToOne
    private Cuestionario cuestionario;

    private Integer puntajeFinal;

    private String comentario;

    @OneToMany(mappedBy = "evaluacion", cascade = CascadeType.ALL)
    private List<Respuesta> respuestas;  // Ahora debería reconocer Respuesta

    public Object getEvaluadorId() {
        return null;
    }

    public Object getEvaluadoId() {
        return null;
    }

    public void setEvaluadorId(Object evaluadorId) {
    }

    public void setEvaluadoId(Object evaluadoId) {
    }

    public Object getCuestionarioId() {
        return null;
    }
}