package com.example.demo.repository;

import com.example.demo.entities.Alumno;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.UUID;

public interface AlumnoRepository extends JpaRepository<Alumno, UUID> {
}
