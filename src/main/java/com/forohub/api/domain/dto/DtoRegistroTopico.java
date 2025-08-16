package com.forohub.api.domain.dto;

import com.forohub.api.domain.topico.EstadoTopico;


import java.time.LocalDateTime;

public record DtoRegistroTopico( Long id,
                                 String titulo,
                                 String mensaje,
                                 String autor,
                                 String curso,
                                 EstadoTopico status,
                                 LocalDateTime fechaCreacion) {
}
