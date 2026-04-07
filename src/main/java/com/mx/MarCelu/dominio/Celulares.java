	package com.mx.MarCelu.dominio;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "CELULARES_DB")
@Data
@AllArgsConstructor
@NoArgsConstructor

public class Celulares {
	
	@Id
	private int id;
	private String nombre;
	private double precio;
	private int ram;
	private int almacenamiento;
	
	@ManyToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "id_marca") 
	private Marcas marca;

}
