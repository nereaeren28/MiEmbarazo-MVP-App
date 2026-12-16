PRAGMA foreign_keys = ON;

CREATE TABLE IF NOT EXISTS usuaria (
    id INTEGER PRIMARY KEY,
    nombre TEXT NOT NULL,
    email TEXT NOT NULL,
    semanas_gestacion INTEGER NOT NULL
);

CREATE TABLE IF NOT EXISTS especialista (
    id INTEGER PRIMARY KEY,
    nombre TEXT NOT NULL,
    especialidad TEXT NOT NULL,
    telefono TEXT
);

CREATE TABLE IF NOT EXISTS cita_medica (
    id INTEGER PRIMARY KEY,
    fecha TEXT NOT NULL,
    hora TEXT NOT NULL,
    motivo TEXT,
    id_usuaria INTEGER NOT NULL,
    id_especialista INTEGER NOT NULL,
    FOREIGN KEY (id_usuaria) REFERENCES usuaria(id),
    FOREIGN KEY (id_especialista) REFERENCES especialista(id)
);

CREATE TABLE IF NOT EXISTS registro_diario (
    id INTEGER PRIMARY KEY,
    fecha TEXT NOT NULL,
    estado_animo INTEGER NOT NULL,
    sintomas TEXT,
    id_usuaria INTEGER NOT NULL,
    FOREIGN KEY (id_usuaria) REFERENCES usuaria(id)
);

INSERT OR IGNORE INTO usuaria (id, nombre, email, semanas_gestacion)
VALUES (1, 'Nerea', 'nerea@ejemplo.com', 15);

INSERT OR IGNORE INTO especialista (id, nombre, especialidad, telefono)
VALUES (1, 'Dra. Elena Gómez', 'Ginecología y Obstetricia', '600123456');

INSERT OR IGNORE INTO cita_medica (id, fecha, hora, motivo, id_usuaria, id_especialista)
VALUES (1, '2026-12-10', '10:30', 'Revisión semana 18', 1, 1);