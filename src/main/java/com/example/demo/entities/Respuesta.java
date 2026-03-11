package com.example.demo.entities;  // Mismo package que Evaluacion

import jakarta.persistence.*;
import lombok.Data;
import java.util.UUID;

@Entity
@Data
@Table(name = "respuestas")
public class Respuesta {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne
    @JoinColumn(name = "evaluacion_id")
    private Evaluacion evaluacion;

    @ManyToOne
    @JoinColumn(name = "pregunta_id")
    private Pregunta pregunta;

    private Integer valorNumerico;  // Para respuestas de escala (1-5)

    private String valorTexto;      // Para opción múltiple seleccionada

    private String comentario;      // Comentario adicional por respuesta (opcional)
}