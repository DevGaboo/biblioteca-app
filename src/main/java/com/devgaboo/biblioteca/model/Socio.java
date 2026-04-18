package com.devgaboo.biblioteca.model;

import java.time.LocalDate;
import java.util.Objects;



public class Socio {

    private Integer id;
    private String nombre;
    private String email;
    private LocalDate fechaAlta;

    public Socio() {
    }

    public Socio(String nombre, String email) {
        this.nombre = nombre;
        this.email = email;
    }

    public Socio(Integer id, String nombre, String email, LocalDate fechaAlta) {
        this.id = id;
        this.nombre = nombre;
        this.email = email;
        this.fechaAlta = fechaAlta;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public LocalDate getFechaAlta() {
        return fechaAlta;
    }

    public void setFechaAlta(LocalDate fechaAlta) {
        this.fechaAlta = fechaAlta;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Socio socio)) return false;
        return Objects.equals(id, socio.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return String.format("Socio{id=%d, nombre='%s', email='%s', fechaAlta=%s}",
                id, nombre, email, fechaAlta);
    }
}
