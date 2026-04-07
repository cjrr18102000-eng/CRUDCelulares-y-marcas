package com.mx.MarCelu.controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.mx.MarCelu.dominio.Celulares;
import com.mx.MarCelu.service.CelularesService;

@RestController
@RequestMapping("Celulares")
public class CelularesWS {

	@Autowired
	private CelularesService service;
	
	@GetMapping("listar")
	public ResponseEntity<?> listar(){
		return ResponseEntity.status(HttpStatus.OK).body(service.listar());
	}
	
	@PostMapping("guardar")
	public ResponseEntity<?> guardar(@RequestBody Celulares c){
		return ResponseEntity.status(HttpStatus.CREATED).body(service.guardar(c));
	}
	
	@GetMapping("buscar/{id}")
	public ResponseEntity<?> buscar(@PathVariable int id){
		return ResponseEntity.status(HttpStatus.OK).body(service.buscar(id));
	}
	
	@PutMapping("editar")
	public ResponseEntity<?> editar(@RequestBody Celulares c){
		return ResponseEntity.status(HttpStatus.OK).body(service.editar(c));
	}
	
	@DeleteMapping("eliminar/{id}")
	public ResponseEntity<?> eliminar(@PathVariable int id){
		service.eliminar(id);
		return ResponseEntity.status(HttpStatus.OK).body("Eliminacion exitosa!");
	}
	
	@GetMapping("buscar-nombre/{nombre}")
	public ResponseEntity<?> buscarPorNombre(@PathVariable String nombre){
		return ResponseEntity.status(HttpStatus.OK).body(service.buscarPorNombre(nombre));
	}
	
	@GetMapping("buscar-precio/{precio}")
	public ResponseEntity<?> buscarPorPrecio(@PathVariable double precio){
		return ResponseEntity.status(HttpStatus.OK).body(service.buscarPorPrecioMayor(precio));
	}
}
