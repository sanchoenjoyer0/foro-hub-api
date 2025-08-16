package com.forohub.api.domain.dto;

import com.forohub.api.domain.topico.EstadoTopico;
import jakarta.validation.constraints.NotBlank;

public record DtosRegistroTopico(@NotBlank String titulo,
                                 @NotBlank String mensaje,
                                 @NotBlank String autor,
                                 @NotBlank String curso,
                                 EstadoTopico status) {
}
