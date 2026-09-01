package com.empresa.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "alumno")

public class Alumno {

	@Id
	private int idAlumno;
	private String nombre;
	private String apellido;
}
