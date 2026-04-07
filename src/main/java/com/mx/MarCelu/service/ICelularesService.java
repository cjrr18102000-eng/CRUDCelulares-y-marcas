package com.mx.MarCelu.service;

import java.util.List;

import com.mx.MarCelu.dominio.Celulares;



public interface ICelularesService {
	
	Celulares guardar(Celulares c);
	
	Celulares editar(Celulares c);
		
	Celulares buscar(int id);
		
	void eliminar(int id);
		
	List<Celulares> listar();

}
