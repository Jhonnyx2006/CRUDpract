package com.erp.back.controller;

import com.erp.back.entidad.Entidad;
import com.erp.back.enums.Tipo;
import com.erp.back.services.EntidadService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/entidades")
public class EntidadController extends GenericController<Entidad, UUID> {

    private final EntidadService entidadService;

    public EntidadController(EntidadService service) {
        super(service);
        this.entidadService = service;
    }

    @GetMapping("/rfc/{rfc}")
    public ResponseEntity<Entidad> byRfc(@PathVariable String rfc) {
        return entidadService.searchByRfc(rfc).map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/email/{email}")
    public ResponseEntity<Entidad> byEmail(@PathVariable String email) {
        return entidadService.searchByEmail(email).map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/tipo/{tipo}")
    public List<Entidad> byTipo(@PathVariable Tipo tipo) {
        return entidadService.searchByTipo(tipo);
    }

    @GetMapping("/telefono/{tel}")
    public List<Entidad> byTel(@PathVariable String tel) {
        return entidadService.searchByTelefono(tel);
    }
}