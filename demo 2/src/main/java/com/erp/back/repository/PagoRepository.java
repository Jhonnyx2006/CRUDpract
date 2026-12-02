package com.erp.back.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.erp.back.entidad.Pago;

public interface PagoRepository       extends JpaRepository<Pago, Long> {}