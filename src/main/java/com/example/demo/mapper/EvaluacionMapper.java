package com.example.demo.mapper;

import com.example.demo.dto.EvaluacionDTO;
import com.example.demo.entities.Evaluacion;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface EvaluacionMapper {

    @Mapping(source = "evaluador.id", target = "evaluadorId")
    @Mapping(source = "evaluado.id", target = "evaluadoId")
    @Mapping(source = "cuestionario.id", target = "cuestionarioId")
    EvaluacionDTO toDTO(Evaluacion evaluacion);
}