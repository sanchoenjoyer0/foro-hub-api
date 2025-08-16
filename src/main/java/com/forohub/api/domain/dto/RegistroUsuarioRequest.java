package com.forohub.api.domain.dto;

import jakarta.validation.constraints.NotBlank;

public record RegistroUsuarioRequest(@NotBlank String nombre,
                                     @NotBlank String correoElectronico,
                                     @NotBlank String contrasena) {
}
