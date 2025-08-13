package com.example.sysbiblio.service;

import com.example.sysbiblio.entity.Categoria;

import java.util.List;
import java.util.Optional;

public interface CategoriaService {
    Categoria create(Categoria categoria);
    Categoria update(Long id, Categoria categoria);
    void delete(Long id);
    Optional<Categoria> getCategoria(Long id);
    Categoria findByNombre(String nombre);
    List<Categoria> findAll();
}
