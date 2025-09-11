Drop database if exists DBProyectoSpringBoot;
create database DBProyectoSpringBoot;
use DBProyectoSpringBoot;
create table users(
	id int auto_increment not null,
    first_name varchar(15) not null unique,
    last_name varchar(200) not null unique,
    email varchar(150) not null unique,
    primary key PK_id(id)
);
select * from users;