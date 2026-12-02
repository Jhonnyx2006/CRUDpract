package com.erp.back.repository;



import org.springframework.data.jpa.repository.NativeQuery;

import com.erp.back.entidad.Empresa;



import com.erp.back.entidad.*;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.UUID;


 
public interface EmpresaRepository    extends JpaRepository<Empresa, UUID> {}