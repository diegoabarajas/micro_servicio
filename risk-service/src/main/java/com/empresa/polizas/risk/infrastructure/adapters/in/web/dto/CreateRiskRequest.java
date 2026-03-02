package com.empresa.polizas.risk.infrastructure.adapters.in.web.dto;

import jakarta.validation.constraints.NotBlank;

public record CreateRiskRequest(
        @NotBlank(message = "La descripcion es obligatoria")
        String descripcion
) {
}
