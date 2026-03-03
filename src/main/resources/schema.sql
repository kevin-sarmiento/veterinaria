CREATE TABLE IF NOT EXISTS mascotas (
                                        id SERIAL PRIMARY KEY,
                                        nombre VARCHAR(100) NOT NULL,
    especie VARCHAR(100) NOT NULL,
    cliente_id BIGINT,
    fecha_registro TIMESTAMP
    );