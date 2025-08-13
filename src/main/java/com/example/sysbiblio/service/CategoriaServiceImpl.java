package com.example.sysbiblio.service;

import com.example.sysbiblio.entity.Categoria;
import com.example.sysbiblio.repository.CategoriaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CategoriaServiceImpl implements CategoriaService {

    private final CategoriaRepository repository;
    public CategoriaServiceImpl(CategoriaRepository repository) {
        this.repository = repository;
    }
    @Override
    public Categoria create(Categoria categoria) {
        return repository.save(categoria);
    }

    @Override
    public Categoria update(Long id, Categoria categoria) {
        return repository.findById(id)
                .map(categoriaExistente -> {
                    categoriaExistente.setNombre(categoria.getNombre());
                    categoriaExistente.setEstado(categoria.getEstado());
                    return repository.save(categoriaExistente);
                }).orElseThrow(() -> new RuntimeException("Categoria no encontrado"));
    }

    @Override
    public void delete(Long id) {
        repository.deleteById(id);
    }

    @Override
    public Optional<Categoria> getCategoria(Long id) {
        return repository.findById(id);
    }

    @Override
    public Categoria findByNombre(String nombre) {
        return null;
    }

    @Override
    public List<Categoria> findAll() {
        return repository.findAll();
    }
}
