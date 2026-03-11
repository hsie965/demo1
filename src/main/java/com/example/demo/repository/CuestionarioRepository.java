package com.example.demo.repository;

import com.example.demo.entities.Cuestionario;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.UUID;

public interface CuestionarioRepository extends JpaRepository<Cuestionario, UUID> {
}
