package com.devgaboo.biblioteca.service;

import com.devgaboo.biblioteca.exception.BibliotecaException;
import com.devgaboo.biblioteca.model.Libro;
import com.devgaboo.biblioteca.repository.LibroRepository;

import java.util.List;

public class LibroService {

    private final LibroRepository libroRepository;

    public LibroService(LibroRepository libroRepository) {
        this.libroRepository = libroRepository;
    }

    public Libro crear(Libro libro) {
        validar(libro);
        return libroRepository.save(libro);
    }

    public Libro obtener(int id) {
        return libroRepository.findById(id)
                .orElseThrow(() -> new BibliotecaException("Libro con id " + id + " no encontrado"));
    }

    public List<Libro> listar() {
        return libroRepository.findAll();
    }

    public void actualizar(Libro libro) {
        validar(libro);
        obtener(libro.getId());
        libroRepository.update(libro);
    }

    public void eliminar(int id) {
        obtener(id);
        libroRepository.deleteById(id);
    }


    private void validar(Libro libro) {
        if (libro.getTitulo() == null || libro.getTitulo().isBlank()) {
            throw new IllegalArgumentException("El titulo es obligatorio");
        }
        if (libro.getIsbn() == null || libro.getIsbn().isBlank()) {
            throw new IllegalArgumentException("El ISBN es obligatorio");
        }
        if (libro.getStock() == null || libro.getStock() < 0) {
            throw new IllegalArgumentException("El stock no puede ser negativo");
        }
        if (libro.getAutorId() == null) {
            throw new IllegalArgumentException("El autor es obligatorio");
        }
    }
}