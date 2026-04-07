package com.mx.MarCelu.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.mx.MarCelu.dominio.Marcas;


public interface IMarcasDao extends JpaRepository<Marcas, Integer> {
	
	Marcas findByNombreIgnoreCase(String nombre);
	
	@Query(value = "SELECT * FROM MARCAS_DB WHERE UPPER(NOMBRE) = UPPER(:nombre)", nativeQuery = true)
	List<Marcas> buscarPorNombre(@Param("nombre") String nombre);

}
