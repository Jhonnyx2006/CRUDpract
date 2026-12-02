package com.erp.back.dto;

public record LoginResponse(String token, AuthenticatedUser usuario) {
    public record AuthenticatedUser(
        Long idUsuario,
        String nombre,
        String apellido,
        String email,
        String rol
    ) {}
}
