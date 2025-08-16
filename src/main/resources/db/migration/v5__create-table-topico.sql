CREATE TABLE topico (
  id BIGSERIAL PRIMARY KEY,
   titulo VARCHAR(255) NOT NULL,
   mensaje TEXT NOT NULL,
   fecha_creacion TIMESTAMP NOT NULL DEFAULT now(),
   status topico_status NOT NULL,
   autor_id BIGINT NOT NULL,
   curso_id BIGINT,
   CONSTRAINT fk_topico_curso FOREIGN KEY (curso_id) REFERENCES curso(id),
   CONSTRAINT fk_topico_autor FOREIGN KEY (autor_id) REFERENCES usuario(id)
);