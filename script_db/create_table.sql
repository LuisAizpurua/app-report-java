use datadb;
DROP TABLE IF EXISTS vendedor;
DROP TABLE IF EXISTS client;
DROP TABLE IF EXISTS departamento;
DROP TABLE IF EXISTS provincia;


create table provincia(
    ID INT PRIMARY KEY auto_increment,
    CODIGO VARCHAR(2) UNIQUE,
    DESCRIPCION VARCHAR(30)
);

create table departamento(
    ID INT PRIMARY KEY auto_increment,
    CODIGO VARCHAR(2) UNIQUE,
    DESCRIPCION VARCHAR(30)
);

create table client(
    ID INT PRIMARY KEY auto_increment,
    CEDULA VARCHAR(15),
    NOMBRE VARCHAR(30),
    APELLIDO VARCHAR(30),
    DIRECCION VARCHAR(50),
    TELEFONO VARCHAR(8),
    ID_PROVINCIA INT,
    COMPRA_ANUAL INT
);

create table vendedor(
    ID INT PRIMARY KEY auto_increment,
    CODIGO VARCHAR(4) unique,
    NOMBRE VARCHAR(20),
    APELLIDO VARCHAR(20),
    ID_DEPARTAMENTO INT,
    CARGO VARCHAR(20),
    VENTA_MENSUAL INT,
    VENTA_ANUAL INT
);

ALTER TABLE client ADD CONSTRAINT fk_client_provincia FOREIGN KEY (ID_PROVINCIA) REFERENCES provincia(ID);
ALTER TABLE vendedor ADD CONSTRAINT fk_vendedor_dept FOREIGN KEY (ID_DEPARTAMENTO) REFERENCES departamento(ID);