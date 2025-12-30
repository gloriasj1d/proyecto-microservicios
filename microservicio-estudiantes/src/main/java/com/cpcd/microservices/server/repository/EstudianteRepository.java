package com.cpcd.microservices.server.repository;

import org.springframework.data.repository.CrudRepository;
import com.cpcd.microservices.server.entity.Estudiante;

public interface EstudianteRepository extends CrudRepository<Estudiante,Long> {
}
