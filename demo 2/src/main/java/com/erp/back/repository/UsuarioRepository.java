package com.erp.back.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.erp.back.entidad.Usuario;

public interface UsuarioRepository    extends JpaRepository<Usuario, Long> {}