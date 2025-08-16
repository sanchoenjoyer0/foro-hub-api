package com.forohub.api.domain.dto;

import jakarta.validation.constraints.NotBlank;

public record LoginRequest(@NotBlank String correoElectronico,
                           @NotBlank String contrasena) {
}
