package com.mx.MarCelu.controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.mx.MarCelu.dominio.Marcas;
import com.mx.MarCelu.service.MarcasService;

@RestController
@RequestMapping("Marcas")
public class MarcasWS {

	@Autowired
	private MarcasService service;
	
	@GetMapping("listar")
	public ResponseEntity<?> listar(){
		return ResponseEntity.status(HttpStatus.OK).body(service.listar());
	}
	
	@PostMapping("guardar")
	public ResponseEntity<?> guardar(@RequestBody Marcas m){
		return ResponseEntity.status(HttpStatus.CREATED).body(service.guardar(m));
	}
	
	@GetMapping("buscar/{id}")
	public ResponseEntity<?> buscar(@PathVariable int id){
		return ResponseEntity.status(HttpStatus.OK).body(service.buscar(id));
	}
	
	@PutMapping("editar")
	public ResponseEntity<?> editar(@RequestBody Marcas m){
		return ResponseEntity.status(HttpStatus.OK).body(service.editar(m));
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
}