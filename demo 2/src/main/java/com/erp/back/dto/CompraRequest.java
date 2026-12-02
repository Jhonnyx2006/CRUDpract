package com.erp.back.dto;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

public record CompraRequest(
    @NotNull UUID proveedorId,
    String estado,
    @NotNull @DecimalMin("0.0") BigDecimal total,
    @NotEmpty List<DetalleCompraRequest> detalles
) {}