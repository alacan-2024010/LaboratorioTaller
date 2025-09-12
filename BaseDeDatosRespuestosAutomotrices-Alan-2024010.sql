drop database if exists DB_VentaRepuestosAutomotrices;
create database DB_VentaRepuestosAutomotrices;
use DB_VentaRepuestosAutomotrices;

create table clientes(
	codigo_cliente int auto_increment,
    nombre varchar(20),
    apellido varchar(20),
    correo varchar(100)unique,
    primary key PK_codigo_cliente(codigo_cliente)
);

create table empleados(
	codigo_empleado int auto_increment,
    nombre varchar(20),
    apellido varchar(20),
    puesto varchar(50),
    telefono varchar(10)unique,
    correo varchar(100)unique,
    primary key PK_codigo_empleado(codigo_empleado)
);

create table repuestos(
	codigo_repuesto int auto_increment,
    nombre varchar(30),
    marca varchar(30),
    modelo_vehiculo varchar(50),
    cantidad int,
    precio decimal(10,2),
	primary key PK_codigo_repuesto(codigo_repuesto)
);

create table facturas(
	codigo_factura int auto_increment,
    fecha date,
    total decimal(10,2),
    primary key PK_codigo_factura(codigo_factura),
    codigo_empleado int,
    codigo_cliente int,
    constraint FK_codigo_empleado foreign key(codigo_empleado)
		references empleados(codigo_empleado)on delete cascade,
	constraint FK_codigo_cliente foreign key(codigo_cliente)
		references clientes(codigo_cliente) on delete cascade
);

Delimiter $$
	create procedure sp_AgregarClientes(
		in nombre varchar(20),
        in apellido varchar(20),
		in correo varchar(100))
	begin 
		insert into clientes(nombre,apellido,correo)
			values (nombre,apellido,correo);
	end $$
Delimiter ;
call sp_AgregarClientes('Carlos', 'Gómez', 'carlos@gmail.com');
call sp_AgregarClientes('Ana', 'Martínez', 'ana@yahoo.com');
call sp_AgregarClientes('Luis', 'Pérez', 'luis@outlook.com');
call sp_AgregarClientes('María', 'Fernández', 'maria@gmail.com');
call sp_AgregarClientes('José', 'Ramírez', 'jose@kinal.edu.gt');
call sp_AgregarClientes('Laura', 'López', 'laura@hotmail.com');
call sp_AgregarClientes('Pedro', 'Castro', 'pedro@yahoo.com');
call sp_AgregarClientes('Sofía', 'Hernández', 'sofia@gmail.com');
call sp_AgregarClientes('Miguel', 'Torres', 'miguel@outlook.com');
call sp_AgregarClientes('Elena', 'Vásquez', 'elena@gmail.com');

Delimiter $$
	create procedure sp_AgregarEmpleados(
		in nombre varchar(20),
        in apellido varchar(20),
		in puesto varchar(50),
        in telefono varchar(10),
		in correo varchar(100))
	begin 
		insert into empleados(nombre,apellido,puesto,telefono,correo)
			values (nombre,apellido,puesto,telefono,correo);
	end $$
Delimiter ;
call sp_AgregarEmpleados('Lionel', 'Messi', 'Vendedor', '55201263', 'lionel@gmail.com');
call sp_AgregarEmpleados('Cristiano', 'Ronaldo', 'Gerente de ventas', '54789632', 'cristiano@gmail.com');
call sp_AgregarEmpleados('Neymar', 'Jr', 'Asistente de ventas', '58741236', 'neymar@gmail.com');
call sp_AgregarEmpleados('Kylian', 'Mbappé', 'Vendedor', '59687420', 'kylian@gmail.com');
call sp_AgregarEmpleados('Luka', 'Modrić', 'Supervisor de ventas', '62410789', 'luka@gmail.com');
call sp_AgregarEmpleados('Robert', 'Lewandowski', 'Vendedor', '36524178', 'robert@gmail.com');
call sp_AgregarEmpleados('Erling', 'Haaland', 'Asistente de ventas', '20103060', 'erling@gmail.com');
call sp_AgregarEmpleados('Mohamed', 'Salah', 'Vendedor', '85741236', 'mohamed@gmail.com');
call sp_AgregarEmpleados('Kevin', 'De Bruyne', 'Gerente de tienda', '69857412', 'kevin@gmail.com');
call sp_AgregarEmpleados('Antoine', 'Griezmann', 'Vendedor', '20514236', 'antoine@gmail.com');

Delimiter $$
	create procedure sp_AgregarRespuestos(
		in nombre varchar(30),
		in marca varchar(30),
		in modelo_vehiculo varchar(50),
		in cantidad int,
		in precio decimal(10,2))
	begin 
		insert into repuestos(nombre,marca,modelo_vehiculo,cantidad,precio)
			values (nombre,marca,modelo_vehiculo,cantidad,precio);
	end $$
Delimiter ;
call sp_AgregarRespuestos('Filtro de aceite', 'Bosch', 'Toyota Corolla', 50, 15.99);
call sp_AgregarRespuestos('Pastillas de freno', 'Brembo', 'Honda Civic', 40, 45.50);
call sp_AgregarRespuestos('Bujías', 'NGK', 'Ford Fiesta', 100, 8.75);
call sp_AgregarRespuestos('Amortiguadores', 'Monroe', 'Chevrolet Spark', 30, 120.00);
call sp_AgregarRespuestos('Aceite motor 5W30', 'Castrol', 'Toyota Corolla', 200, 25.99);
call sp_AgregarRespuestos('Correa de distribución', 'Gates', 'Honda Civic', 20, 60.00);
call sp_AgregarRespuestos('Radiador', 'Valeo', 'Ford Fiesta', 10, 180.50);
call sp_AgregarRespuestos('Lámpara faro', 'Philips', 'Chevrolet Spark', 50, 30.00);
call sp_AgregarRespuestos('Filtro de aire', 'Mann', 'Toyota Corolla', 70, 12.50);
call sp_AgregarRespuestos('Batería', 'Exide', 'Honda Civic', 15, 150.00);

Delimiter $$
	create procedure sp_AgregarFacturas(
		in fecha date,
		in total decimal(10,2),
		in codigo_empleado int,
		in codigo_cliente int)
	begin 
		insert into facturas(fecha,total,codigo_empleado,codigo_cliente)
			values (fecha,total,codigo_empleado,codigo_cliente);
	end $$
Delimiter ;
call sp_AgregarFacturas('2025-09-01', 120.50, 1, 1);
call sp_AgregarFacturas('2025-09-02', 250.00, 2, 2);
call sp_AgregarFacturas('2025-09-03', 75.25, 3, 3);
call sp_AgregarFacturas('2025-09-04', 300.00, 4, 4);
call sp_AgregarFacturas('2025-09-05', 180.75, 5, 5);
call sp_AgregarFacturas('2025-09-06', 95.50, 6, 6);
call sp_AgregarFacturas('2025-09-07', 210.00, 7, 7);
call sp_AgregarFacturas('2025-09-08', 150.25, 8, 8);
call sp_AgregarFacturas('2025-09-09', 330.00, 9, 9);
call sp_AgregarFacturas('2025-09-10', 275.50, 10, 10);

select * from clientes;
select * from empleados;
select * from repuestos;
select * from facturas;

