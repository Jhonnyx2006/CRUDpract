package com.erp.back.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.erp.back.entidad.Cliente;

public interface ClienteRepository    extends JpaRepository<Cliente, UUID> {}
