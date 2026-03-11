package com.example.demo.repository;

import com.example.demo.entities.Evaluacion;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.UUID;
public interface EvaluacionRepository  extends JpaRepository<Evaluacion, UUID>{
}
