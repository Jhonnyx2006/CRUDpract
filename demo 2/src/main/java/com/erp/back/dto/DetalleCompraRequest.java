package com.erp.back.dto;

import java.math.BigDecimal;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public record DetalleCompraRequest(
    @NotNull Long articuloId,
    @Min(1) int cantidad,
    @NotNull @DecimalMin("0.0") BigDecimal precioUnitario
) {}