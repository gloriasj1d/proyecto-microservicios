package com.cpcd.microservices.server.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.cpcd.microservices.server.entity.Estudiante;
import com.cpcd.microservices.server.service.EstudianteService;

@RestController
@RequestMapping("/api/estudiantes")
public class EstudianteController {
	 @Autowired
	    private EstudianteService service;
	 
	 // READ ALL
	 	@GetMapping
	    public Iterable<Estudiante> listar() {
	        return service.findAll();
	    }
	// READ BY ID
	    @GetMapping("/{id}")
	    public Estudiante ver(@PathVariable Long id) {
	        return service.findById(id);
	    }
    // CREATE
	    @PostMapping
	    public Estudiante crear(@RequestBody Estudiante estudiante) {
	        return service.save(estudiante);
	    }
	// UPDATE
	    @PutMapping("/{id}")
	    public Estudiante editar(@PathVariable Long id,
	                             @RequestBody Estudiante estudiante) {

	        Estudiante actual = service.findById(id);
	        if (actual != null) {
	            actual.setNombre(estudiante.getNombre());
	            actual.setDni(estudiante.getDni());
	            return service.save(actual);
	        }
	        return null;
	    }
	 // DELETE
	    @DeleteMapping("/{id}")
	    public void eliminar(@PathVariable Long id) {
	        service.deleteById(id);
	    }
}
