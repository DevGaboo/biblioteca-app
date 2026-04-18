package com.devgaboo.biblioteca.service;

import com.devgaboo.biblioteca.exception.BibliotecaException;
import com.devgaboo.biblioteca.model.Libro;
import com.devgaboo.biblioteca.model.Prestamo;
import com.devgaboo.biblioteca.model.Socio;
import com.devgaboo.biblioteca.repository.LibroRepository;
import com.devgaboo.biblioteca.repository.PrestamoRepository;
import com.devgaboo.biblioteca.repository.SocioRepository;
import com.devgaboo.biblioteca.util.DatabaseConnection;

import java.sql.Connection;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;

public class PrestamoService {

    private final PrestamoRepository prestamoRepository;
    private final LibroRepository libroRepository;
    private final SocioRepository socioRepository;



    public PrestamoService(PrestamoRepository prestamoRepository,
                           LibroRepository libroRepository,
                           SocioRepository socioRepository) {
        this.prestamoRepository = prestamoRepository;
        this.libroRepository = libroRepository;
        this.socioRepository = socioRepository;
    }





    /// //////////////////////////



    public Prestamo registrarPrestamo(int libroId, int socioId) {
        Connection con = null;
        try {
            con = DatabaseConnection.getConnection();
            con.setAutoCommit(false);

            Libro libro = libroRepository.findById(con, libroId)
                    .orElseThrow(() -> new BibliotecaException("Libro con id " + libroId + " no encontrado"));

            if (libro.getStock() <= 0) {
                throw new BibliotecaException("El libro '" + libro.getTitulo() + "' no tiene ejemplares disponibles");
            }

            Socio socio = socioRepository.findById(con, socioId)
                    .orElseThrow(() -> new BibliotecaException("Socio con id " + socioId + " no encontrado"));

            libroRepository.updateStock(con, libroId, -1);

            Prestamo prestamo = new Prestamo(libroId, socioId);
            prestamoRepository.save(con, prestamo);

            con.commit();
            return prestamo;

        } catch (SQLException e) {
            rollback(con);
            throw new BibliotecaException("Error al registrar prestamo: " + e.getMessage(), e);
        } catch (RuntimeException e) {
            rollback(con);
            throw e;
        } finally {
            closeQuietly(con);
        }
    }


    /// //////////////////




    public void registrarDevolucion(int prestamoId) {
        Connection con = null;
        try {
            con = DatabaseConnection.getConnection();
            con.setAutoCommit(false);

            Prestamo prestamo = prestamoRepository.findById(con, prestamoId)
                    .orElseThrow(() -> new BibliotecaException("Prestamo con id " + prestamoId + " no encontrado"));

            if (!prestamo.estaActivo()) {
                throw new BibliotecaException("El prestamo ya fue devuelto");
            }

            libroRepository.updateStock(con, prestamo.getLibroId(), +1);
            prestamoRepository.registrarDevolucion(con, prestamoId, LocalDate.now());

            con.commit();

        } catch (SQLException e) {
            rollback(con);
            throw new BibliotecaException("Error al registrar devolucion: " + e.getMessage(), e);
        } catch (RuntimeException e) {
            rollback(con);
            throw e;
        } finally {
            closeQuietly(con);
        }
    }


    /// //////////////////

    public List<Prestamo> listarActivos() {
        return prestamoRepository.findActivos();
    }

    public List<Prestamo> listarTodos() {
        return prestamoRepository.findAll();
    }

    private void rollback(Connection con) {
        if (con == null) return;
        try {
            con.rollback();
        } catch (SQLException ex) {
            System.err.println("Error en rollback: " + ex.getMessage());
        }
    }



    ///  //////////////////




    private void closeQuietly(Connection con) {
        if (con == null) return;
        try {
            con.setAutoCommit(true);
            con.close();
        } catch (SQLException ignored) {
        }
    }
}