package com.erp.back.controller;

import com.erp.back.dto.UsuarioRequest;
import com.erp.back.dto.UsuarioResponse;
import com.erp.back.services.UsuarioAdminService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/usuarios")
public class UsuarioController {

    private final UsuarioAdminService usuarioAdminService;

    public UsuarioController(UsuarioAdminService usuarioAdminService) {
        this.usuarioAdminService = usuarioAdminService;
    }

    @GetMapping
    public List<UsuarioResponse> list() {
        return usuarioAdminService.findAll();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public UsuarioResponse create(@Valid @RequestBody UsuarioRequest request) {
        return usuarioAdminService.create(request);
    }

    @PutMapping("/{id}")
    public UsuarioResponse update(
        @PathVariable Long id,
        @Valid @RequestBody UsuarioRequest request
    ) {
        return usuarioAdminService.update(id, request);
    }
}
