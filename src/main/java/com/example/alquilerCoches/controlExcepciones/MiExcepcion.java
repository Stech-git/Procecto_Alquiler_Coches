package com.example.alquilerCoches.controlExcepciones;

public class MiExcepcion extends RuntimeException {
	
	public int code;

	public MiExcepcion(String mensaje, int code) {
		super(mensaje);
		this.code = code;
	}
}
