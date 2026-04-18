package com.devgaboo.biblioteca.model;

import java.util.Objects;


//Esta es la entidad de dominio Libro, es la entidad principal
 // se hace uso de un autor_id en lugar de un objeto Autor completo para simplificar y sencillez

public class Libro {

    //Integer en vez de int para evitar null
    private Integer id;
    private String titulo;
    private String isbn;
    private Integer anio;
    private Integer stock;
    private Integer autorId;




    public Libro() {
    }

    public Libro(String titulo, String isbn, Integer anio, Integer stock, Integer autorId) {
        this.titulo = titulo;
        this.isbn = isbn;
        this.anio = anio;
        this.stock = stock;
        this.autorId = autorId;
    }

    public Libro(Integer id, String titulo, String isbn, Integer anio, Integer stock, Integer autorId) {
        this.id = id;
        this.titulo = titulo;
        this.isbn = isbn;
        this.anio = anio;
        this.stock = stock;
        this.autorId = autorId;
    }



    //Setters and getters
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public Integer getAnio() {
        return anio;
    }

    public void setAnio(Integer anio) {
        this.anio = anio;
    }

    public Integer getStock() {
        return stock;
    }

    public void setStock(Integer stock) {
        this.stock = stock;
    }

    public Integer getAutorId() {
        return autorId;
    }

    public void setAutorId(Integer autorId) {
        this.autorId = autorId;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Libro libro)) return false;
        return Objects.equals(id, libro.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }




     // debugeoooooooooooooo
    public String toString() {
        return String.format("Libro{id=%d, titulo='%s', isbn='%s', anio=%d, stock=%d, autorId=%d}",
                id, titulo, isbn, anio, stock, autorId);
    }
}
