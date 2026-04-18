package com.devgaboo.biblioteca;

import com.devgaboo.biblioteca.exception.BibliotecaException;
import com.devgaboo.biblioteca.model.Autor;
import com.devgaboo.biblioteca.model.Libro;
import com.devgaboo.biblioteca.model.Prestamo;
import com.devgaboo.biblioteca.model.Socio;
import com.devgaboo.biblioteca.repository.AutorRepository;
import com.devgaboo.biblioteca.repository.LibroRepository;
import com.devgaboo.biblioteca.repository.PrestamoRepository;
import com.devgaboo.biblioteca.repository.SocioRepository;
import com.devgaboo.biblioteca.service.AutorService;
import com.devgaboo.biblioteca.service.LibroService;
import com.devgaboo.biblioteca.service.PrestamoService;
import com.devgaboo.biblioteca.service.SocioService;

import java.util.List;
import java.util.Scanner;

   //El punto de entrada es un menu interactivo por consola
 //Aqui hacemos la inyeccion de dependencias a mano
  // Se crean los repositorios y se pasan a los servicios
//El menu solo habla con los servicios.

public class App {

    private final Scanner scanner = new Scanner(System.in);
    private final LibroService libroService;
    private final AutorService autorService;
    private final SocioService socioService;
    private final PrestamoService prestamoService;

    public App() {
        // Wiring manual
        LibroRepository libroRepo = new LibroRepository();
        AutorRepository autorRepo = new AutorRepository();
        SocioRepository socioRepo = new SocioRepository();
        PrestamoRepository prestamoRepo = new PrestamoRepository();

        this.libroService = new LibroService(libroRepo);
        this.autorService = new AutorService(autorRepo);
        this.socioService = new SocioService(socioRepo);
        this.prestamoService = new PrestamoService(prestamoRepo, libroRepo, socioRepo);
    }

    public static void main(String[] args) {
        new App().ejecutar();
    }

    public void ejecutar() {
        System.out.println("=== Sistema de Gestion de Biblioteca ===");
        boolean salir = false;
        while (!salir) {
            mostrarMenuPrincipal();
            int opcion = leerEntero("Opcion: ");
            try {
                switch (opcion) {
                    case 1 -> menuLibros();
                    case 2 -> menuAutores();
                    case 3 -> menuSocios();
                    case 4 -> menuPrestamos();
                    case 0 -> salir = true;
                    default -> System.out.println("Opcion no valida.");
                }
            } catch (BibliotecaException | IllegalArgumentException e) {
                System.out.println("ERROR: " + e.getMessage());
            }
        }
        System.out.println("Hasta pronto!");
    }

    private void mostrarMenuPrincipal() {
        System.out.println("\n--- MENU PRINCIPAL ---");
        System.out.println("1. Libros");
        System.out.println("2. Autores");
        System.out.println("3. Socios");
        System.out.println("4. Prestamos");
        System.out.println("0. Salir");
    }

    // EL MENU PRINCIPAL DE LOS LIBROS
    private void menuLibros() {
        System.out.println("\n--- LIBROS ---");
        System.out.println("1. Listar");
        System.out.println("2. Crear");
        System.out.println("3. Actualizar");
        System.out.println("4. Eliminar");
        System.out.println("0. Volver");
        int op = leerEntero("Opcion: ");
        switch (op) {
            case 1 -> libroService.listar().forEach(System.out::println);
            case 2 -> crearLibro();
            case 3 -> actualizarLibro();
            case 4 -> {
                int id = leerEntero("ID a eliminar: ");
                libroService.eliminar(id);
                System.out.println("Libro eliminado.");
            }
            case 0 -> {}
            default -> System.out.println("Opcion no valida.");
        }
    }

    private void crearLibro() {
        String titulo = leerTexto("Titulo: ");
        String isbn = leerTexto("ISBN: ");
        int anio = leerEntero("Anio: ");
        int stock = leerEntero("Stock: ");
        int autorId = leerEntero("ID de autor: ");
        Libro creado = libroService.crear(new Libro(titulo, isbn, anio, stock, autorId));
        System.out.println("Creado: " + creado);
    }

    private void actualizarLibro() {
        int id = leerEntero("ID a actualizar: ");
        Libro actual = libroService.obtener(id);
        System.out.println("Actual: " + actual);
        actual.setTitulo(leerTexto("Nuevo titulo: "));
        actual.setIsbn(leerTexto("Nuevo ISBN: "));
        actual.setAnio(leerEntero("Nuevo anio: "));
        actual.setStock(leerEntero("Nuevo stock: "));
        actual.setAutorId(leerEntero("Nuevo autor ID: "));
        libroService.actualizar(actual);
        System.out.println("Actualizado.");
    }

    //MENU PARA AUTORES
    private void menuAutores() {
        System.out.println("\n--- AUTORES ---");
        System.out.println("1. Listar");
        System.out.println("2. Crear");
        System.out.println("3. Actualizar");
        System.out.println("4. Eliminar");
        System.out.println("0. Volver");
        int op = leerEntero("Opcion: ");
        switch (op) {
            case 1 -> autorService.listar().forEach(System.out::println);
            case 2 -> {
                String nombre = leerTexto("Nombre: ");
                String nac = leerTexto("Nacionalidad: ");
                Autor creado = autorService.crear(new Autor(nombre, nac));
                System.out.println("Creado: " + creado);
            }
            case 3 -> {
                int id = leerEntero("ID: ");
                Autor actual = autorService.obtener(id);
                System.out.println("Actual: " + actual);
                actual.setNombre(leerTexto("Nuevo nombre: "));
                actual.setNacionalidad(leerTexto("Nueva nacionalidad: "));
                autorService.actualizar(actual);
                System.out.println("Actualizado.");
            }
            case 4 -> {
                int id = leerEntero("ID a eliminar: ");
                autorService.eliminar(id);
                System.out.println("Autor eliminado.");
            }
            case 0 -> {}
            default -> System.out.println("Opcion no valida.");
        }
    }

    //MENU DE SOCIOS
    private void menuSocios() {
        System.out.println("\n--- SOCIOS ---");
        System.out.println("1. Listar");
        System.out.println("2. Crear");
        System.out.println("3. Actualizar");
        System.out.println("4. Eliminar");
        System.out.println("0. Volver");
        int op = leerEntero("Opcion: ");
        switch (op) {
            case 1 -> socioService.listar().forEach(System.out::println);
            case 2 -> {
                String nombre = leerTexto("Nombre: ");
                String email = leerTexto("Email: ");
                Socio creado = socioService.crear(new Socio(nombre, email));
                System.out.println("Creado: " + creado);
            }
            case 3 -> {
                int id = leerEntero("ID: ");
                Socio actual = socioService.obtener(id);
                System.out.println("Actual: " + actual);
                actual.setNombre(leerTexto("Nuevo nombre: "));
                actual.setEmail(leerTexto("Nuevo email: "));
                socioService.actualizar(actual);
                System.out.println("Actualizado.");
            }
            case 4 -> {
                int id = leerEntero("ID a eliminar: ");
                socioService.eliminar(id);
                System.out.println("Socio eliminado.");
            }
            case 0 -> {}
            default -> System.out.println("Opcion no valida.");
        }
    }

    //MENU DE LOS PRESTAMOS
    private void menuPrestamos() {
        System.out.println("\n--- PRESTAMOS ---");
        System.out.println("1. Listar activos");
        System.out.println("2. Listar todos");
        System.out.println("3. Registrar prestamo");
        System.out.println("4. Registrar devolucion");
        System.out.println("0. Volver");
        int op = leerEntero("Opcion: ");
        switch (op) {
            case 1 -> {
                List<Prestamo> activos = prestamoService.listarActivos();
                if (activos.isEmpty()) System.out.println("No hay prestamos activos.");
                else activos.forEach(System.out::println);
            }
            case 2 -> prestamoService.listarTodos().forEach(System.out::println);
            case 3 -> {
                int libroId = leerEntero("ID del libro: ");
                int socioId = leerEntero("ID del socio: ");
                Prestamo p = prestamoService.registrarPrestamo(libroId, socioId);
                System.out.println("Prestamo registrado: " + p);
            }
            case 4 -> {
                int id = leerEntero("ID del prestamo a devolver: ");
                prestamoService.registrarDevolucion(id);
                System.out.println("Devolucion registrada.");
            }
            case 0 -> {}
            default -> System.out.println("Opcion no valida.");
        }
    }



    /// /////////////////////////////////////////


    private String leerTexto(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    private int leerEntero(String prompt) {
        while (true) {
            System.out.print(prompt);
            String linea = scanner.nextLine().trim();
            try {
                return Integer.parseInt(linea);
            } catch (NumberFormatException e) {
                System.out.println("Introduce un numero valido.");
            }
        }
    }
}
