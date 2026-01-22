package com.example.alquilerCoches.entidades;

import java.time.LocalDate;

public class Coche {

	private int id;
	private String modelo;
	private String marca;
	private String color;
	private int idPropietario;
	private int numeroDePlazas;
	private LocalDate fechaDeMatriculacion;
	private int kilometraje;
	private String etiqueta;
	private double precioDia;
	private String consumo;
	private boolean disponible;
	private String marchas;
	private String urlImagen;
	private String fechaSubida;

	// COnstructor vacio
	public Coche() {
	}

	
	public Coche(int id, String modelo, String marca, String color, int idPropietario, int numeroDePlazas,
			LocalDate fechaDeMatriculacion, int kilometraje, String etiqueta, double precioDia, String consumo,
			boolean disponible, String marchas, String urlImagen, String fechaSubida) {
		this.id = id;
		this.modelo = modelo;
		this.marca = marca;
		this.color = color;
		this.idPropietario = idPropietario;
		this.numeroDePlazas = numeroDePlazas;
		this.fechaDeMatriculacion = fechaDeMatriculacion;
		this.kilometraje = kilometraje;
		this.etiqueta = etiqueta;
		this.precioDia = precioDia;
		this.consumo = consumo;
		this.disponible = disponible;
		this.marchas = marchas;
		this.urlImagen = urlImagen;
		this.fechaSubida = fechaSubida;
	}


	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getModelo() {
		return modelo;
	}

	public void setModelo(String modelo) {
		this.modelo = modelo;
	}

	public String getMarca() {
		return marca;
	}

	public void setMarca(String marca) {
		this.marca = marca;
	}

	public String getColor() {
		return color;
	}

	public void setColor(String color) {
		this.color = color;
	}

	public int getIdPropietario() {
		return idPropietario;
	}

	public void setIdPropietario(int idPropietario) {
		this.idPropietario = idPropietario;
	}

	public int getNumeroDePlazas() {
		return numeroDePlazas;
	}

	public void setNumeroDePlazas(int numeroDePlazas) {
		this.numeroDePlazas = numeroDePlazas;
	}

	public LocalDate getFechaDeMatriculacion() {
		return fechaDeMatriculacion;
	}

	public void setFechaDeMatriculacion(LocalDate fechaDeMatriculacion) {
		this.fechaDeMatriculacion = fechaDeMatriculacion;
	}

	public int getKilometraje() {
		return kilometraje;
	}

	public void setKilometraje(int kilometraje) {
		this.kilometraje = kilometraje;
	}

	public String getEtiqueta() {
		return etiqueta;
	}

	public void setEtiqueta(String etiqueta) {
		this.etiqueta = etiqueta;
	}

	public double getPrecioDia() {
		return precioDia;
	}

	public void setPrecioDia(double precioDia) {
		this.precioDia = precioDia;
	}

	public String getConsumo() {
		return consumo;
	}

	public void setConsumo(String consumo) {
		this.consumo = consumo;
	}

	public boolean isDisponible() {
		return disponible;
	}

	public void setDisponible(boolean disponible) {
		this.disponible = disponible;
	}

	public String getMarchas() {
		return marchas;
	}

	public void setMarchas(String marchas) {
		this.marchas = marchas;
	}

	public String getUrlImagen() {
		return urlImagen;
	}

	public void setUrlImagen(String urlImagen) {
		this.urlImagen = urlImagen;
	}

}