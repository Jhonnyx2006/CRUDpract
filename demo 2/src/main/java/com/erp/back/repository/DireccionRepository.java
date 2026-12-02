package com.erp.back.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.erp.back.entidad.Direccion;

public interface DireccionRepository  extends JpaRepository<Direccion, Long> {}