package com.erp.back.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.erp.back.entidad.Factura;

public interface FacturaRepository    extends JpaRepository<Factura, Long> {}