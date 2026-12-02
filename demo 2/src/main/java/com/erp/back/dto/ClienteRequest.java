package com.erp.back.dto;

import java.math.BigDecimal;
import java.util.UUID;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;

public record ClienteRequest(
    @NotNull UUID entidadId,
    boolean esMostrador,
    @DecimalMin("0.0") BigDecimal creditoMaximo,
    String condicionesPago
) {}