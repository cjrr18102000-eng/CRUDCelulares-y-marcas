package com.mx.MarCelu.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.mx.MarCelu.dao.IMarcasDao;
import com.mx.MarCelu.dominio.Marcas;


@Service
public class MarcasService implements IMarcasService {
	
	@Autowired
	private IMarcasDao dao;

	@Override
	public Marcas guardar(Marcas m) {
		return dao.save(m);
	}

	@Override
	public Marcas editar(Marcas m) {
		return dao.save(m);
	}

	@Override
	public Marcas buscar(int id) {
		return dao.findById(id).orElse(null);
	}

	@Override
	public void eliminar(int id) {
		dao.deleteById(id);
		
	}

	
	@Override
	public List<Marcas> listar() {
		return dao.findAll(Sort.by(Sort.Direction.ASC, "idMarcas"));
	}
	
	public List<Marcas> buscarPorNombre(String nombre){
		return dao.buscarPorNombre(nombre);
	}

}
