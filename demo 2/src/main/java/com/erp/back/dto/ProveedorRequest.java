package com.erp.back.dto;

import java.util.UUID;

import jakarta.validation.constraints.NotNull;

public record ProveedorRequest(
    @NotNull UUID entidadId,
    String contacto,
    String condicionesPago
) {}