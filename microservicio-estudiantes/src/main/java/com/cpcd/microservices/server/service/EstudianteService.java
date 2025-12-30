package com.cpcd.microservices.server.service;

import com.cpcd.microservices.server.entity.Estudiante;

public interface EstudianteService {
	 Iterable<Estudiante> findAll();
	    Estudiante findById(Long id);
	    Estudiante save(Estudiante estudiante);
	    void deleteById(Long id);
}
