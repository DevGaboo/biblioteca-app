package com.devgaboo.biblioteca.repository;

import com.devgaboo.biblioteca.exception.BibliotecaException;
import com.devgaboo.biblioteca.model.Prestamo;
import com.devgaboo.biblioteca.util.DatabaseConnection;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class PrestamoRepository {

    /**
     * Inserta un prestamo usando una conexion externa (transaccional).
     */
    public Prestamo save(Connection con, Prestamo prestamo) throws SQLException {
        String sql = "INSERT INTO prestamo (libro_id, socio_id) VALUES (?, ?) " +
                     "RETURNING id, fecha_prestamo";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, prestamo.getLibroId());
            ps.setInt(2, prestamo.getSocioId());

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    prestamo.setId(rs.getInt("id"));
                    prestamo.setFechaPrestamo(rs.getDate("fecha_prestamo").toLocalDate());
                }
            }
            return prestamo;
        }
    }

    public Optional<Prestamo> findById(Connection con, int id) throws SQLException {
        String sql = "SELECT * FROM prestamo WHERE id = ?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return Optional.of(mapRow(rs));
                return Optional.empty();
            }
        }
    }

    public Optional<Prestamo> findById(int id) {
        try (Connection con = DatabaseConnection.getConnection()) {
            return findById(con, id);
        } catch (SQLException e) {
            throw new BibliotecaException("Error al buscar prestamo: " + e.getMessage(), e);
        }
    }

    public List<Prestamo> findAll() {
        String sql = "SELECT * FROM prestamo ORDER BY fecha_prestamo DESC";
        List<Prestamo> prestamos = new ArrayList<>();
        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) prestamos.add(mapRow(rs));
            return prestamos;
        } catch (SQLException e) {
            throw new BibliotecaException("Error al listar prestamos: " + e.getMessage(), e);
        }
    }

    public List<Prestamo> findActivos() {
        String sql = "SELECT * FROM prestamo WHERE fecha_devolucion IS NULL " +
                     "ORDER BY fecha_prestamo DESC";
        List<Prestamo> prestamos = new ArrayList<>();
        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) prestamos.add(mapRow(rs));
            return prestamos;
        } catch (SQLException e) {
            throw new BibliotecaException("Error al listar prestamos activos: " + e.getMessage(), e);
        }
    }

    /**
     * Registra la devolucion de un prestamo usando una conexion externa (transaccional).
     */
    public void registrarDevolucion(Connection con, int prestamoId, LocalDate fecha) throws SQLException {
        String sql = "UPDATE prestamo SET fecha_devolucion = ? WHERE id = ?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setDate(1, Date.valueOf(fecha));
            ps.setInt(2, prestamoId);
            ps.executeUpdate();
        }
    }

    private Prestamo mapRow(ResultSet rs) throws SQLException {
        Date devolucion = rs.getDate("fecha_devolucion");
        return new Prestamo(
                rs.getInt("id"),
                rs.getInt("libro_id"),
                rs.getInt("socio_id"),
                rs.getDate("fecha_prestamo").toLocalDate(),
                devolucion != null ? devolucion.toLocalDate() : null
        );
    }
}
