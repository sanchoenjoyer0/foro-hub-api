CREATE TABLE respuesta (
   id BIGSERIAL PRIMARY KEY,
    mensaje TEXT NOT NULL,
    topico_id BIGINT NOT NULL,
    fecha_creacion TIMESTAMP NOT NULL DEFAULT now(),
    autor_id BIGINT NOT NULL,
    solucion BOOLEAN DEFAULT false,
    CONSTRAINT fk_respuesta_topico FOREIGN KEY (topico_id) REFERENCES topico(id),
    CONSTRAINT fk_respuesta_autor FOREIGN KEY (autor_id) REFERENCES usuario(id)
);