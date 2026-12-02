package com.erp.back.dto;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

public record VentaRequest(
    @NotNull UUID clienteId,
    @NotBlank String metodoPago,
    String estado,
    String tipoVenta,
    @NotNull @DecimalMin("0.0") BigDecimal total,
    @NotEmpty List<DetalleVentaRequest> detalles
) {}