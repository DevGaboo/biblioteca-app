package com.devgaboo.biblioteca.exception;

// Esta excepcion es para el dominio base
// de la bilioteca, asi no se fuerza try catch en toda la app

public class BibliotecaException extends RuntimeException {

    public BibliotecaException(String mensaje) {
        super(mensaje);
    }

    public BibliotecaException(String mensaje, Throwable causa) {
        super(mensaje, causa);
    }
}
