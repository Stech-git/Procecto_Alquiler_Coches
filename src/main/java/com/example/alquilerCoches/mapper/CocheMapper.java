package com.example.alquilerCoches.mapper;

import java.sql.ResultSet;
import java.sql.SQLException;

import org.springframework.jdbc.core.RowMapper;

import com.example.alquilerCoches.entidades.Coche;

public class CocheMapper implements RowMapper<Coche> {

	
	public Coche mapRow(ResultSet rs, int rowNum) throws SQLException {

		return new Coche(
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
	}
}
