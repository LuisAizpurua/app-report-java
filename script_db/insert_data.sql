use datadb;
-- ALTER TABLE departamento AUTO_INCREMENT = 1;

 INSERT INTO provincia (CODIGO, DESCRIPCION) VALUES
 ('01', 'Bocas del toro'),
 ('02', 'Cocle'),
 ('03', 'Colon'),
 ('04', 'Chiriqui'),
 ('05', 'Darien'),
 ('06', 'Herrera'),
 ('07', 'Los santos'),
 ('08', 'Panama'),
 ('09', 'Veraguas');

 INSERT INTO departamento (CODIGO, DESCRIPCION) VALUES
 ('D1', 'Ventas'),
 ('D2', 'Marketing'),
 ('D3', 'Logística');

 INSERT INTO client (CEDULA, NOMBRE, APELLIDO, DIRECCION, TELEFONO, ID_PROVINCIA, COMPRA_ANUAL) VALUES
 ('8-123-456', 'Juan', 'Perez', 'Calle 1', '60012345', 08, 45000),
 ('8-987-654', 'Maria', 'Gomez', 'Avenida 3', '61234567', 08, 30000);

 INSERT INTO vendedor (CODIGO, NOMBRE, APELLIDO, ID_DEPARTAMENTO, CARGO, VENTA_MENSUAL, VENTA_ANUAL) VALUES
 ('V001', 'Carlos', 'Martínez', 1, 'Ejecutivo', 5000, 60000),
 ('V002', 'Laura', 'Rodríguez', 2, 'Analista', 3000, 36000);

-- delete from vendedor;
-- delete from client;
-- delete from departamento;
-- delete from provincia;