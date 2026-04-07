package com.mx.MarCelu.dominio;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;
import lombok.AccessLevel;

@Entity
@Table(name = "MARCAS_DB")
@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
@ToString

public class Marcas {
	
	@Id
	private int idMarcas;
	private String nombre;
	
	@Getter(AccessLevel.NONE)
	@Setter(AccessLevel.NONE)
	// Define cardinalidad, mapeo y persistencia
	@OneToMany(mappedBy = "marca", cascade = CascadeType.ALL)
	private List<Celulares> lista = new ArrayList<>();
	

}
