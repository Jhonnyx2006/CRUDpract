package com.erp.back.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public record VentaResponse(
    Long id, UUID clienteId, String clienteNombre,
    LocalDateTime fecha, BigDecimal total,
    String metodoPago, String estado, String tipoVenta,
    List<DetalleVentaResponse> detalles
) {}