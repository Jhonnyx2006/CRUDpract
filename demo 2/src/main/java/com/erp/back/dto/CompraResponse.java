package com.erp.back.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public record CompraResponse(
    Long id, UUID proveedorId, String proveedorNombre,
    LocalDateTime fecha, BigDecimal total, String estado,
    List<DetalleCompraResponse> detalles
) {}