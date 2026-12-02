package com.erp.back.dto;

import java.util.UUID;

public record ProveedorResponse(
    UUID id, String nombre, String rfc, String email, String telefono,
    String contacto, String condicionesPago
) {}