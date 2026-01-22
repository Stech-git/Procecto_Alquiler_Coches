package com.example.alquilerCoches;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.alquilerCoches.controlExcepciones.MiExcepcion;
import com.example.alquilerCoches.entidades.Alquiler;
import com.example.alquilerCoches.entidades.Coche;
import com.example.alquilerCoches.entidades.Usuario;
import com.example.alquilerCoches.mapper.AlquilerMapper;
import com.example.alquilerCoches.mapper.CocheMapper;
import com.example.alquilerCoches.mapper.UsuarioMapper;

@SpringBootApplication
@RestController
@CrossOrigin(origins = "http://127.0.0.1:5500") // Permite enviar peticiones desde dicho puerto
public class AlquilerCochesApplication {

	private final JdbcTemplate jdbcTemplate;

	public AlquilerCochesApplication(JdbcTemplate jdbcTemplate) {
		this.jdbcTemplate = jdbcTemplate;
	}

	public static void main(String[] args) {
		SpringApplication.run(AlquilerCochesApplication.class, args);
	}

	@GetMapping("/prueba")
	public List<Usuario> buscar() { // ojo, la clase Usuario debe tener los getters para pasar a JSON
		return jdbcTemplate.query("select * from usuario", new UsuarioMapper());
	}

	// Creacion de usuario
	@GetMapping("/crearUsuario")
	public Map<String, Integer> crearUsuario(@RequestParam String nombre, @RequestParam String apellidos,
			@RequestParam String correoElectronico, @RequestParam String contrasena, @RequestParam String nombreUsuario)
			throws MiExcepcion {

		// Comprobar si existe correo
		String sqlCorreo = "select count(*) from usuario where correoElectronico = ?";
		Integer existeCorreo = jdbcTemplate.queryForObject(sqlCorreo, Integer.class, correoElectronico);

		if (existeCorreo != null && existeCorreo > 0) {
			throw new MiExcepcion("El correo ya está registrado", 40401);
		}

		// Comprobar si existe nombreUsuario
		String sqlUsuario = "select count(*) from usuario where nombreUsuario = ?";
		Integer existeUsuario = jdbcTemplate.queryForObject(sqlUsuario, Integer.class, nombreUsuario);

		if (existeUsuario != null && existeUsuario > 0) {
			throw new MiExcepcion("El nombre de usuario ya existe", 40402);
		}

		// Insertar usuario (tu lógica original)
		String sqlInsert = """
				    insert into usuario
				    (nombre, apellidos, correoElectronico, contrasena, nombreUsuario)
				    values (?, ?, ?, ?, ?)
				""";

		int resultadoInsert = jdbcTemplate.update(sqlInsert, nombre, apellidos, correoElectronico, contrasena,
				nombreUsuario);

		// Obtener id del usuario creado
		String queryObtenerId = "select id from usuario where correoElectronico = ?";
		Integer id = jdbcTemplate.queryForObject(queryObtenerId, Integer.class, correoElectronico);

		// Respuesta
		Map<String, Integer> mapResultadoCrearUsuario = new HashMap<>();
		mapResultadoCrearUsuario.put("usuarioCreadoResultado", resultadoInsert);
		mapResultadoCrearUsuario.put("idPropio", id);

		return mapResultadoCrearUsuario;
	}

	// Subir un coche
	@GetMapping("/subirCoche")
	public int subirCoche(@RequestParam String modelo, @RequestParam String marca, @RequestParam String color,
			@RequestParam int idPropietario, @RequestParam int numeroDePlazas,
			@RequestParam LocalDate fechaDeMatriculacion, @RequestParam int kilometraje, @RequestParam String etiqueta,
			@RequestParam double precioDia, @RequestParam String consumo, @RequestParam boolean disponible,
			@RequestParam String marchas, @RequestParam String urlImagen) throws MiExcepcion {

		// Validaciones básicas
		if (numeroDePlazas <= 0) {
			throw new MiExcepcion("Número de plazas inválido", 40001);
		}

		if (precioDia <= 0) {
			throw new MiExcepcion("El precio por día debe ser mayor que 0", 40002);
		}

		// Comprobar que el propietario existe
		String sqlExisteUsuario = "select count(*) from usuario where id = ?";
		Integer existe = jdbcTemplate.queryForObject(sqlExisteUsuario, Integer.class, idPropietario);

		if (existe == null || existe == 0) {
			throw new MiExcepcion("El propietario no existe", 40401);
		}

		// Insertar coche
		String sql = """
				    insert into coche
				    (modelo, marca, color, idPropietario, numeroDePlazas, fechaDeMatriculacion,
				     kilometraje, etiqueta, precioDia, consumo, disponible, marchas, urlImagen)
				    values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
				""";

		int resultado = jdbcTemplate.update(sql, modelo, marca, color, idPropietario, numeroDePlazas,
				fechaDeMatriculacion, kilometraje, etiqueta, precioDia, consumo, disponible, marchas, urlImagen);

		// Verificar que realmente se insertó
		if (resultado == 0) {
			throw new MiExcepcion("No se pudo crear el coche", 50001);
		}

		return resultado;
	}

	// Editar coche
	@GetMapping("/editarCoche")
	public int editarCoche(@RequestParam int idCoche, @RequestParam String modelo, @RequestParam String marca,
			@RequestParam String color, @RequestParam int numeroDePlazas, @RequestParam LocalDate fechaDeMatriculacion,
			@RequestParam int kilometraje, @RequestParam String etiqueta, @RequestParam double precioDia,
			@RequestParam String consumo, @RequestParam boolean disponible, @RequestParam String marchas,
			@RequestParam String urlImagen) throws MiExcepcion {

		if (idCoche <= 0)
			throw new MiExcepcion("Id de coche inválido", 40021);
		if (numeroDePlazas <= 0)
			throw new MiExcepcion("Número de plazas inválido", 40001);
		if (precioDia <= 0)
			throw new MiExcepcion("El precio por día debe ser mayor que 0", 40002);

		String sql = """
				    update coche set
				        modelo = ?,
				        marca = ?,
				        color = ?,
				        numeroDePlazas = ?,
				        fechaDeMatriculacion = ?,
				        kilometraje = ?,
				        etiqueta = ?,
				        precioDia = ?,
				        consumo = ?,
				        disponible = ?,
				        marchas = ?,
				        urlImagen = ?
				    where id = ?
				""";

		int filas = jdbcTemplate.update(sql, modelo, marca, color, numeroDePlazas, fechaDeMatriculacion, kilometraje,
				etiqueta, precioDia, consumo, disponible, marchas, urlImagen, idCoche);

		if (filas == 0) {
			throw new MiExcepcion("El coche no existe", 40420);
		}

		return filas; // 1 si OK
	}

	// Inicio de sesion de Usuario
	@GetMapping("/iniciarSesion")
	public Map<String, Integer> iniciarSesion(@RequestParam String correo, @RequestParam String contrasena) {

		Map<String, Integer> verificacion = new HashMap<>();

		String sql = """
				    select id from usuario
				    where correoElectronico = ? and contrasena = ?
				""";

		try {
			Integer id = jdbcTemplate.queryForObject(sql, Integer.class, correo, contrasena);
			verificacion.put("inicioSesionCorrecto", 1);
			verificacion.put("idUsuario", id);
		} catch (EmptyResultDataAccessException e) {
			throw new MiExcepcion("Correo o contraseña incorrectos", 40101);
		}

		return verificacion;
	}
	
	// Para eliminar coche
	@GetMapping("/eliminarCoche")
	public int eliminarCoche(@RequestParam int idCoche) throws MiExcepcion {

	    if (idCoche <= 0) throw new MiExcepcion("Id de coche inválido", 40022);

	    int filas = jdbcTemplate.update("delete from coche where id = ?", idCoche);

	    if (filas == 0) {
	        throw new MiExcepcion("El coche no existe", 40422);
	    }

	    return filas; // 1 si OK
	}

	// PAra editar perfil de usuario
	@GetMapping("/editarUsuario")
	public int editarUsuario(
	        @RequestParam int idUsuario,
	        @RequestParam String nombre,
	        @RequestParam String apellidos,
	        @RequestParam String correoElectronico,
	        @RequestParam String nombreUsuario
	) throws MiExcepcion {

	    if (idUsuario <= 0) throw new MiExcepcion("Id de usuario inválido", 40031);

	    String sql = """
	        update usuario set
	            nombre = ?,
	            apellidos = ?,
	            correoElectronico = ?,
	            nombreUsuario = ?
	        where id = ?
	    """;

	    int filas = jdbcTemplate.update(sql, nombre, apellidos, correoElectronico, nombreUsuario, idUsuario);

	    if (filas == 0) {
	        throw new MiExcepcion("El usuario no existe", 40431);
	    }

	    return filas; // 1 si OK
	}

	
	// Listar Coches
	@GetMapping("/listarCoches")
	public List<Coche> listarCoches() {

		String sql = "select * from coche";

		// select * from coche where disponible = 1 order by fechaSubida desc

		List<Coche> coches = jdbcTemplate.query(sql, new CocheMapper());

		if (coches.isEmpty()) {
			throw new MiExcepcion("No hay coches disponibles", 40402);
		}

		return coches;
	}

	// Imprimer calendaria
	@GetMapping("/imprimirCalendario")
	public String imprimirCalendario(@RequestParam String fechaInicio, @RequestParam String fechaFinal) {

		if (fechaInicio == null || fechaInicio.isBlank()) {
			throw new MiExcepcion("Fecha de inicio obligatoria", 40010);
		}

		if (fechaFinal == null || fechaFinal.isBlank()) {
			throw new MiExcepcion("Fecha final obligatoria", 40011);
		}

		return "Calendario desde " + fechaInicio + " hasta " + fechaFinal;
	}

	// Información de coches
	@GetMapping("/verInfoCoche")
	public Coche verInfoCoche(@RequestParam int idCoche) {

		if (idCoche <= 0) {
			throw new MiExcepcion("Id de coche inválido", 40020);
		}

		String sql = "select * from coche where id = ?";
		Coche coche = jdbcTemplate.queryForObject(sql, new CocheMapper(), idCoche);

		return coche;
	}

	// Devuelve el correo del propietario del coche
	@GetMapping("/verCorreoIdPropietario")
	public String verCorreoIdPropietario(@RequestParam int idUsuario) {
		String sql = "select correoElectronico from usuario where id = ?";
		String correo = jdbcTemplate.queryForObject(sql, String.class, idUsuario);

		return correo;
	}

	// Comprobar que el coche esta disponible de tal fecha a tal fecha
	@GetMapping("/cocheDisponible")
	public Map<String, Integer> cocheDisponible(@RequestParam int idCoche, @RequestParam LocalDate fechaInicio,
			@RequestParam LocalDate fechaFinal) {

		if (fechaFinal.isBefore(fechaInicio)) {
			throw new MiExcepcion("Rango de fechas inválido", 40010);
		}

		String sqlSolape = """
				    select count(*)
				    from alquiler
				    where idCoche = ?
				      and not (fechaFinal < ? or fechaInicio > ?)
				""";

		Integer solapes = jdbcTemplate.queryForObject(sqlSolape, Integer.class, idCoche, fechaInicio, fechaFinal);

		Map<String, Integer> res = new HashMap<>();
		res.put("disponible", (solapes != null && solapes == 0) ? 1 : 0);
		return res;
	}

	// Crear alquiler de coche
	@GetMapping("/crearAlquiler")
	public int crearAlquiler(@RequestParam int idCoche, @RequestParam int idAlquilador,
			@RequestParam LocalDate fechaInicio, @RequestParam LocalDate fechaFinal, @RequestParam double precioTotal) {

		if (fechaFinal.isBefore(fechaInicio)) {
			throw new MiExcepcion("La fecha final no puede ser anterior a la fecha de inicio", 40010);
		}

		// comprobar coche existe
		try {
			jdbcTemplate.queryForObject("select id from coche where id = ?", Integer.class, idCoche);
		} catch (EmptyResultDataAccessException e) {
			throw new MiExcepcion("El coche no existe", 40440);
		}

		// comprobar usuario existe
		try {
			jdbcTemplate.queryForObject("select id from usuario where id = ?", Integer.class, idAlquilador);
		} catch (EmptyResultDataAccessException e) {
			throw new MiExcepcion("El usuario no existe", 40441);
		}

		// comprobar solape de fechas (LA CLAVE)
		String sqlSolape = """
				    select count(*)
				    from alquiler
				    where idCoche = ?
				      and not (fechaFinal < ? or fechaInicio > ?)
				""";
		Integer solapes = jdbcTemplate.queryForObject(sqlSolape, Integer.class, idCoche, fechaInicio, fechaFinal);

		if (solapes != null && solapes > 0) {
			throw new MiExcepcion("El coche ya está alquilado en esas fechas", 40910);
		}

		// insertar alquiler
		String sqlInsert = """
				    insert into alquiler (idCoche, idAlquilador, fechaInicio, fechaFinal, precioTotal)
				    values (?, ?, ?, ?, ?)
				""";

		int filas = jdbcTemplate.update(sqlInsert, idCoche, idAlquilador, fechaInicio, fechaFinal, precioTotal);

		if (filas == 0) {
			throw new MiExcepcion("No se pudo crear el alquiler", 50010);
		}

		return filas;
	}

	// Cancelar alquiler de coche
	@GetMapping("/cancelarAlquiler")
	public int cancelarAlquiler(@RequestParam int idAlquiler) {
		int filas = jdbcTemplate.update("delete from alquiler where id = ?", idAlquiler);
		if (filas == 0)
			throw new MiExcepcion("El alquiler no existe", 40460);
		return filas;
	}

	// Ver coches del usuario
	@GetMapping("/listarCochesUsuario")
	public List<Coche> listarCochesUsuario(@RequestParam int idUsuario) {

		// Comprobar que el usuario existe
		String sqlUsuario = "select id from usuario where id = ?";
		try {
			jdbcTemplate.queryForObject(sqlUsuario, Integer.class, idUsuario);
		} catch (EmptyResultDataAccessException e) {
			throw new MiExcepcion("El usuario no existe", 40450);
		}
		// Obtener coches del usuario
		String sql = "select * from coche where idPropietario = ?";
		List<Coche> coches = jdbcTemplate.query(sql, new CocheMapper(), idUsuario);
		// nolanzamos excepción si no tiene coches
		// Devuelve lista vacía
		return coches;
	}

	// Para ver la información de un usuario
	@GetMapping("/verInfoUsuario")
	public Usuario verInfoUsuario(@RequestParam int idUsuario) throws MiExcepcion {

		String sql = "select * from usuario where id = ?";

		try {
			return jdbcTemplate.queryForObject(sql, new UsuarioMapper(), idUsuario);
		} catch (EmptyResultDataAccessException e) {
			throw new MiExcepcion("El usuario no existe", 40401);
		}
	}

	// Lista de alquiler de coches
	@GetMapping("/listarAlquileres")
	public List<Alquiler> listarAlquileres() {

		String sql = """
				    SELECT
				        a.id AS alquiler_id,
				        a.fechaInicio,
				        a.fechaFinal,
				        a.precioTotal,

				        c.id AS coche_id,
				        c.modelo,
				        c.marca,
				        c.color,
				        c.numeroDePlazas,
				        c.fechaDeMatriculacion,
				        c.kilometraje,
				        c.etiqueta,
				        c.precioDia,
				        c.consumo,
				        c.disponible,
				        c.marchas,
				        c.urlImagen,

				        u.id AS usuario_id,
				        u.nombre,
				        u.apellidos,
				        u.correoElectronico,
				        u.nombreUsuario

				    FROM alquiler a
				    JOIN coche c ON a.idCoche = c.id
				    JOIN usuario u ON a.idAlquilador = u.id
				""";

		return jdbcTemplate.query(sql, new AlquilerMapper());
	}

	// Para los filtros de busqueda
	/*
	 * En base a los atributos primero voy a enviar: * Listado de marcas - * Listado
	 * de modelos de acuerdo a las marcas - * Listado de colores - * Listado de
	 * etiquetas - * Listado de consumo -
	 * 
	 * * --------------------------------------- En el front dropdown menu (o lo que
	 * sea) * Numero plazas de 2, 5, 7, 8 ... * Rango de fechas * Rango de km *
	 * Rango de precio * Marchas. Manual, Automático
	 * 
	 * ------------------------------------------
	 * 
	 * *
	 */

	@GetMapping("/listadoMarcas")
	public List<String> listadoMarcas() {

		String sql = "select distinct marca from coche";

		return jdbcTemplate.queryForList(sql, String.class);
	}

	// Los modelos necesitan de la marca para ser visualizados, para que
	// correspondan y sea realista
	@GetMapping("/listadoModelos")
	public List<String> listadoModelos(@RequestParam String marca) {

		String sql = "select distinct modelo from coche where marca = ?";

		return jdbcTemplate.queryForList(sql, String.class, marca);
	}

	@GetMapping("/listadoColores")
	public List<String> listadoColores() {

		String sql = "select distinct color from coche";

		return jdbcTemplate.queryForList(sql, String.class);

	}

	@GetMapping("/listadoEtiquetas")
	public List<String> listadoEtiquetas() {

		String sql = "select distinct etiqueta from coche";

		return jdbcTemplate.queryForList(sql, String.class);
	}

	@GetMapping("/listadoConsumo")
	public List<String> listadoConsumo() {

		String sql = "select distinct consumo from coche";

		return jdbcTemplate.queryForList(sql, String.class);
	}

	@GetMapping("/buscarConFiltros")
	public List<Coche> buscarConFiltros(@RequestParam(required = false) String marca,
			@RequestParam(required = false) String modelo, @RequestParam(required = false) String color,
			@RequestParam(required = false) String etiqueta, @RequestParam(required = false) String consumo,
			@RequestParam(required = false) Integer numeroDePlazas, @RequestParam(required = false) Integer anoMin,
			@RequestParam(required = false) Integer anoMax, @RequestParam(required = false) Integer kilometrajeMin,
			@RequestParam(required = false) Integer kilometrajeMax, @RequestParam(required = false) Double precioDiaMin,
			@RequestParam(required = false) Double precioDiaMax, @RequestParam(required = false) String marchas) {

		// Con un SB vamos contruyendo la query dependiendo de los parametros que vaya
		// recibiendo
		StringBuilder sql = new StringBuilder("select * from coche where disponible = 1");

		// Y en una lista voy almacenando las variables usadas para posteriormente
		// pasarlas a Array,
		// que las recibe el metodo de la query para completar los parametros
		List<Object> params = new ArrayList<>();

		// En bloques de if voy construyendo el SB y agregando el param a la lista
		// En caso de que el metodo reciba el parram en concreto, deja de ser null y
		// entra al if
		if (marca != null) {
			sql.append(" and marca = ?");
			params.add(marca);
		}
		if (modelo != null) {
			sql.append(" and modelo = ?");
			params.add(modelo);
		}
		if (color != null) {
			sql.append(" and color = ?");
			params.add(color);
		}
		if (etiqueta != null) {
			sql.append(" and etiqueta = ?");
			params.add(etiqueta);
		}
		if (consumo != null) {
			sql.append(" and consumo = ?");
			params.add(consumo);
		}
		if (numeroDePlazas != null) {
			sql.append(" and numeroDePlazas = ?");
			params.add(numeroDePlazas);
		}
		if (anoMin != null) {
			sql.append(" and YEAR(fechaDeMatriculacion) >= ?");
			params.add(anoMin);
		}
		if (anoMax != null) {
			sql.append(" and YEAR(fechaDeMatriculacion) <= ?");
			params.add(anoMax);
		}
		if (kilometrajeMin != null) {
			sql.append(" and kilometraje >= ?");
			params.add(kilometrajeMin);
		}
		if (kilometrajeMax != null) {
			sql.append(" and kilometraje <= ?");
			params.add(kilometrajeMax);
		}
		if (precioDiaMin != null) {
			sql.append(" and precioDia >= ?");
			params.add(precioDiaMin);
		}
		if (precioDiaMax != null) {
			sql.append(" and precioDia <= ?");
			params.add(precioDiaMax);
		}

		if (marchas != null && !marchas.isEmpty()) {
			sql.append(" and marchas = ?");
			params.add(marchas);
		}

		// ---- EJEMPLOS PARA PROBAR ---
		// http://localhost:8080/buscarConFiltros?marca=Seat&modelo=Seat-ibiza&color=rojo
		// http://localhost:8080/buscarConFiltros?modelo=Hyudai-i20&color=azul
		// http://localhost:8080/buscarConFiltros?kilometrajeMax=15000
		// http://localhost:8080/buscarConFiltros?precioDiaMin=50.0&precioDiaMax=60.0
		// http://localhost:8080/buscarConFiltros?marca=Hyundai&color=azul&etiqueta=C&consumo=Gasolina&numeroDePlazas=5&precioDiaMax=50.0&kilometrajeMax=20000&marchas=Manual

		System.out.println("PRUEBA QUERY -----------------: " + sql.toString());
		System.out.println("PRUEBA PARAM -----------------: " + params);

		return jdbcTemplate.query(sql.toString(), new CocheMapper(), params.toArray());

		// ------PENDIENTE!------------
		// ExceptionHandler para numeros negativos y otro que no deje ver modelos si
		// marcas == null
	}

	// Añadir coche favorito
	@GetMapping("/anadirFavorito")
	public Map<String, Integer> anadirFavorito(@RequestParam int idUsuario, @RequestParam int idCoche)
			throws MiExcepcion {

		Map<String, Integer> verificacion = new HashMap<>();
		// comprobar usuario
		String sqlUsuario = "select count(*) from usuario where id = ?";
		Integer existeUsuario = jdbcTemplate.queryForObject(sqlUsuario, Integer.class, idUsuario);
		if (existeUsuario == 0) {
			throw new MiExcepcion("El usuario no existe", 40401);
		}

		// Comprobar coche
		String sqlCoche = "select count(*) from coche where id = ?";
		Integer existeCoche = jdbcTemplate.queryForObject(sqlCoche, Integer.class, idCoche);
		if (existeCoche == 0) {
			throw new MiExcepcion("El coche no existe", 40402);
		}

		// Comprobar si se añadido antes o no
		String sqlFavorito = "select count(*) from favoritos where idUsuario = ? and idCoche = ?";
		Integer existeFavorito = jdbcTemplate.queryForObject(sqlFavorito, Integer.class, idUsuario, idCoche);

		if (existeFavorito > 0) {
			throw new MiExcepcion("El coche ya está en favoritos", 40901);
		}

		// Crea un insertar favorito si todo lo demas es correcto
		String sqlInsert = "insert into favoritos (idUsuario, idCoche) values (?, ?)";
		int resultado = jdbcTemplate.update(sqlInsert, idUsuario, idCoche);

		verificacion.put("añadirfavoritoCorrecto", resultado);
		return verificacion;
	}

	// Ver los favoritos
	@GetMapping("/verFavoritos")
	public List<Coche> verFavoritos(@RequestParam int idUsuario) throws MiExcepcion {

		// Se comprueba el usuario
		String sqlUsuario = "select count(*) from usuario where id = ?";
		Integer existeUsuario = jdbcTemplate.queryForObject(sqlUsuario, Integer.class, idUsuario);
		if (existeUsuario == 0) {
			throw new MiExcepcion("El usuario no existe", 40401);
		}

		String sql = """
				    select c.*
				    from favoritos f
				    join coche c on f.idCoche = c.id
				    where f.idUsuario = ?
				""";

		return jdbcTemplate.query(sql, new CocheMapper(), idUsuario);
	}

	// Comparar si coche esta en favoritos
	@GetMapping("/comprobarSiCocheEstaEnFavoritos")
	public Map<String, Integer> comprobarSiCocheEstaEnFavoritos(@RequestParam int idUsuario, @RequestParam int idCoche)
			throws MiExcepcion {

		Map<String, Integer> verificacion = new HashMap<>();

		String sqlExiste = "select count(*) from favoritos where idUsuario = ? and idCoche = ?";
		Integer existe = jdbcTemplate.queryForObject(sqlExiste, Integer.class, idUsuario, idCoche);

		// Comprobamos si existe, si no existe mandamos un 0
		if (existe == 0) {
			verificacion.put("cocheEnFavoritos", 0);
		} else {
			verificacion.put("cocheEnFavoritos", 1);
		}
		return verificacion;

	}

	// Elimiar de lista de favoritos
	@GetMapping("/eliminarFavorito")
	public Map<String, Integer> eliminarFavorito(@RequestParam int idUsuario, @RequestParam int idCoche)
			throws MiExcepcion {

		Map<String, Integer> verificacion = new HashMap<>();

		String sqlExiste = "select count(*) from favoritos where idUsuario = ? and idCoche = ?";
		Integer existe = jdbcTemplate.queryForObject(sqlExiste, Integer.class, idUsuario, idCoche);

		if (existe == 0) {
			throw new MiExcepcion("El favorito no existe", 40403);
		}

		String sqlDelete = "delete from favoritos where idUsuario = ? and idCoche = ?";
		int resultado = jdbcTemplate.update(sqlDelete, idUsuario, idCoche);

		verificacion.put("EliminarFavoritoCorrecto", resultado);
		return verificacion;

	}

}
