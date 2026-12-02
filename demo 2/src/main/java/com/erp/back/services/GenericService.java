package com.erp.back.services;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public abstract class GenericService<T, ID> {

    protected final JpaRepository<T, ID> repo;

    protected GenericService(JpaRepository<T, ID> repo) {
        this.repo = repo;
    }

    public List<T> findAll()               { return repo.findAll(); }
    public Optional<T> findById(ID id)     { return repo.findById(id); }
    public T save(T entity)                { return repo.save(entity); }
    public void deleteById(ID id)          { repo.deleteById(id); }
    public boolean existsById(ID id)       { return repo.existsById(id); }
}