package com.devgaboo.biblioteca.model;

import java.time.LocalDate;
import java.util.Objects;


// Entidad de dominio: Prestamo de un libro a un socio.
// Si fechaDevolucion es null, el prestamo esta activo.

public class Prestamo {

    private Integer id;
    private Integer libroId;
    private Integer socioId;
    private LocalDate fechaPrestamo;
    private LocalDate fechaDevolucion;

    public Prestamo() {
    }

    public Prestamo(Integer libroId, Integer socioId) {
        this.libroId = libroId;
        this.socioId = socioId;
    }

    public Prestamo(Integer id, Integer libroId, Integer socioId,
                    LocalDate fechaPrestamo, LocalDate fechaDevolucion) {
        this.id = id;
        this.libroId = libroId;
        this.socioId = socioId;
        this.fechaPrestamo = fechaPrestamo;
        this.fechaDevolucion = fechaDevolucion;
    }



    public boolean estaActivo() {
        return fechaDevolucion == null;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getLibroId() {
        return libroId;
    }

    public void setLibroId(Integer libroId) {
        this.libroId = libroId;
    }

    public Integer getSocioId() {
        return socioId;
    }

    public void setSocioId(Integer socioId) {
        this.socioId = socioId;
    }

    public LocalDate getFechaPrestamo() {
        return fechaPrestamo;
    }

    public void setFechaPrestamo(LocalDate fechaPrestamo) {
        this.fechaPrestamo = fechaPrestamo;
    }

    public LocalDate getFechaDevolucion() {
        return fechaDevolucion;
    }

    public void setFechaDevolucion(LocalDate fechaDevolucion) {
        this.fechaDevolucion = fechaDevolucion;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Prestamo prestamo)) return false;
        return Objects.equals(id, prestamo.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }




    //
    @Override
    public String toString() {
        return String.format("Prestamo{id=%d, libroId=%d, socioId=%d, fechaPrestamo=%s, fechaDevolucion=%s}",
                id, libroId, socioId, fechaPrestamo, fechaDevolucion);
    }
}
