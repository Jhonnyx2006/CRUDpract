package com.erp.back.services;

import com.erp.back.dto.LoginRequest;
import com.erp.back.dto.LoginResponse;
import com.erp.back.entidad.Usuario;
import com.erp.back.repository.UsuarioRepository;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Locale;

@Service
public class AuthService {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public AuthService(
        UsuarioRepository usuarioRepository,
        PasswordEncoder passwordEncoder,
        JwtService jwtService
    ) {
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    public LoginResponse login(LoginRequest request) {
        Usuario usuario = usuarioRepository.findByEmailIgnoreCase(request.email().trim())
            .orElseThrow(AuthService::invalidCredentials);

        String storedPassword = usuario.getPassword();
        boolean passwordMatches;
        try {
            passwordMatches = storedPassword != null
                && passwordEncoder.matches(request.password(), storedPassword);
        } catch (IllegalArgumentException exception) {
            passwordMatches = false;
        }

        String rol = usuario.getRol() == null
            ? ""
            : usuario.getRol().trim().toUpperCase(Locale.ROOT);

        if (!passwordMatches || !(rol.equals("ADMIN") || rol.equals("VENDEDOR"))) {
            throw invalidCredentials();
        }

        var authenticatedUser = new LoginResponse.AuthenticatedUser(
            usuario.getId(),
            usuario.getNombre(),
            usuario.getApellido(),
            usuario.getEmail(),
            rol
        );
        return new LoginResponse(jwtService.createToken(usuario, rol), authenticatedUser);
    }

    private static BadCredentialsException invalidCredentials() {
        return new BadCredentialsException("Correo o contraseña incorrectos");
    }
}
