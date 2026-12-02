package com.erp.back.dto;

import java.math.BigDecimal;
import java.util.UUID;

public record ClienteResponse(
    UUID id, String nombre, String rfc, String email, String telefono,
    boolean esMostrador, BigDecimal creditoMaximo, String condicionesPago
) {}

