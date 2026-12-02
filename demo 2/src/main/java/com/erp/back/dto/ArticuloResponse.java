package com.erp.back.dto;

import java.math.BigDecimal;

public record ArticuloResponse(
    Long id, Long seccionId, String seccionNombre,
    String nombre, String descripcion, BigDecimal precio,
    String sku, String marca, String modelo, boolean activo
) {}
