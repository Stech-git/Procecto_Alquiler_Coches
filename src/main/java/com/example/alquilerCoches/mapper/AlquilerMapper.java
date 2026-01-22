package com.example.alquilerCoches.mapper;

import java.sql.ResultSet;
import java.sql.SQLException;

import org.springframework.jdbc.core.RowMapper;

import com.example.alquilerCoches.entidades.Alquiler;
import com.example.alquilerCoches.entidades.Coche;
import com.example.alquilerCoches.entidades.Usuario;

public class AlquilerMapper implements RowMapper<Alquiler>{
	
	 
	 public Alquiler mapRow(ResultSet rs, int rowNum) throws SQLException {

	        Coche coche = new Coche(
					rs.getInt("id"),
					rs.getString("modelo"), 
					rs.getString("marca"), 
					rs.getString("color"),
					rs.getInt("idPropietario"),
					rs.getInt("numeroDePlazas"), 
					rs.getDate("fechaDeMatriculacion").toLocalDate(), 
					rs.getInt("kilometraje"),
					rs.getString("etiqueta"), 
					rs.getDouble("precioDia"), 
					rs.getString("consumo"),
					rs.getBoolean("disponible"), 
					rs.getString("marchas"), 
					rs.getString("urlImagen"),
					rs.getString("fechaSubida")
					);

	        Usuario usuario = new Usuario(
	                rs.getInt("usuario_id"),
	                rs.getString("nombre"),
	                rs.getString("apellidos"),
	                rs.getString("correoElectronico"),
	                rs.getString("nombreUsuario")
	        );

	        // Contruccion de alquiler
	        return new Alquiler(
	                rs.getInt("alquiler_id"),
	                coche,
	                usuario,
	                rs.getDate("fechaInicio").toLocalDate(),
	                rs.getDate("fechaFinal").toLocalDate(),
	                rs.getDouble("precioTotal")
	        );
		} 
}

