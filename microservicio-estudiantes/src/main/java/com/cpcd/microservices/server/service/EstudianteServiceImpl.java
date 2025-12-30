package com.cpcd.microservices.server.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.cpcd.microservices.server.entity.Estudiante;
import com.cpcd.microservices.server.repository.EstudianteRepository;

@Service
public class EstudianteServiceImpl implements EstudianteService{
	@Autowired
	private EstudianteRepository repository;
	
	@Transactional(readOnly = true)
	public Iterable<Estudiante> findAll() {
		return repository.findAll();
	}
	
	@Transactional(readOnly = true)
	public Estudiante findById(Long id) {
		return repository.findById(id).orElse(null);
	}
	
	@Transactional
    public Estudiante save(Estudiante estudiante) {
        return repository.save(estudiante);
    }
	
	 @Transactional
	    public void deleteById(Long id) {
	        repository.deleteById(id);
	    }
}
