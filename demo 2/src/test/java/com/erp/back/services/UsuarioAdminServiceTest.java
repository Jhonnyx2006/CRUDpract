package com.erp.back.services;

import com.erp.back.dto.UsuarioRequest;
import com.erp.back.entidad.Usuario;
import com.erp.back.exception.DuplicateEmailException;
import com.erp.back.repository.UsuarioRepository;
import org.junit.jupiter.api.Test;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class UsuarioAdminServiceTest {

    private final UsuarioRepository usuarioRepository = mock(UsuarioRepository.class);
    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder(4);
    private final UsuarioAdminService service = new UsuarioAdminService(
        usuarioRepository,
        passwordEncoder
    );

    @Test
    void createsUserWithEncodedPasswordAndWithoutReturningPassword() {
        when(usuarioRepository.findByEmailIgnoreCase("nuevo@miempresa.com"))
            .thenReturn(Optional.empty());
        when(usuarioRepository.save(any(Usuario.class))).thenAnswer(invocation -> {
            Usuario usuario = invocation.getArgument(0);
            usuario.setId(3L);
            return usuario;
        });

        var response = service.create(request("Nuevo123!", "VENDEDOR"));
        var savedUser = org.mockito.ArgumentCaptor.forClass(Usuario.class);
        verify(usuarioRepository).save(savedUser.capture());

        assertEquals(3L, response.idUsuario());
        assertEquals("nuevo@miempresa.com", response.email());
        assertEquals("VENDEDOR", response.rol());
        assertEquals(5, response.getClass().getRecordComponents().length);
        assertTrue(passwordEncoder.matches("Nuevo123!", savedUser.getValue().getPassword()));
        assertFalse(savedUser.getValue().getPassword().equals("Nuevo123!"));
    }

    @Test
    void rejectsDuplicateEmail() {
        Usuario existing = new Usuario();
        existing.setId(1L);
        when(usuarioRepository.findByEmailIgnoreCase("nuevo@miempresa.com"))
            .thenReturn(Optional.of(existing));

        assertThrows(DuplicateEmailException.class, () -> service.create(request("password", "ADMIN")));
    }

    @Test
    void keepsCurrentPasswordWhenUpdatePasswordIsBlank() {
        Usuario existing = new Usuario();
        existing.setId(1L);
        existing.setEmail("actual@miempresa.com");
        existing.setPassword(passwordEncoder.encode("Old123!"));
        when(usuarioRepository.findById(1L)).thenReturn(Optional.of(existing));
        when(usuarioRepository.findByEmailIgnoreCase("actual@miempresa.com"))
            .thenReturn(Optional.of(existing));
        when(usuarioRepository.save(any(Usuario.class))).thenAnswer(invocation -> invocation.getArgument(0));

        service.update(1L, new UsuarioRequest(
            "Actualizado", "Apellido", "actual@miempresa.com", "", "ADMIN"
        ));

        assertTrue(passwordEncoder.matches("Old123!", existing.getPassword()));
    }

    private UsuarioRequest request(String password, String rol) {
        return new UsuarioRequest(
            "Nuevo", "Usuario", "nuevo@miempresa.com", password, rol
        );
    }
}
