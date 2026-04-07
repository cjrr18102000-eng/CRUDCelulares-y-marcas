package com.mx.MarCelu.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.mx.MarCelu.dominio.Celulares;


public interface ICelularesDao extends JpaRepository<Celulares, Integer>{
	
	// Método automático
		Celulares findByNombreIgnoreCase(String nombre);
		
		// Método con @Query (por precio)
		@Query(value = "SELECT * FROM CELULARES_DB WHERE PRECIO > :precio", nativeQuery = true)
		List<Celulares> buscarPorPrecioMayor(@Param("precio") double precio);

}
