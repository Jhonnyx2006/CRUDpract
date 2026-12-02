package com.erp.back.dto;

public record InventarioResponse(
    Long id, Long articuloId, String articuloNombre, String sku,
    Long sucursalId, String sucursalNombre, int stock, int stockMinimo
) {}