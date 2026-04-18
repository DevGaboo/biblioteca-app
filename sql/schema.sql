


-- Estas sentencias son para hacer limpieza y evitar posibles errores durante el testeo
DROP TABLE IF EXISTS prestamo CASCADE;
DROP TABLE IF EXISTS libro CASCADE;
DROP TABLE IF EXISTS autor CASCADE;
DROP TABLE IF EXISTS socio CASCADE;


-- Tabla: autor

CREATE TABLE autor (
    id          SERIAL PRIMARY KEY,
    nombre      VARCHAR(100) NOT NULL,
    nacionalidad VARCHAR(50)
);




CREATE TABLE libro (
    id          SERIAL PRIMARY KEY,
    titulo      VARCHAR(200) NOT NULL,
    isbn        VARCHAR(20) UNIQUE NOT NULL,
    anio        INTEGER,
    stock       INTEGER NOT NULL DEFAULT 0 CHECK (stock >= 0),
    autor_id    INTEGER NOT NULL REFERENCES autor(id) ON DELETE RESTRICT
);




CREATE TABLE socio (
    id          SERIAL PRIMARY KEY,
    nombre      VARCHAR(100) NOT NULL,
    email       VARCHAR(100) UNIQUE NOT NULL,
    fecha_alta  DATE NOT NULL DEFAULT CURRENT_DATE
);


-- Si la fecha de devolucion es null es porque el prestamos esta activo
 CREATE TABLE prestamo (
    id                  SERIAL PRIMARY KEY,
    libro_id            INTEGER NOT NULL REFERENCES libro(id) ON DELETE RESTRICT,
    socio_id            INTEGER NOT NULL REFERENCES socio(id) ON DELETE RESTRICT,
    fecha_prestamo      DATE NOT NULL DEFAULT CURRENT_DATE,
    fecha_devolucion    DATE
);

-- Indice para buscar prestamos activos rapido
CREATE INDEX idx_prestamo_activo ON prestamo(fecha_devolucion) WHERE fecha_devolucion IS NULL;







-- Los datos de prueba

INSERT INTO autor (nombre, nacionalidad) VALUES
    ('Gabriel Garcia Marquez', 'Colombiana'),
    ('Jorge Luis Borges', 'Argentina'),
    ('Miguel de Cervantes', 'Espanola'),
    ('Isabel Allende', 'Chilena');



INSERT INTO libro (titulo, isbn, anio, stock, autor_id) VALUES
    ('Cien anos de soledad', '978-0307474728', 1967, 3, 1),
    ('El amor en los tiempos del colera', '978-0307389732', 1985, 2, 1),
    ('Ficciones', '978-0802130303', 1944, 2, 2),
    ('Don Quijote de la Mancha', '978-8491050292', 1605, 5, 3),
    ('La casa de los espiritus', '978-0525433477', 1982, 1, 4);


INSERT INTO socio (nombre, email) VALUES
    ('Ana Lopez', 'ana.lopez@email.com'),
    ('Carlos Ruiz', 'carlos.ruiz@email.com'),
    ('Maria Garcia', 'maria.garcia@email.com');
