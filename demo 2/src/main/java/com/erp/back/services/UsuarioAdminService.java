package com.erp.back.services;

import com.erp.back.dto.UsuarioRequest;
import com.erp.back.dto.UsuarioResponse;
import com.erp.back.entidad.Usuario;
import com.erp.back.exception.DuplicateEmailException;
import com.erp.back.repository.UsuarioRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Locale;
import java.util.NoSuchElementException;

@Service
@Transactional(readOnly = true)
public class UsuarioAdminService {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    public UsuarioAdminService(
        UsuarioRepository usuarioRepository,
        PasswordEncoder passwordEncoder
    ) {
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public List<UsuarioResponse> findAll() {
        return usuarioRepository.findAll().stream()
            .map(UsuarioAdminService::toResponse)
            .toList();
    }

    @Transactional
    public UsuarioResponse create(UsuarioRequest request) {
        String password = request.password();
        if (password == null || password.isBlank()) {
            throw new IllegalArgumentException("La contraseña es obligatoria al crear un usuario");
        }

        Usuario usuario = new Usuario();
        apply(usuario, request);
        usuario.setPassword(passwordEncoder.encode(password));
        return toResponse(usuarioRepository.save(usuario));
    }

    @Transactional
    public UsuarioResponse update(Long id, UsuarioRequest request) {
        Usuario usuario = usuarioRepository.findById(id)
            .orElseThrow(() -> new NoSuchElementException("Usuario " + id));
        apply(usuario, request);

        if (request.password() != null && !request.password().isBlank()) {
            usuario.setPassword(passwordEncoder.encode(request.password()));
        }

        return toResponse(usuarioRepository.save(usuario));
    }

    private void apply(Usuario usuario, UsuarioRequest request) {
        String email = request.email().trim().toLowerCase(Locale.ROOT);
        usuarioRepository.findByEmailIgnoreCase(email)
            .filter(existing -> !existing.getId().equals(usuario.getId()))
            .ifPresent(existing -> {
                throw new DuplicateEmailException("Ya existe un usuario con ese correo");
            });

        usuario.setNombre(request.nombre().trim());
        usuario.setApellido(request.apellido().trim());
        usuario.setEmail(email);
        usuario.setRol(request.rol());
    }

    private static UsuarioResponse toResponse(Usuario usuario) {
        return new UsuarioResponse(
            usuario.getId(),
            usuario.getNombre(),
            usuario.getApellido(),
            usuario.getEmail(),
            usuario.getRol()
        );
    }
}
