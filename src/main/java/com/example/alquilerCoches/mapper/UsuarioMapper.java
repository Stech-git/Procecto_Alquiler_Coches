package com.example.alquilerCoches.mapper;

import java.sql.ResultSet;
import java.sql.SQLException;

import org.springframework.jdbc.core.RowMapper;

import com.example.alquilerCoches.entidades.Usuario;

public class UsuarioMapper implements RowMapper<Usuario>{
	
	public Usuario mapRow(ResultSet rs, int rowNum) throws SQLException {
		
		return new Usuario(
				rs.getInt("id"),
				rs.getString("nombre"),
				rs.getString("apellidos"), 
				rs.getString("correoElectronico"),
				rs.getString("nombreUsuario"),
				rs.getString("fechaCreacion")
				);
		} 


}