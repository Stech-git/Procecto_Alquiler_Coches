DROP DATABASE IF EXISTS AlquilerDeCoches;
CREATE DATABASE AlquilerDeCoches;
USE AlquilerDeCoches;

CREATE TABLE usuario(
    id INT UNSIGNED NOT NULL AUTO_INCREMENT,
    nombre VARCHAR(100) NOT NULL,
    apellidos VARCHAR(200) NOT NULL,
    correoElectronico VARCHAR(150) NOT NULL UNIQUE,
    nombreUsuario VARCHAR(50) NOT NULL UNIQUE,
    contrasena CHAR(64) NOT NULL,
    fechaCreacion TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    
    PRIMARY KEY (id)
);

CREATE TABLE coche(
    id INT UNSIGNED NOT NULL AUTO_INCREMENT,
    modelo VARCHAR(300) NOT NULL,
    marca ENUM('Toyota', 'Renault', 'Volkswagen', 'Hyundai', 'Seat', 'Peugeot', 'Audi', 'BMW') NOT NULL,
    color ENUM('blanco', 'negro', 'gris', 'plateado', 'azul', 'rojo', 'naranja', 'amarillo') NOT NULL,
    idPropietario INT UNSIGNED NOT NULL,
    numeroDePlazas INT UNSIGNED NOT NULL,
    fechaDeMatriculacion DATE NOT NULL,
    kilometraje INT UNSIGNED NOT NULL,
    etiqueta ENUM('A', 'B', 'C', 'ECO', '0') NOT NULL,
    precioDia DECIMAL(6, 2) UNSIGNED NOT NULL,
    consumo ENUM('Electrico', 'Gasolina', 'Diésel') NOT NULL,
    disponible TINYINT(1) NOT NULL DEFAULT 1,
    marchas ENUM('Manual', 'Automático') NOT NULL,
    urlImagen VARCHAR(2048) NOT NULL,
    fechaSubida DATE DEFAULT (CURRENT_DATE),
    
    PRIMARY KEY (id),
    CONSTRAINT fk_coche_propietario FOREIGN KEY (idPropietario) REFERENCES usuario(id) 
        ON DELETE CASCADE ON UPDATE CASCADE
);

CREATE TABLE alquiler(
    id INT UNSIGNED NOT NULL AUTO_INCREMENT,
    idCoche INT UNSIGNED NOT NULL,
    idAlquilador INT UNSIGNED NOT NULL,
    fechaInicio DATE NOT NULL,
    fechaFinal DATE NOT NULL,
    precioTotal DECIMAL(8, 2) UNSIGNED NOT NULL,
    
    PRIMARY KEY (id),
    CONSTRAINT fk_alquiler_coche FOREIGN KEY (idCoche) REFERENCES coche(id),
    CONSTRAINT fk_alquiler_cliente FOREIGN KEY (idAlquilador) REFERENCES usuario(id)
);

CREATE TABLE favoritos(
	id INT UNSIGNED NOT NULL AUTO_INCREMENT,
	idUsuario INT UNSIGNED NOT NULL,
	idCoche INT UNSIGNED NOT NULL,
	
   FOREIGN KEY (idUsuario) REFERENCES usuario(id),
   FOREIGN KEY (idCoche) REFERENCES coche(id),
   PRIMARY KEY (id)
);


INSERT INTO usuario (nombre, apellidos, correoElectronico, nombreUsuario, contrasena) VALUES
('Juan', 'Pérez Gómez', 'juan.perez@gmail.com', 'juanp', '123'),
('María', 'López Fernández', 'maria.lopez@gmail.com', 'marial', '123'),
('Carlos', 'Martínez Ruiz', 'carlos.martinez@gmail.com', 'carlosm', '123'),
('Ana', 'García Torres', 'ana.garcia@gmail.com', 'anag', '123'),
('Luis', 'Sánchez Molina', 'luis.sanchez@gmail.com', 'luiss', '123'),
('Laura', 'Romero Díaz', 'laura.romero@gmail.com', 'laurar', '123'),
('Pedro', 'Navarro Castillo', 'pedro.navarro@gmail.com', 'pedron', '123'),
('Sofía', 'Hernández Vega', 'sofia.hernandez@gmail.com', 'sofiah', '123'),
('Diego', 'Ortega Ramos', 'diego.ortega@gmail.com', 'diegoo', '123'),
('Elena', 'Morales Cruz', 'elena.morales@gmail.com', 'elenam', '123');


INSERT INTO coche
(modelo, marca, color, idPropietario, numeroDePlazas, fechaDeMatriculacion, kilometraje, etiqueta, precioDia, consumo, disponible, marchas, urlImagen)
VALUES
('Hyudai-i20', 'Hyundai', 'azul', 1, 5, '2022-01-01', 15000, 'C', 45.00, 'Gasolina', 1, 'Manual', 'https://www.diariomotor.com/imagenes/2020/02/hyundai-i20-vista-lateral-688726.jpg?class=XL'),
('Seat-tarraco', 'Seat', 'negro', 10, 5, '2017-07-23', 18000, 'C', 65.00, 'Gasolina', 1, 'Automático', 'https://garajeabierto.com/wp-content/uploads/2020/09/IMG_20200917_130727_resized_20200921_020255406.jpg'),
('Hyudai-i30', 'Hyundai', 'rojo', 2, 5, '2022-05-28', 16000, 'C', 50.00, 'Gasolina', 1, 'Manual', 'https://dmassets.hyundai.com/is/image/hyundaiautoever/HYU_PD_Nline_WAGON_EViz_Env_JHR-EngineRed_52910G4CA0_C04:21x9?wid=2685&hei=1150&fit=wrap,1'),
('Seat-arona', 'Seat', 'gris', 6, 5, '2022-10-05', 15000, 'C', 50.00, 'Gasolina', 1, 'Manual', 'https://www.diariomotor.com/imagenes/2025/11/0arona-690a5abeb5a6c.jpg?class=L'),
('Hyundai-ioniq5', 'Hyundai', 'gris', 3, 5, '2023-12-18', 8000, '0', 70.00, 'Electrico', 1, 'Automático', 'https://cdn-images.motor.es/image/m/756w504h/fotos-jato/hyundai/uploads/hyundai-ioniq-5-676ae5ef7124c.jpg'),
('Seat-leon', 'Seat', 'rojo', 9, 5, '2018-07-20', 15500, 'C', 55.00, 'Gasolina', 1, 'Manual', 'https://images.coches.com/_news_/2016/10/Seat-Leon-2017-3.jpg?w=1280&h=544'),
('BMW-Serie-2-gran-coupe', 'BMW', 'blanco', 6, 5, '2021-09-12', 15000, 'C', 65.00, 'Gasolina', 1, 'Automático', 'https://cdn-images.motor.es/image/m/1320w/fotos-noticias/2024/10/precios-bmw-serie-2-gran-coupe-2025-2024104736-1729073413_2.jpg'),
('Audi-q5', 'Audi', 'rojo', 5, 5, '2018-02-03', 19000, 'C', 75.00, 'Diésel', 1, 'Automático', 'https://imagenes.autobild.es/files/image_990_556/uploads/imagenes/2023/10/03/68ca520b355f7.jpeg'),
('Peugeot-e-3008', 'Peugeot', 'azul', 5, 5, '2015-06-13', 7000, '0', 70.00, 'Electrico', 1, 'Automático', 'https://static.motor.es/fotos-jato/peugeot/uploads/peugeot-e-3008-650754a1825e9.jpg'),
('Seat-ibiza', 'Seat', 'rojo', 8, 5, '2024-11-08', 14000, 'C', 45.00, 'Gasolina', 1, 'Manual', 'https://fotos.quecochemecompro.com/seat-ibiza/41301225.jpg?size=750x400'),
('Renault-captur', 'Renault', 'azul', 8, 5, '2012-04-12', 14000, 'C', 55.00, 'Gasolina', 1, 'Manual', 'https://cdn.motor1.com/images/mgl/MkOX3X/s1/renault-captur-esprit-alpine-e-tech-full-hybrid-2024.jpg'),
('Hyundai-tucson', 'Hyundai', 'negro', 5, 5, '2020-09-24', 17000, 'ECO', 65.00, 'Gasolina', 1, 'Automático', 'https://fotografias.lasexta.com/clipping/cmsimages02/2023/11/22/C6ADB3B0-A7A1-4F6A-9B6C-AFE40BD10553/hyundai-tucson-2024-1-fuente-hyundai_58.jpg?crop=1920,1089,x0,y151&width=1000&height=567&optimize=high&format=webply'),
('Peugeot-208', 'Peugeot', 'amarillo', 1, 5, '2021-12-01', 13000, 'C', 45.00, 'Gasolina', 1, 'Manual', 'https://www.km77.com/media/fotos/peugeot_208_2020_5_puertas_7082_1.jpg'),
('Audi-a1', 'Audi', 'amarillo', 1, 5, '2020-03-15', 12000, 'C', 55.00, 'Gasolina', 1, 'Manual', 'https://fotos.quecochemecompro.com/audi-a1/audi-a1-amarelo-sobre-techo.jpg?size=750x400'),
('BMW-x1', 'BMW', 'naranja', 9, 5, '2018-09-01', 16000, 'C', 68.00, 'Gasolina', 1, 'Automático', 'https://www.diariomotor.com/imagenes/2012/10/bmw-x1-vista-delantera-lateral-819901.jpg?class=XL'),
('Audi-q2', 'Audi', 'gris', 3, 5, '2016-07-31', 16000, 'C', 65.00, 'Gasolina', 1, 'Automático', 'https://cdn-datak.motork.net/configurator-imgs/cars/es/800/AUDI/Q2/40249_SUV-5-DOORS/audi-q2-2020-side-front.jpg'),
('Toyota-corolla', 'Toyota', 'rojo', 2, 5, '2018-11-18', 14000, 'ECO', 50.00, 'Gasolina', 1, 'Automático', 'https://www.diariomotor.com/imagenes/2021/09/toyota-corolla-hibrido-oferta-septiembre-2021-exterior-01.jpg?class=XL'),
('Audi-q3', 'Audi', 'naranja', 4, 5, '2019-10-20', 17000, 'C', 70.00, 'Gasolina', 1, 'Automático', 'https://hackercar.com/wp-content/uploads/2019/07/Audi-Q3-Sportback-2.jpg'),
('Renault-austral', 'Renault', 'gris', 7, 5, '2019-01-11', 16000, 'ECO', 65.00, 'Gasolina', 1, 'Automático', 'https://images.prismic.io/carwow/aDSC1CdWJ-7kSjIw_LHDRenaultAustral2025-02.jpg'),
('Peugeot-308', 'Peugeot', 'azul', 2, 5, '2019-05-30', 15000, 'C', 55.00, 'Gasolina', 1, 'Manual', 'https://www.hibridosyelectricos.com/uploads/s1/34/55/51/2021121715023916383.jpeg'),
('BMW-serie1', 'BMW', 'blanco', 8, 5, '2017-06-01', 13000, 'C', 60.00, 'Gasolina', 1, 'Manual', 'https://hackercar.com/wp-content/uploads/2019/09/BMW-Serie-1-en-promoci%C3%B3n.jpg'),
('Seat-ateca', 'Seat', 'rojo', 7, 5, '2023-06-30', 16000, 'C', 60.00, 'Gasolina', 1, 'Manual', 'https://www.seat.es/content/dam/public/seat-website/carworlds/ateca-2025/two-columns/seat-ateca-2025-urban-bumpers-black-roof-rails.jpg'),
('Volkswagen-golf', 'Volkswagen', 'blanco', 6, 5, '2025-08-06', 15000, 'C', 55.00, 'Gasolina', 1, 'Manual', 'https://assets.volkswagen.com/is/image/volkswagenag/blanco%20puro-1?Zml0PWNyb3AsMSZmbXQ9cG5nJndpZD04MDAmYWxpZ249MC4wMCwwLjAwJmJmYz1vZmYmYzRiMA=='),
('Volkswagen-t-roc', 'Volkswagen', 'amarillo', 9, 5, '2013-08-22', 16000, 'C', 60.00, 'Gasolina', 1, 'Manual', 'https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcRIcphBsWL9QAzYZdwrKabRAonnjYW3j8Erkw&s'),
('BMW-serie-3-touring', 'BMW', 'blanco', 7, 5, '2023-01-01', 17000, 'C', 70.00, 'Diésel', 1, 'Automático', 'https://alz-motors.es/wp-content/uploads/2021/01/BMW-Serie-3-19.jpg'),
('Renault-arkana', 'Renault', 'blanco', 6, 5, '2022-02-28', 15000, 'ECO', 60.00, 'Gasolina', 1, 'Automático', 'https://images.motor.es/fotos-jato/renault/arkana/2025/od/renault-arkana-od-a45_1744852078178.jpeg'),
('Hyundai-kona', 'Hyundai', 'azul', 4, 5, '2019-02-03', 14000, 'ECO', 55.00, 'Gasolina', 1, 'Manual', 'https://cdn.motor1.com/images/mgl/MQOXn/s3/primera-prueba-hyundai-kona-2020.webp'),
('Audi-a3', 'Audi', 'azul', 2, 5, '2024-10-29', 14000, 'C', 60.00, 'Gasolina', 1, 'Manual', 'https://www.qonecta.com/documents/80345/239505/nuevo_audi_a3_sportback_2020_quadis_2.jpg/ce68c263-6244-4da3-bbef-ab211fc4a1eb?t=1583329133794'),
('Peugeot-5008', 'Peugeot', 'blanco', 4, 5, '2023-09-11', 18000, 'C', 65.00, 'Diésel', 1, 'Automático', 'https://images.prd.kavak.io/eyJidWNrZXQiOiJrYXZhay1pbWFnZXMiLCJrZXkiOiJpbWFnZXMvNDY1MDcwL0VYVEVSSU9SLWZyb250U2lkZVBpbG90RGlzdGFuY2UtMTc2MzU2OTQ1NTMxNy5qcGVnIiwiZWRpdHMiOnsicmVzaXplIjp7IndpZHRoIjo1NDAsImhlaWdodCI6MzEwLCJiYWNrZ3JvdW5kIjp7InIiOjI1NSwiZyI6MjU1LCJiIjoyNTUsImFscGhhIjowfX19fQ=='),
('Renault-megane-e-tech', 'Renault', 'rojo', 10, 5, '2005-06-04', 6000, '0', 70.00, 'Electrico', 1, 'Automático', 'https://octane.rent/wp-content/uploads/2024/03/renault-megane-e-tech-red-1.jpg'),
('Volkswagen-id4', 'Volkswagen', 'amarillo', 7, 5, '2015-04-10', 8000, '0', 70.00, 'Electrico', 1, 'Automático', 'https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcQs0TsZPjya-JfGHhSGn81uW-i5JNVoQfUi8Q&s'),
('Toyota-yaris', 'Toyota', 'azul', 5, 5, '2024-01-28', 11000, 'ECO', 45.00, 'Gasolina', 1, 'Manual', 'https://hackercar.com/wp-content/uploads/2021/04/Toyota-Yaris-4.jpg'),
('BMW-x3', 'BMW', 'azul', 10, 5, '2025-11-01', 18000, 'C', 75.00, 'Diésel', 1, 'Automático', 'https://hips.hearstapps.com/hmg-prod/images/p90423901-highres-the-new-bmw-x3-m-com-1623232334.jpg?resize=640:*'),
('Toyota-c-hr', 'Toyota', 'rojo', 1, 5, '2019-06-07', 15000, 'ECO', 60.00, 'Gasolina', 1, 'Automático', 'https://static.motor.es/fotos-noticias/2017/10/precio-toyota-c-hr-2018-201740645_1.jpg'),
('Peugeot-2008', 'Peugeot', 'azul', 3, 5, '2020-07-20', 16000, 'C', 60.00, 'Gasolina', 1, 'Manual', 'https://carnovo.com/wp-content/uploads/2019/06/peugeot-2008-2020-1200x900.jpg '),
('Renault-clio', 'Renault', 'rojo', 9, 5, '2006-05-09', 12000, 'C', 45.00, 'Gasolina', 1, 'Manual', 'https://images.coches.com/_vn_/renault/Clio/af060ed370436d49452ebcdb22758699.jpg?w=1920&ar=4:3'),
('Toyota-rav4', 'Toyota', 'gris', 4, 5, '2021-02-26', 16000, 'ECO', 55.00, 'Gasolina', 1, 'Automático', 'https://static.motor.es/fotos-jato/toyota/uploads/toyota-rav4-6696eb232f69d.jpg '),
('Volkswagen-tiguan-allspace', 'Volkswagen', 'rojo', 10, 5, '2020-10-16', 18000, 'C', 70.00, 'Diésel', 1, 'Automático', 'https://e01-elmundo.uecdn.es/assets/multimedia/imagenes/2021/09/17/16318921497916.jpg'),
('Volkswagen-t-cross', 'Volkswagen', 'amarillo', 8, 5, '2014-02-09', 14000, 'C', 55.00, 'Gasolina', 1, 'Manual', 'https://images.coches.com/_vn_/volkswagen/T-Cross/c0d8402a93568d1d7d901032a3ad12cf.jpg?w=1920&ar=4:3'),
('Toyota-hilux', 'Toyota', 'amarillo', 3, 5, '2020-05-16', 20000, 'C', 70.00, 'Diésel', 1, 'Manual', 'https://img-s-msn-com.akamaized.net/tenant/amp/entityid/AA1Qc1D7.img?w=768&h=432&m=6');