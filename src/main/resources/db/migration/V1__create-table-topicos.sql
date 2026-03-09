CREATE TABLE topicos (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    id_usuario VARCHAR(100),
    titulo_topico VARCHAR(255),
    mensaje TEXT,
    fecha_registro DATETIME,
    autor VARCHAR(150),
    descripcion TEXT
);