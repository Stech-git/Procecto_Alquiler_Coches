package com.example.alquilerCoches.controlExcepciones;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class ControlExcepciones  {

	@ExceptionHandler(MiExcepcion.class)
	public ResponseEntity<String> manejadorExcFuncional(MiExcepcion e) {
		System.err.println(e + " code:" + e.code);
		return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
	}

	@ExceptionHandler(Exception.class)
	public ResponseEntity<String> manejarExcGeneral(Exception e) {
		System.err.println(e);
		return new ResponseEntity<>("Error " + e, HttpStatus.INTERNAL_SERVER_ERROR);
	}
	
	
	
}


