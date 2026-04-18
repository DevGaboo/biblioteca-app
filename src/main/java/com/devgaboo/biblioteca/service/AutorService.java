package com.devgaboo.biblioteca.service;

import com.devgaboo.biblioteca.exception.BibliotecaException;
import com.devgaboo.biblioteca.model.Autor;
import com.devgaboo.biblioteca.repository.AutorRepository;
import java.util.List;




public class AutorService {

    private final AutorRepository autorRepository;

    public AutorService(AutorRepository autorRepository) {
        this.autorRepository = autorRepository;
    }

    public Autor crear(Autor autor) {
        validar(autor);
        return autorRepository.save(autor);

    }

    public Autor obtener(int id) {
        return autorRepository.findById(id)
                .orElseThrow(() -> new BibliotecaException("Autor con id " + id + " no encontrado"));
    }

    public List<Autor> listar() {
        return autorRepository.findAll();
    }

    public void actualizar(Autor autor) {
        validar(autor);
        obtener(autor.getId());
        autorRepository.update(autor);
    }

    public void eliminar(int id) {
        obtener(id);
        autorRepository.deleteById(id);
    }

    private void validar(Autor autor) {
        if (autor.getNombre() == null || autor.getNombre().isBlank()) {
            throw new IllegalArgumentException("El nombre es obligatorio");
        }
    }
}