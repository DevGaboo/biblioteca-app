package com.devgaboo.biblioteca.service;

import com.devgaboo.biblioteca.exception.BibliotecaException;
import com.devgaboo.biblioteca.model.Socio;
import com.devgaboo.biblioteca.repository.SocioRepository;

import java.util.List;

public class SocioService {

    private final SocioRepository socioRepository;

    public SocioService(SocioRepository socioRepository) {
        this.socioRepository = socioRepository;
    }

    public Socio crear(Socio socio) {
        validar(socio);
        return socioRepository.save(socio);
    }

    public Socio obtener(int id) {
        return socioRepository.findById(id)
                .orElseThrow(() -> new BibliotecaException("Socio con id " + id + " no encontrado"));
    }

    public List<Socio> listar() {
        return socioRepository.findAll();
    }

    public void actualizar(Socio socio) {
        validar(socio);
        obtener(socio.getId());
        socioRepository.update(socio);
    }

    public void eliminar(int id) {
        obtener(id);
        socioRepository.deleteById(id);
    }

    private void validar(Socio socio) {
        if (socio.getNombre() == null || socio.getNombre().isBlank()) {
            throw new IllegalArgumentException("El nombre es obligatorio");
        }
        if (socio.getEmail() == null || !socio.getEmail().contains("@")) {
            throw new IllegalArgumentException("Email invalido");
        }
    }
}