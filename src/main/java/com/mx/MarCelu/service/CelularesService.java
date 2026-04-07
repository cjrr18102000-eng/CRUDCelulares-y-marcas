package com.mx.MarCelu.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Service;

import com.mx.MarCelu.dao.ICelularesDao;
import com.mx.MarCelu.dominio.Celulares;




@Service
public class CelularesService implements ICelularesService {
	
	@Autowired
	private ICelularesDao dao;

	@Override
	public Celulares guardar(Celulares c) {
		
		return dao.save(c);
	}

	@Override
	public Celulares editar(Celulares c) {
		
		return dao.save(c);
	}

	@Override
	public Celulares buscar(int id) {
		
		return dao.findById(id).orElse(null);
	}

	@Override
	public void eliminar(int id) {
		dao.deleteById(id);
		
	}

	public Celulares buscarPorNombre(String nombre) {
		return dao.findByNombreIgnoreCase(nombre);
	}

	public List<Celulares> buscarPorPrecioMayor(double precio) {
		return dao.buscarPorPrecioMayor(precio);
	}

	@Override
	public List<Celulares> listar() {
		
		return dao.findAll();
	}
	
	
}
