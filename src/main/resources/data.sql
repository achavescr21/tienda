INSERT INTO categoria(descripcion,activo) VALUES
('Monitores',true),('Teclados',true),('Tarjeta Madre',true),('Celulares',true),('Chevy',true)
ON DUPLICATE KEY UPDATE descripcion=VALUES(descripcion);

INSERT INTO producto(descripcion,detalle,precio,existencias,activo,id_categoria) VALUES
('Monitor AOC 19','LED',23000,5,true,(SELECT id_categoria FROM categoria WHERE descripcion='Monitores')),
('Teclado gamer','mecánico',57000,2,true,(SELECT id_categoria FROM categoria WHERE descripcion='Teclados'))
ON DUPLICATE KEY UPDATE descripcion=VALUES(descripcion);


INSERT INTO usuario(username,password,nombre,apellidos,correo,telefono,activo) VALUES
('juan','1234','Juan','Castro Mora','jcastro@gmail.com','4556-8978',true),
('rebeca','1234','Rebeca','Contreras Mora','acontreras@gmail.com','5456-8789',true),
('pedro','1234','Pedro','Mena Loría','lmena@gmail.com','7898-8936',true),
('wmolinap','1234','Wilberth','Molina Pérez','wmolinap@gmail.com','88888888',true)
ON DUPLICATE KEY UPDATE correo=VALUES(correo);
