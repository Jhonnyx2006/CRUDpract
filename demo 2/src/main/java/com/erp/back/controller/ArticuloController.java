package com.erp.back.controller;

import com.erp.back.dto.*;
import com.erp.back.services.ArticuloCrudService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;

@RestController
@RequestMapping("/api/articulos")
public class ArticuloController {

    private final ArticuloCrudService service;
    public ArticuloController(ArticuloCrudService s) { this.service = s; }

    @GetMapping
    public PageResponse<ArticuloResponse> list(Pageable pageable) {
        return PageResponse.from(service.findAll(pageable));
    }

    @GetMapping("/{id}")
    public ArticuloResponse get(@PathVariable Long id) {
        return service.findById(id);
    }

    @PostMapping
    public ResponseEntity<ArticuloResponse> create(@Valid @RequestBody ArticuloRequest req) {
        var created = service.create(req);
        return ResponseEntity.created(URI.create("/api/articulos/" + created.id())).body(created);
    }

    @PutMapping("/{id}")
    public ArticuloResponse update(@PathVariable Long id, @Valid @RequestBody ArticuloRequest req) {
        return service.update(id, req);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}