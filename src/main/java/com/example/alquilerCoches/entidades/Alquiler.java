package com.example.alquilerCoches.entidades;

import java.time.LocalDate;

public class Alquiler {

	private int id;
	private Coche idCoche;
	private Usuario idAlquilador;
	private LocalDate fechaInicio;
	private LocalDate fechaFinal;
	private double precioTotal;

	public Alquiler() {
	}

	public Alquiler(int id, Coche idCoche, Usuario idAlquilador, LocalDate fechaInicio, LocalDate fechaFinal,
			double precioTotal) {
		this.id = id;
		this.idCoche = idCoche;
		this.idAlquilador = idAlquilador;
		this.fechaInicio = fechaInicio;
		this.fechaFinal = fechaFinal;
		this.precioTotal = precioTotal;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public Coche getIdCoche() {

		return idCoche;
	}

	public void setIdCoche(Coche idCoche) {
		this.idCoche = idCoche;
	}

	public void setCoche(Coche coche) {
		this.idCoche = coche;

	}

	public Usuario getAlquilador() {
		return idAlquilador;
	}

	public void setIdAlquilador(Usuario idAlquilador) {
		this.idAlquilador = idAlquilador;
	}

	public void setAlquilador(Usuario alquilador) {
		this.idAlquilador = alquilador;

	}

	public LocalDate getFechaInicio() {
		return fechaInicio;
	}

	public void setFechaInicio(LocalDate fechaInicio) {
		this.fechaInicio = fechaInicio;
	}

	public LocalDate getFechaFinal() {
		return fechaFinal;
	}

	public void setFechaFinal(LocalDate fechaFinal) {
		this.fechaFinal = fechaFinal;
	}

	public double getPrecioTotal() {
		return precioTotal;
	}

	public void setPrecioTotal(double precioTotal) {
		this.precioTotal = precioTotal;
	}

}