# Biblioteca App

Esto es un sistema de gestion de biblioteca desarrollado en Java con PostgreSQL como proyecto academico personal durante el 2do año del ciclo DAM (Desarrollo de Aplicaciones Multiplataforma). Tiene como finalidad asentar la arquitectura de separación de capas separando responsabilidades. 
   

## Tecnologias
- Java 17
- Maven
- PostgreSQL
- JDBC

## Como ejecutarlo

1. Tener PostgreSQL instalado
2. Crear una base de datos llamada `biblioteca`
3. Ejecutar el archivo `sql/schema.sql` para crear las tablas y cargar datos de prueba
4. Copiar el archivo `src/main/resources/config.properties.example` y renombrarlo a `config.properties`. Poner ahi las credenciales de tu PostgreSQL
5. Abrir el proyecto en IntelliJ y ejecutar `App.java`

## Funcionalidades
- CRUD de libros, autores y socios
- Registro de prestamos y devoluciones
- Listado de prestamos activos

## Autor
Gabo - @DevGaboo

 
