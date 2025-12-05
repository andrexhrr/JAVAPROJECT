DROP DATABASE IF EXISTS concesionario;
CREATE DATABASE concesionario;
USE concesionario;


CREATE TABLE perfil (
  idPerfil int PRIMARY KEY AUTO_INCREMENT NOT NULL,
  nombrePerfil varchar(45) NOT NULL
);

CREATE TABLE clientes (
    id_cliente INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    apellido VARCHAR(100) NOT NULL,
    cedula VARCHAR(255),
    telefono VARCHAR(20)
);

CREATE TABLE marcas (
    id_marca INT AUTO_INCREMENT PRIMARY KEY,
    nombre_marca VARCHAR(100) NOT NULL UNIQUE
);

CREATE TABLE usuario (
  idUsuario int PRIMARY KEY NOT NULL AUTO_INCREMENT,
  usr varchar(45) NOT NULL,
  pass varchar(45) NOT NULL,
  idPerfil int NOT NULL,
  KEY fk_usuario_perfil_idx (idPerfil),
  CONSTRAINT fk_usuario_perfil FOREIGN KEY (idPerfil) REFERENCES perfil (idPerfil)
);

CREATE TABLE vendedores (
    id_vendedor INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    apellido VARCHAR(100) NOT NULL,
    cedula VARCHAR(20),
    telefono VARCHAR(20),
    fecha_contratacion DATE,
    idUsuario INT,
    FOREIGN KEY (idUsuario) REFERENCES usuario(idUsuario)
);

CREATE TABLE vehiculos (
    id_vehiculo INT AUTO_INCREMENT PRIMARY KEY,
    id_marca INT NOT NULL,
    modelo VARCHAR(100) NOT NULL,
    año INT NOT NULL,
    color VARCHAR(100),
    precio DECIMAL(12,2) NOT NULL,
    foto VARCHAR(255),
    stock INT NOT NULL,
    FOREIGN KEY (id_marca) REFERENCES marcas(id_marca)
);

CREATE TABLE ventas (
    id_venta INT AUTO_INCREMENT PRIMARY KEY,
    id_cliente INT NOT NULL,
    id_vendedor INT NOT NULL,
    fecha_venta DATETIME DEFAULT CURRENT_TIMESTAMP,
    total DECIMAL(12,2) NOT NULL,
    forma_pago VARCHAR(100),
    FOREIGN KEY (id_cliente) REFERENCES clientes(id_cliente),
    FOREIGN KEY (id_vendedor) REFERENCES vendedores(id_vendedor)
);

CREATE TABLE detalle_venta (
    id_detalle INT AUTO_INCREMENT PRIMARY KEY,
    id_venta INT NOT NULL,
    id_vehiculo INT NOT NULL,
    cantidad INT DEFAULT 1,
    subtotal DECIMAL(12,2) NOT NULL,
    FOREIGN KEY (id_venta) REFERENCES ventas(id_venta),
    FOREIGN KEY (id_vehiculo) REFERENCES vehiculos(id_vehiculo)
);

INSERT INTO perfil VALUES (1,'ADMINISTRADOR'),(2,'VENDEDORES');

INSERT INTO usuario VALUES 
(1,'ADMIN','1234',1),
(2,'TUKI','5678',2),
(3,'RAMIREZ','9012',2);

INSERT INTO marcas (nombre_marca) VALUES
('Toyota'),('Mazda'),('Chevrolet'),('Renault'),
('Nissan'),('Kia'),('Hyundai'),('Ford');

DELIMITER ;//

CREATE PROCEDURE registrarVehiculo(
    IN p_nombre_marca VARCHAR(100),
    IN p_modelo VARCHAR(100),
    IN p_año INT,
    IN p_color VARCHAR(100),
    IN p_precio DECIMAL(12,2),
    IN p_foto VARCHAR(255),
    IN p_stock INT
)
BEGIN
    DECLARE v_id_marca INT;

    SELECT id_marca INTO v_id_marca
    FROM marcas
    WHERE nombre_marca = p_nombre_marca
    LIMIT 1;

    INSERT INTO vehiculos (id_marca, modelo, año, color, precio, foto, stock)
    VALUES (v_id_marca, p_modelo, p_año, p_color, p_precio, p_foto, p_stock);
END;//


-- TRIGGER crear usuario AUTMAT.
CREATE TRIGGER crearUsuario
BEFORE INSERT ON vendedores
FOR EACH ROW
BEGIN
    DECLARE nombreUsuario VARCHAR(45);
    DECLARE contrasena VARCHAR(45);

    SET nombreUsuario = CONCAT(NEW.nombre, '_', NEW.apellido);
    SET contrasena = CONCAT(NEW.nombre, '123');

    INSERT INTO usuario (usr, pass, idPerfil)
    VALUES (nombreUsuario, contrasena, 2);

    SET NEW.idUsuario = LAST_INSERT_ID();
END;//


CREATE PROCEDURE ObtenerUltimoUsuario()
BEGIN
    SELECT idUsuario, usr, pass, idPerfil
    FROM usuario
    ORDER BY idUsuario DESC
    LIMIT 1;
END;//


CREATE PROCEDURE ObtenerMarcas()
BEGIN
    SELECT id_marca, nombre_marca FROM marcas ORDER BY nombre_marca;
END;//


CREATE PROCEDURE ObtenerModelosPorMarca(p_id_marca INT)
BEGIN
    SELECT 
        v.id_vehiculo, 
        v.modelo, 
        v.año,
        v.color,
        v.precio,
        v.stock
    FROM vehiculos v
    WHERE v.id_marca = p_id_marca
    ORDER BY v.modelo, v.año;
END;//


CREATE PROCEDURE login(p_usuario VARCHAR(45), p_pass VARCHAR(45))
BEGIN
    DECLARE v_idUsuario INT;
    DECLARE v_idPerfil INT;

    SELECT idUsuario, idPerfil INTO v_idUsuario, v_idPerfil
    FROM usuario 
    WHERE usr = p_usuario AND pass = p_pass
    LIMIT 1;

    IF v_idUsuario IS NOT NULL THEN
        SELECT v_idUsuario AS idUsuario, v_idPerfil AS idPerfil;
    ELSE
        SELECT 0 AS idUsuario, 0 AS idPerfil;
    END IF;
END;//


CREATE PROCEDURE registrarVendedor(
    p_nombre VARCHAR(100),
    p_apellido VARCHAR(100),
	p_cedula VARCHAR(20),
	p_telefono VARCHAR(100)

)
BEGIN
    INSERT INTO vendedores (nombre, apellido, cedula, telefono, fecha_contratacion)
    VALUES (p_nombre, p_apellido, p_cedula, p_telefono, curdate());
END;//


CREATE PROCEDURE vehiculos()
BEGIN
	SELECT modelo,año as Año,color,precio FROM vehiculos;
END;//


CREATE PROCEDURE CatalogoVehiculos(
    p_marca VARCHAR(100),
    p_modelo VARCHAR(100),
    p_año INT,
    p_color VARCHAR(50)
)
BEGIN
    SELECT 
        m.nombre_marca AS marca,
        v.modelo,
        v.año,
        v.color,
        v.precio,
        v.stock,
        v.foto
    FROM vehiculos v
    INNER JOIN marcas m ON v.id_marca = m.id_marca
    WHERE v.stock > 0
      AND (p_marca IS NULL OR m.nombre_marca LIKE CONCAT('%', p_marca, '%'))
      AND (p_modelo IS NULL OR v.modelo LIKE CONCAT('%', p_modelo, '%'))
      AND (p_año IS NULL OR v.año = p_año)
      AND (p_color IS NULL OR v.color LIKE CONCAT('%', p_color, '%'))
    ORDER BY m.nombre_marca, v.modelo, v.año;
END;//


CREATE PROCEDURE registrarVenta(
    IN p_nombre VARCHAR(50),
    IN p_apellido VARCHAR(50),
    IN p_cedula VARCHAR(20),
    IN p_telefono VARCHAR(20),
    IN p_id_usuario INT,
    IN p_id_vehiculo INT,
    IN p_cantidad INT,
    IN p_forma_pago VARCHAR(20)
)
BEGIN
    DECLARE v_precio DECIMAL(12,2);
    DECLARE v_total DECIMAL(12,2);
    DECLARE u_id_cliente INT;
    DECLARE u_id_venta INT;
    DECLARE v_id_vendedor INT;

    SELECT id_vendedor INTO v_id_vendedor
    FROM vendedores
    WHERE idUsuario = p_id_usuario
    LIMIT 1;

    IF v_id_vendedor IS NULL THEN
        SIGNAL SQLSTATE '45000' SET MESSAGE_TEXT = 'El usuario no tiene un vendedor asociado.';
    END IF;

    SELECT id_cliente INTO u_id_cliente 
    FROM clientes 
    WHERE cedula = p_cedula 
    LIMIT 1;

    IF u_id_cliente IS NULL THEN
        INSERT INTO clientes (nombre, apellido, cedula, telefono)
        VALUES (p_nombre, p_apellido, p_cedula, p_telefono);
        SET u_id_cliente = LAST_INSERT_ID();
    END IF;

    SELECT precio INTO v_precio FROM vehiculos WHERE id_vehiculo = p_id_vehiculo;
    SET v_total = v_precio * p_cantidad;

    INSERT INTO ventas (id_cliente, id_vendedor, total, forma_pago, fecha_venta)
    VALUES (u_id_cliente, v_id_vendedor, v_total, p_forma_pago, NOW());

    SET u_id_venta = LAST_INSERT_ID();

    INSERT INTO detalle_venta (id_venta, id_vehiculo, cantidad, subtotal)
    VALUES (u_id_venta, p_id_vehiculo, p_cantidad, v_total);

    UPDATE vehiculos 
    SET stock = stock - p_cantidad 
    WHERE id_vehiculo = p_id_vehiculo;
END;//


CREATE PROCEDURE ReporteVentaPorVendedor(
    IN p_cedula VARCHAR(20),
    IN p_fecha_inicio DATE,
    IN p_fecha_fin DATE
)
BEGIN
    SELECT 
        CONCAT(vdr.nombre, ' ', COALESCE(vdr.apellido, '')) AS nombre_vendedor,
        SUM(dv.cantidad) AS cantidad_vehiculos_vendidos,
        SUM(dv.subtotal) AS monto_total_ventas
    FROM ventas vt
    INNER JOIN vendedores vdr ON vt.id_vendedor = vdr.id_vendedor
    INNER JOIN detalle_venta dv ON vt.id_venta = dv.id_venta
    WHERE (p_cedula IS NULL OR vdr.cedula = p_cedula)
      AND (p_fecha_inicio IS NULL OR DATE(vt.fecha_venta) >= p_fecha_inicio)
      AND (p_fecha_fin IS NULL OR DATE(vt.fecha_venta) <= p_fecha_fin)
    GROUP BY vdr.id_vendedor, vdr.nombre, vdr.apellido
    ORDER BY monto_total_ventas DESC;
END;//



CREATE PROCEDURE ReporteInventarioVehiculos()
BEGIN
    SELECT  
        m.nombre_marca AS marca,
        v.modelo,
        v.año,
        v.color,
        v.precio,
        v.stock,
        v.foto
    FROM vehiculos v
    INNER JOIN marcas m ON v.id_marca = m.id_marca
    WHERE v.stock > 0
    ORDER BY m.nombre_marca, v.modelo, v.año;
END;//


CREATE PROCEDURE ReporteVentasPorRangoFechas(
    IN p_fecha_inicio DATE,
    IN p_fecha_fin DATE
)
BEGIN
    SELECT  
        c.nombre AS nombre_cliente,
        ven.nombre AS nombre_vendedor,
        v.fecha_venta,
        v.total
    FROM ventas v
    INNER JOIN clientes c ON v.id_cliente = c.id_cliente
    INNER JOIN vendedores ven ON v.id_vendedor = ven.id_vendedor
    WHERE DATE(v.fecha_venta) BETWEEN p_fecha_inicio AND p_fecha_fin
    ORDER BY v.fecha_venta ASC;
END;//


CREATE FUNCTION TotalRecaudadoVehiculo(p_id_vehiculo INT)
RETURNS DECIMAL(12,2)
DETERMINISTIC
BEGIN
    DECLARE total DECIMAL(12,2);

    SELECT SUM(subtotal) INTO total
    FROM detalle_venta
    WHERE id_vehiculo = p_id_vehiculo;

    IF total IS NULL THEN
        SET total = 0;
    END IF;

    RETURN total;
END;//


CREATE PROCEDURE ReporteVehiculosMasVendidos()
BEGIN
    SELECT  
        m.nombre_marca AS marca,
        v.modelo,
        v.año,
        SUM(dv.cantidad) AS total_vendidos,
        TotalRecaudadoVehiculo(v.id_vehiculo) AS total_recaudado
    FROM detalle_venta dv
    INNER JOIN vehiculos v ON dv.id_vehiculo = v.id_vehiculo
    INNER JOIN marcas m ON v.id_marca = m.id_marca
    GROUP BY v.id_vehiculo, m.nombre_marca, v.modelo, v.año
    ORDER BY total_vendidos DESC, total_recaudado DESC;
END;//

DELIMITER ;

INSERT INTO vendedores (nombre, apellido, cedula, telefono, fecha_contratacion)
VALUES
('Pacho', 'Ramirez', '1012345678', '3101234567', '2023-02-10'),
('Pirlo', 'Perez', '123456789', '3207654321', '2022-09-15'),
('Michael', 'Torres', '1029988776', '3009876543', '2021-07-22');

INSERT INTO clientes (nombre, apellido, cedula, telefono)
VALUES
('Juan', 'Diaz', '123456789', '3001112233'),
('Maria', 'Gomez', '987654321', '3004445566'),
('Luis', 'Martinez', '1122334455', '3007778899');

INSERT INTO vehiculos (id_marca, modelo, año, color, precio, foto, stock) VALUES
(1, 'Corolla', 2023, 'Gris', 95000000, 'corolla.jpg', 10),
(1, 'Corolla', 2023, 'Rojo', 95000000, 'corolla.jpg', 10),
(1, 'Corolla', 2023, 'Azul', 95000000, 'corolla.jpg', 10),

(2, 'CX-5', 2022, 'Blanco', 135000000, 'cx5.jpg', 8),
(2, 'CX-5', 2022, 'Negro', 135000000, 'cx5.jpg', 8),
(2, 'CX-5', 2022, 'Plata', 135000000, 'cx5.jpg', 8),

(3, 'Duster', 2022, 'Negro', 120000000, 'duster.jpg', 7),
(3, 'Duster', 2022, 'Gris', 120000000, 'duster.jpg', 7),
(3, 'Duster', 2022, 'Blanco', 120000000, 'duster.jpg', 7),

(4, 'Versa', 2024, 'Azul', 99000000, 'versa.jpg', 15),
(4, 'Versa', 2024, 'Rojo', 99000000, 'versa.jpg', 15),
(4, 'Versa', 2024, 'Gris', 99000000, 'versa.jpg', 15),

(5, 'Sportage', 2023, 'Blanco', 145000000, 'sportage.jpg', 6),
(5, 'Sportage', 2023, 'Rojo', 145000000, 'sportage.jpg', 6),
(5, 'Sportage', 2023, 'Negro', 145000000, 'sportage.jpg', 6),

(6, 'Tucson', 2022, 'Plata', 138000000, 'tucson.jpg', 5),
(6, 'Tucson', 2022, 'Azul', 138000000, 'tucson.jpg', 5),
(6, 'Tucson', 2022, 'Gris', 138000000, 'tucson.jpg', 5),

(7, 'Ranger', 2023, 'Gris', 175000000, 'ranger.jpg', 4),
(7, 'Ranger', 2023, 'Negro', 175000000, 'ranger.jpg', 4),
(7, 'Ranger', 2023, 'Azul', 175000000, 'ranger.jpg', 4);

INSERT INTO ventas (id_cliente, id_vendedor, total)
VALUES
(1, 1, 95000000),
(2, 2, 48000000),
(3, 3, 115000000);


select * from usuario;
select * from ventas;
select * from vendedores;