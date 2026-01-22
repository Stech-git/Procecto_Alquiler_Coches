package com.example.alquilerCoches.entidades;

import com.fasterxml.jackson.annotation.JsonIgnore;

public class Usuario {

	private int id;
	private String nombre;
	private String apellidos;
	private String correoElectronico;
	private String nombreUsuario;
	@JsonIgnore
	private String contrasena;
	private String fechaCreacion;

	public Usuario() {

	}

	public Usuario(int id, String nombre, String apellidos, String correoElectronico, String nombreUsuario) {
		this.id = id;
		this.nombre = nombre;
		this.apellidos = apellidos;
		this.correoElectronico = correoElectronico;
		this.nombreUsuario = nombreUsuario;
	}

	public Usuario(int id, String nombre, String apellidos, String correoElectronico, String nombreUsuario,
			String fechaCreacion) {
		this.id = id;
		this.nombre = nombre;
		this.apellidos = apellidos;
		this.correoElectronico = correoElectronico;
		this.nombreUsuario = nombreUsuario;
		this.fechaCreacion = fechaCreacion;
	}

	public Usuario(int id, String nombre, String apellidos, String correoElectronico, String nombreUsuario,
			String contrasena, String fechaCreacion) {
		this.id = id;
		this.nombre = nombre;
		this.apellidos = apellidos;
		this.correoElectronico = correoElectronico;
		this.nombreUsuario = nombreUsuario;
		this.contrasena = contrasena;
		this.fechaCreacion = fechaCreacion;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getApellidos() {
		return apellidos;
	}

	public void setApellidos(String apellidos) {
		this.apellidos = apellidos;
	}

	public String getCorreoElectronico() {
		return correoElectronico;
	}

	public void setCorreoElectronico(String correoElectronico) {
		this.correoElectronico = correoElectronico;
	}

	public String getNombreUsuario() {
		return nombreUsuario;
	}

	public void setNombreUsuario(String nombreUsuario) {
		this.nombreUsuario = nombreUsuario;
	}

	public String getContrasena() {
		return contrasena;
	}

	public void setContrasena(String contrasena) {
		this.contrasena = contrasena;
	}

	public String getFechaCreacion() {
		return fechaCreacion;
	}

	public void setFechaCreacion(String fechaCreacion) {
		this.fechaCreacion = fechaCreacion;
	}

}