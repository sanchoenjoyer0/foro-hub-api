package com.forohub.api.domain.dto;

import com.forohub.api.domain.topico.EstadoTopico;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record DatosActualizarTopico( @NotBlank String titulo,
                                     @NotBlank String mensaje,
                                     @NotNull EstadoTopico status) {

}
