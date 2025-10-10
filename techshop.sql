
DROP DATABASE IF EXISTS techshop;
CREATE DATABASE techshop CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE techshop;
DROP TABLE IF EXISTS categoria;
CREATE TABLE categoria (
    id_categoria INT NOT NULL AUTO_INCREMENT,
    descripcion   VARCHAR(100) NOT NULL,
    activo        BOOLEAN      NOT NULL DEFAULT TRUE,
    PRIMARY KEY (id_categoria)
) ENGINE = InnoDB;
DROP TABLE IF EXISTS producto;
CREATE TABLE producto (
    id_producto  INT NOT NULL AUTO_INCREMENT,
    id_categoria INT NOT NULL,
    descripcion  VARCHAR(150) NOT NULL,
    detalle      VARCHAR(500),
    precio       DECIMAL(10,2) NOT NULL DEFAULT 0,
    existencias  INT NOT NULL DEFAULT 0,
    ruta_imagen  VARCHAR(255),
    activo       BOOLEAN NOT NULL DEFAULT TRUE,
    PRIMARY KEY (id_producto),
    CONSTRAINT fk_producto_categoria
        FOREIGN KEY (id_categoria)
        REFERENCES categoria(id_categoria)
        ON UPDATE CASCADE
        ON DELETE RESTRICT
) ENGINE = InnoDB;
DROP TABLE IF EXISTS usuario;
CREATE TABLE usuario (
    id_usuario   INT NOT NULL AUTO_INCREMENT,
    username     VARCHAR(50)  NOT NULL UNIQUE,
    password     VARCHAR(255) NOT NULL,
    nombre       VARCHAR(100) NOT NULL,
    apellidos    VARCHAR(150) NOT NULL,
    correo       VARCHAR(150) NOT NULL UNIQUE,
    telefono     VARCHAR(30),
    ruta_imagen  VARCHAR(255),
    activo       BOOLEAN NOT NULL DEFAULT TRUE,
    PRIMARY KEY (id_usuario)
) ENGINE = InnoDB;
DROP TABLE IF EXISTS factura;
CREATE TABLE factura (
    id_factura INT NOT NULL AUTO_INCREMENT,
    id_usuario INT NOT NULL,
    fecha      DATE NOT NULL,
    total      DECIMAL(12,2) NOT NULL DEFAULT 0,
    estado     VARCHAR(30) NOT NULL DEFAULT 'PENDIENTE',
    PRIMARY KEY (id_factura),
    CONSTRAINT fk_factura_usuario
        FOREIGN KEY (id_usuario)
        REFERENCES usuario(id_usuario)
        ON UPDATE CASCADE
        ON DELETE RESTRICT
) ENGINE = InnoDB;
DROP TABLE IF EXISTS venta;
CREATE TABLE venta (
    id_venta    INT NOT NULL AUTO_INCREMENT,
    id_factura  INT NOT NULL,
    id_producto INT NOT NULL,
    precio      DECIMAL(10,2) NOT NULL,
    cantidad    INT NOT NULL DEFAULT 1,
    PRIMARY KEY (id_venta),
    CONSTRAINT fk_venta_factura
        FOREIGN KEY (id_factura)
        REFERENCES factura(id_factura)
        ON UPDATE CASCADE
        ON DELETE CASCADE,
    CONSTRAINT fk_venta_producto
        FOREIGN KEY (id_producto)
        REFERENCES producto(id_producto)
        ON UPDATE CASCADE
        ON DELETE RESTRICT
) ENGINE = InnoDB;
-- Categorías
INSERT INTO categoria (descripcion, activo) VALUES
('Tecnología', TRUE),
('Hogar', TRUE),
('Ropa', TRUE);

-- Productos
INSERT INTO producto (id_categoria, descripcion, detalle, precio, existencias, ruta_imagen, activo) VALUES
(1, 'Mouse inalámbrico', 'Mouse óptico 2.4 GHz', 9500.00, 50, 'img/mouse.png', TRUE),
(1, 'Teclado mecánico', 'Teclado mecánico switches azules', 35000.00, 20, 'img/teclado.png', TRUE),
(2, 'Cafetera eléctrica', 'Cafetera 1.5L', 28000.00, 15, 'img/cafetera.png', TRUE);
INSERT INTO usuario (username, password, nombre, apellidos, correo, telefono, ruta_imagen, activo) VALUES
('juan',     '1234', 'Juan',     'Castro Mora',    'jcastro@gmail.com',     '4556-8978',  NULL, TRUE),
('rebeca',   '1234', 'Rebeca',   'Contreras Mora', 'acontreras@gmail.com',  '5456-8789',  NULL, TRUE),
('pedro',    '1234', 'Pedro',    'Mena Loría',     'lmena@gmail.com',       '7898-8936',  NULL, TRUE),
('wmolinap', '1234', 'Wilberth', 'Molina Pérez',   'wmolinap@gmail.com',    '88888888',   NULL, TRUE);

INSERT INTO factura (id_usuario, fecha, total, estado) VALUES
(1, '2025-01-10', 0, 'PAGADA');

INSERT INTO venta (id_factura, id_producto, precio, cantidad) VALUES
(1, 1, 9500.00, 1),
(1, 2, 35000.00, 1);

UPDATE factura f
JOIN (
    SELECT id_factura, SUM(precio * cantidad) AS suma
    FROM venta
    GROUP BY id_factura
) v ON f.id_factura = v.id_factura
SET f.total = v.suma;
