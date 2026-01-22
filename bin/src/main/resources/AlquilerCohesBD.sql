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

CREATE TABLE favoritos (
    idUsuario INT UNSIGNED NOT NULL,
    idCoche INT UNSIGNED NOT NULL,
    PRIMARY KEY (idUsuario, idCoche),
    FOREIGN KEY (idUsuario) REFERENCES usuario(id)
        ON DELETE CASCADE ON UPDATE CASCADE,
    FOREIGN KEY (idCoche) REFERENCES coche(id)
        ON DELETE CASCADE ON UPDATE CASCADE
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
('Hyudai-i20', 'Hyundai', 'azul', 1, 5, '2022-01-01', 15000, 'C', 45.00, 'Gasolina', 1, 'Manual', 'https://drive.google.com/uc?export=view&id=1Ry1nV91ZtyyZORUFISAmD7LFvPHfZTPd'),
('Hyudai-i30', 'Hyundai', 'rojo', 2, 5, '2022-05-28', 16000, 'C', 50.00, 'Gasolina', 1, 'Manual', 'https://drive.google.com/uc?export=view&id=1r-38F905twkeYg5nEZUqYgHQlYm8uy5i'),
('Hyundai-ioniq5', 'Hyundai', 'gris', 3, 5, '2023-12-18', 8000, '0', 70.00, 'Electrico', 1, 'Automático', 'https://drive.google.com/uc?export=view&id=1mCETLHWcFeadtV7S-KKwtC9o5Rk12iKF'),
('Hyundai-kona', 'Hyundai', 'azul', 4, 5, '2019-02-03', 14000, 'ECO', 55.00, 'Gasolina', 1, 'Manual', 'https://drive.google.com/uc?export=view&id=1j2ZZiGH6IJd1iFLwLZY9_2FU8g_cql3H'),
('Hyundai-tucson', 'Hyundai', 'negro', 5, 5, '2020-09-24', 17000, 'ECO', 65.00, 'Gasolina', 1, 'Automático', 'https://drive.google.com/uc?export=view&id=15jLvAPmU7GZDoL_qz2iMYOJlc76du84c'),


('Seat-arona', 'Seat', 'gris', 6, 5, '2022-10-05', 15000, 'C', 50.00, 'Gasolina', 1, 'Manual', 'https://drive.google.com/uc?export=view&id=18UM4St8PY0HEKHSOwyvO_BSI-XKWbfFQ'),
('Seat-ateca', 'Seat', 'rojo', 7, 5, '2023-06-30', 16000, 'C', 60.00, 'Gasolina', 1, 'Manual', 'https://drive.google.com/uc?export=view&id=1AK0SYkBULYBrsQIrSvnZbXvBW2ZyhwQL'),
('Seat-ibiza', 'Seat', 'rojo', 8, 5, '2024-11-08', 14000, 'C', 45.00, 'Gasolina', 1, 'Manual', 'https://drive.google.com/uc?export=view&id=1KaylINz2HwnuHCR44nxAMhh-ij7Dg_av'),
('Seat-leon', 'Seat', 'rojo', 9, 5, '2018-07-20', 15500, 'C', 55.00, 'Gasolina', 1, 'Manual', 'https://drive.google.com/uc?export=view&id=1hQ7UASmZwTL7dhmJRBckEbh7OREHEJFZ'),
('Seat-tarraco', 'Seat', 'negro', 10, 5, '2017-07-23', 18000, 'C', 65.00, 'Gasolina', 1, 'Automático', 'https://drive.google.com/uc?export=view&id=17TRcz-s7jrL6zTWZm-2VLcISL1V8ESMG'),


('Audi-a1', 'Audi', 'amarillo', 1, 5, '2020-03-15', 12000, 'C', 55.00, 'Gasolina', 1, 'Manual', 'https://drive.google.com/uc?export=view&id=1-s8bP6cPvbQudj1lm5MZafDm_M-YhMnE'),
('Audi-a3', 'Audi', 'azul', 2, 5, '2024-10-29', 14000, 'C', 60.00, 'Gasolina', 1, 'Manual', 'https://drive.google.com/uc?export=view&id=1fABVebFx65gVwyL6bbVPGEX1YXxHBBi8'),
('Audi-q2', 'Audi', 'gris', 3, 5, '2016-07-31', 16000, 'C', 65.00, 'Gasolina', 1, 'Automático', 'https://drive.google.com/uc?export=view&id=1dfPMze6XVW5csRFpUpi5KUzSMtFGJbBT'),
('Audi-q3', 'Audi', 'naranja', 4, 5, '2019-10-20', 17000, 'C', 70.00, 'Gasolina', 1, 'Automático', 'https://drive.google.com/uc?export=view&id=1-v5YSgr4jEGUqtU08P5_3HUH8Xnvo4j5'),
('Audi-q5', 'Audi', 'rojo', 5, 5, '2018-02-03', 19000, 'C', 75.00, 'Diésel', 1, 'Automático', 'https://drive.google.com/uc?export=view&id=1-ACI4ft7hWcTpm8rVOtFMeqVvKwvXQbJ'),


('BMW-Serie-2-gran-coupe', 'BMW', 'blanco', 6, 5, '2021-09-12', 15000, 'C', 65.00, 'Gasolina', 1, 'Automático', 'https://drive.google.com/uc?export=view&id=10o6wFZQMGDS__pAPHSn6kOnxRgVaZTLT'),
('BMW-serie-3-touring', 'BMW', 'blanco', 7, 5, '2023-01-01', 17000, 'C', 70.00, 'Diésel', 1, 'Automático', 'https://drive.google.com/uc?export=view&id=1X3judFpl_S0xi0OMDrq-lTeZuFAZNb5U'),
('BMW-serie1', 'BMW', 'blanco', 8, 5, '2017-06-01', 13000, 'C', 60.00, 'Gasolina', 1, 'Manual', 'https://drive.google.com/uc?export=view&id=1GOhet03EPzLLXLrPI_sXwnemQPhMguQL'),
('BMW-x1', 'BMW', 'naranja', 9, 5, '2018-09-01', 16000, 'C', 68.00, 'Gasolina', 1, 'Automático', 'https://drive.google.com/uc?export=view&id=1dTH1gM0E0JrcatBct00SD_mvBtHFgVXp'),
('BMW-x3', 'BMW', 'azul', 10, 5, '2025-11-01', 18000, 'C', 75.00, 'Diésel', 1, 'Automático', 'https://drive.google.com/uc?export=view&id=1CdNlM4XCLQV6h5ZqOz9AfOm8CnvgX2xz'),


('Peugeot-208', 'Peugeot', 'amarillo', 1, 5, '2021-12-01', 13000, 'C', 45.00, 'Gasolina', 1, 'Manual', 'https://drive.google.com/uc?export=view&id=1ek8H7T3NjUBwdLJ5s8nBhMGclFQzIrtp'),
('Peugeot-308', 'Peugeot', 'azul', 2, 5, '2019-05-30', 15000, 'C', 55.00, 'Gasolina', 1, 'Manual', 'https://drive.google.com/uc?export=view&id=1JLo3ht7gdAOgs8Z9CQ5yk5exsXGl9Dkc'),
('Peugeot-2008', 'Peugeot', 'azul', 3, 5, '2020-07-20', 16000, 'C', 60.00, 'Gasolina', 1, 'Manual', 'https://drive.google.com/uc?export=view&id=1E1BDlFJWDe4JFfs2PC5tm6R_x6mVroro'),
('Peugeot-5008', 'Peugeot', 'blanco', 4, 5, '2023-09-11', 18000, 'C', 65.00, 'Diésel', 1, 'Automático', 'https://drive.google.com/uc?export=view&id=1PLoFXmiVUHU1fRmppFtLRXCr2Z3G5YaA'),
('Peugeot-e-3008', 'Peugeot', 'azul', 5, 5, '2015-06-13', 7000, '0', 70.00, 'Electrico', 1, 'Automático', 'https://drive.google.com/uc?export=view&id=1BMphhub_OGHdfl0zqIrOrCbsbrxkb1Iz'),


('Renault-arkana', 'Renault', 'blanco', 6, 5, '2022-02-28', 15000, 'ECO', 60.00, 'Gasolina', 1, 'Automático', 'https://drive.google.com/uc?export=view&id=1CFHYlArG2fOvetZQJ7C8jiRgpPuSJsCT'),
('Renault-austral', 'Renault', 'gris', 7, 5, '2019-01-11', 16000, 'ECO', 65.00, 'Gasolina', 1, 'Automático', 'https://drive.google.com/uc?export=view&id=1nLRgR2HoxhJQeXMbAY7MHE5QFzO0Wqer'),
('Renault-captur', 'Renault', 'azul', 8, 5, '2012-04-12', 14000, 'C', 55.00, 'Gasolina', 1, 'Manual', 'https://drive.google.com/uc?export=view&id=1QVAvPgE19kASa-LSJf8Ffa9tawRaZIwX'),
('Renault-clio', 'Renault', 'rojo', 9, 5, '2006-05-09', 12000, 'C', 45.00, 'Gasolina', 1, 'Manual', 'https://drive.google.com/uc?export=view&id=1cPKcFLmpeZYko4Vm6ZqIWcf_ohcLTh0R'),
('Renault-megane-e-tech', 'Renault', 'rojo', 10, 5, '2005-06-04', 6000, '0', 70.00, 'Electrico', 1, 'Automático', 'https://drive.google.com/uc?export=view&id=1z-iU_OKEZgPP0vt7oDIVQJNgJbLGAVSP'),


('Toyota-c-hr', 'Toyota', 'rojo', 1, 5, '2019-06-07', 15000, 'ECO', 60.00, 'Gasolina', 1, 'Automático', 'https://drive.google.com/uc?export=view&id=1VOQZXC0eaB0h2IGHdUHRn2KoXf1G90ml'),
('Toyota-corolla', 'Toyota', 'rojo', 2, 5, '2018-11-18', 14000, 'ECO', 50.00, 'Gasolina', 1, 'Automático', 'https://drive.google.com/uc?export=view&id=1GPDTcaoXs_N0i_AddIg5J_OhvCTq3xF9'),
('Toyota-hilux', 'Toyota', 'amarillo', 3, 5, '2020-05-16', 20000, 'C', 70.00, 'Diésel', 1, 'Manual', 'https://drive.google.com/uc?export=view&id=1GOZIeKxG56g0uUr9O5KlWkBh2wvTk3o7'),
('Toyota-rav4', 'Toyota', 'gris', 4, 5, '2021-02-26', 16000, 'ECO', 55.00, 'Gasolina', 1, 'Automático', 'https://drive.google.com/uc?export=view&id=1v2FlEPEKNLdgjspGrzo4gB740iovTpL1'),
('Toyota-yaris', 'Toyota', 'azul', 5, 5, '2024-01-28', 11000, 'ECO', 45.00, 'Gasolina', 1, 'Manual', 'https://drive.google.com/uc?export=view&id=1tqaq71eabNXTABS6WQ5Q8zBe2Ov5pqKa'),


('Volkswagen-golf', 'Volkswagen', 'blanco', 6, 5, '2025-08-06', 15000, 'C', 55.00, 'Gasolina', 1, 'Manual', 'https://drive.google.com/uc?export=view&id=1zjAbVZx5EUVffgyX6Azie9Kdq5m1La5E'),
('Volkswagen-id4', 'Volkswagen', 'amarillo', 7, 5, '2015-04-10', 8000, '0', 70.00, 'Electrico', 1, 'Automático', 'https://drive.google.com/uc?export=view&id=1UzDX5E8UdSl5HPkBFAq1WwbbWqWR_8mU'),
('Volkswagen-t-cross', 'Volkswagen', 'amarillo', 8, 5, '2014-02-09', 14000, 'C', 55.00, 'Gasolina', 1, 'Manual', 'https://drive.google.com/uc?export=view&id=1acTGAVfKlvhGW2_I-ZLshHty9GxFRPIr'),
('Volkswagen-t-roc', 'Volkswagen', 'amarillo', 9, 5, '2013-08-22', 16000, 'C', 60.00, 'Gasolina', 1, 'Manual', 'https://drive.google.com/uc?export=view&id=15pVoF22oGh9WhL7LZXyn99QUrg0IdNzF'),
('Volkswagen-tiguan-allspace', 'Volkswagen', 'rojo', 10, 5, '2020-10-16', 18000, 'C', 70.00, 'Diésel', 1, 'Automático', 'https://drive.google.com/uc?export=view&id=1k4u7VGlu07Z8eGPoErJb5Piu5vTDUJ-M');

