package com.erp.back.repository;

import java.util.UUID;

import org.hibernate.mapping.Collection;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.NativeQuery;

// import com.erp.back.entidad.Provedore;
import com.erp.back.entidad.Proveedor;

public interface ProveedorRepository  extends JpaRepository<Proveedor, UUID> {}