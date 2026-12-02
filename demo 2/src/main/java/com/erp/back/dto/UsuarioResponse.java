package com.erp.back.dto;

public record UsuarioResponse(
    Long idUsuario,
    String nombre,
    String apellido,
    String email,
    String rol
) {}
