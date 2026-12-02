package com.erp.back.dto;

import java.math.BigDecimal;

public record DetalleCompraResponse(
    Long id, Long articuloId, String articuloNombre,
    int cantidad, BigDecimal precioUnitario, BigDecimal subtotal
) {}
