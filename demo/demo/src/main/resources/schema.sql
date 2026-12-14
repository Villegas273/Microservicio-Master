CREATE TABLE IF NOT EXISTS receta (
    id bigint auto_increment primary key,
    name varchar(255) not null,
    descripcion varchar(255) not null,
    tiempo varchar(10),
    imagen varchar(30)
);

