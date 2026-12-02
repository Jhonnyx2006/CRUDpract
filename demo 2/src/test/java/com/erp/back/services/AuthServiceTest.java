package com.erp.back.services;

import com.erp.back.dto.LoginRequest;
import com.erp.back.entidad.Usuario;
import com.erp.back.repository.UsuarioRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class AuthServiceTest {

    private final UsuarioRepository usuarioRepository = mock(UsuarioRepository.class);
    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder(4);
    private final AuthService authService = new AuthService(
        usuarioRepository,
        passwordEncoder,
        new JwtService("test-jwt-signing-key-with-at-least-32-bytes")
    );

    private Usuario admin;
    private Usuario vendedor;

    @BeforeEach
    void setUp() {
        admin = usuario(1L, "admin@miempresa.com", "ADMIN");
        vendedor = usuario(2L, "vendedor@miempresa.com", "VENDEDOR");
    }

    @Test
    void logsInAdminAndVendedorUsingTheirStoredRoles() {
        when(usuarioRepository.findByEmailIgnoreCase("admin@miempresa.com"))
            .thenReturn(Optional.of(admin));
        when(usuarioRepository.findByEmailIgnoreCase("vendedor@miempresa.com"))
            .thenReturn(Optional.of(vendedor));

        var adminResponse = authService.login(
            new LoginRequest("admin@miempresa.com", "password-admin")
        );
        var vendedorResponse = authService.login(
            new LoginRequest("vendedor@miempresa.com", "password-vendedor")
        );

        assertEquals("ADMIN", adminResponse.usuario().rol());
        assertEquals("VENDEDOR", vendedorResponse.usuario().rol());
        assertFalse(adminResponse.token().isBlank());
        assertFalse(vendedorResponse.token().isBlank());
    }

    @Test
    void rejectsIncorrectPassword() {
        when(usuarioRepository.findByEmailIgnoreCase("admin@miempresa.com"))
            .thenReturn(Optional.of(admin));

        assertThrows(
            BadCredentialsException.class,
            () -> authService.login(new LoginRequest("admin@miempresa.com", "incorrect"))
        );
    }

    @Test
    void rejectsMalformedStoredPasswordHash() {
        admin.setPassword("$2a$10$not-a-valid-bcrypt-hash");
        when(usuarioRepository.findByEmailIgnoreCase("admin@miempresa.com"))
            .thenReturn(Optional.of(admin));

        assertThrows(
            BadCredentialsException.class,
            () -> authService.login(new LoginRequest("admin@miempresa.com", "password-admin"))
        );
    }

    private Usuario usuario(Long id, String email, String rol) {
        Usuario usuario = new Usuario();
        usuario.setId(id);
        usuario.setNombre("Test");
        usuario.setApellido("User");
        usuario.setEmail(email);
        usuario.setPassword(passwordEncoder.encode(
            rol.equals("ADMIN") ? "password-admin" : "password-vendedor"
        ));
        usuario.setRol(rol);
        return usuario;
    }
}
