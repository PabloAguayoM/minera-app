CREATE TABLE IF NOT EXISTS minas (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    nombre VARCHAR(100) NOT NULL,
    ubicacion VARCHAR(200),
    tipo_recurso VARCHAR(50),
    fecha_apertura DATE,
    estado VARCHAR(20) DEFAULT 'ACTIVA',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS empleados (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    nombre VARCHAR(100) NOT NULL,
    cedula VARCHAR(20) UNIQUE NOT NULL,
    cargo VARCHAR(50),
    mina_id INT,
    salario DECIMAL(10,2),
    fecha_contratacion DATE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (mina_id) REFERENCES minas(id) ON DELETE SET NULL
);

CREATE TABLE IF NOT EXISTS equipos (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    nombre VARCHAR(100) NOT NULL,
    tipo VARCHAR(50),
    mina_id INT,
    estado VARCHAR(20) DEFAULT 'OPERATIVO',
    fecha_adquisicion DATE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (mina_id) REFERENCES minas(id) ON DELETE SET NULL
);

CREATE TABLE IF NOT EXISTS produccion (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    mina_id INT,
    fecha DATE,
    mineral_producido DECIMAL(10,2),
    toneladas_movidas DECIMAL(10,2),
    valor_produccion DECIMAL(10,2),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (mina_id) REFERENCES minas(id) ON DELETE SET NULL
);

INSERT INTO minas (nombre, ubicacion, tipo_recurso, fecha_apertura)
SELECT 'Mina El Dorado', 'Antioquia, Colombia', 'Oro', '2020-01-15'
WHERE NOT EXISTS (SELECT 1 FROM minas WHERE nombre = 'Mina El Dorado');

INSERT INTO minas (nombre, ubicacion, tipo_recurso, fecha_apertura)
SELECT 'Mina San Jose', 'Caldas, Colombia', 'Plata', '2019-03-22'
WHERE NOT EXISTS (SELECT 1 FROM minas WHERE nombre = 'Mina San Jose');

INSERT INTO minas (nombre, ubicacion, tipo_recurso, fecha_apertura)
SELECT 'Mina La Esperanza', 'Boyaca, Colombia', 'Cobre', '2021-07-10'
WHERE NOT EXISTS (SELECT 1 FROM minas WHERE nombre = 'Mina La Esperanza');

INSERT INTO empleados (nombre, cedula, cargo, mina_id, salario, fecha_contratacion)
SELECT 'Juan Perez', '12345678', 'Operador', 1, 2500000, '2023-01-15'
WHERE NOT EXISTS (SELECT 1 FROM empleados WHERE cedula = '12345678');

INSERT INTO empleados (nombre, cedula, cargo, mina_id, salario, fecha_contratacion)
SELECT 'Maria Gomez', '87654321', 'Supervisor', 1, 4500000, '2022-06-10'
WHERE NOT EXISTS (SELECT 1 FROM empleados WHERE cedula = '87654321');

INSERT INTO empleados (nombre, cedula, cargo, mina_id, salario, fecha_contratacion)
SELECT 'Carlos Lopez', '11223344', 'Tecnico', 2, 3200000, '2023-03-20'
WHERE NOT EXISTS (SELECT 1 FROM empleados WHERE cedula = '11223344');

INSERT INTO equipos (nombre, tipo, mina_id, estado, fecha_adquisicion)
SELECT 'Camion CAT 793', 'Camion', 1, 'OPERATIVO', '2022-05-15'
WHERE NOT EXISTS (SELECT 1 FROM equipos WHERE nombre = 'Camion CAT 793');

INSERT INTO equipos (nombre, tipo, mina_id, estado, fecha_adquisicion)
SELECT 'Perforadora Sandvik', 'Perforadora', 1, 'MANTENIMIENTO', '2023-01-10'
WHERE NOT EXISTS (SELECT 1 FROM equipos WHERE nombre = 'Perforadora Sandvik');

INSERT INTO equipos (nombre, tipo, mina_id, estado, fecha_adquisicion)
SELECT 'Excavadora Komatsu', 'Excavadora', 2, 'OPERATIVO', '2022-11-20'
WHERE NOT EXISTS (SELECT 1 FROM equipos WHERE nombre = 'Excavadora Komatsu');
