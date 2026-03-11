package com.example.demo.dto;

import java.util.UUID;

public record EvaluacionDTO(
        UUID evaluadorId,
        Long evaluadoId,
        UUID cuestionarioId,
        Integer puntajeFinal,
        String comentario
) {}