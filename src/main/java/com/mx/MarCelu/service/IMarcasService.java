package com.mx.MarCelu.service;

import java.util.List;

import com.mx.MarCelu.dominio.Marcas;

	public interface IMarcasService {
	Marcas guardar(Marcas m);
		
	Marcas editar(Marcas m);
		
	Marcas buscar(int id);
		
	void eliminar(int id);
		
	List<Marcas> listar();

}
