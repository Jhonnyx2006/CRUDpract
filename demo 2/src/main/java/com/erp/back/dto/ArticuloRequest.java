package com.erp.back.dto;

import java.math.BigDecimal;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record ArticuloRequest(
    @NotNull Long seccionId,
    @NotBlank @Size(max = 150) String nombre,
    String descripcion,
    @NotNull @DecimalMin("0.0") BigDecimal precio,
    @Size(max = 50) String sku,
    @Size(max = 100) String marca,
    @Size(max = 100) String modelo,
    boolean activo
) {}


