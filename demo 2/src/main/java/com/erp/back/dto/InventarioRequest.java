package com.erp.back.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public record InventarioRequest(
    @NotNull Long articuloId,
    @NotNull Long sucursalId,
    @Min(0) int stock,
    @Min(0) int stockMinimo
) {}