package com.erp.back.services;

import com.erp.back.entidad.Entidad;
import com.erp.back.enums.Tipo;
import com.erp.back.repository.EntidadRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class EntidadService extends GenericService<Entidad, UUID> {

    private final EntidadRepository entidadRepo;

    public EntidadService(EntidadRepository entidadRepo) {
        super(entidadRepo);
        this.entidadRepo = entidadRepo;
    }

    public Optional<Entidad> searchByRfc(String rfc)     { return entidadRepo.findByRfc(rfc); }
    public Optional<Entidad> searchByEmail(String email) { return entidadRepo.findByEmail(email); }
    public List<Entidad> searchByTipo(Tipo tipo)         { return entidadRepo.searchByTipo(tipo); }
    public List<Entidad> searchByTelefono(String tel)    { return entidadRepo.findByTelefono(tel); }
}