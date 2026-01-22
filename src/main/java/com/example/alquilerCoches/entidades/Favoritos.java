package com.example.alquilerCoches.entidades;

public class Favoritos {

	private int idUsuario;
	private int idCoche;

	public Favoritos() {
	}

	public Favoritos(int idUsuario, int idCoche) {
		this.idUsuario = idUsuario;
		this.idCoche = idCoche;
	}

	// Getters y setters
	public int getIdUsuario() {
		return idUsuario;
	}

	public void setIdUsuario(int idUsuario) {
		this.idUsuario = idUsuario;
	}

	public int getIdCoche() {
		return idCoche;
	}

	public void setIdCoche(int idCoche) {
		this.idCoche = idCoche;
	}
}
