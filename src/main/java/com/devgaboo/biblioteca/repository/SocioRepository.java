package com.devgaboo.biblioteca.repository;

import com.devgaboo.biblioteca.exception.BibliotecaException;
import com.devgaboo.biblioteca.model.Socio;
import com.devgaboo.biblioteca.util.DatabaseConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class SocioRepository {

    public Socio save(Socio socio) {
        String sql = "INSERT INTO socio (nombre, email) VALUES (?, ?) RETURNING id, fecha_alta";
        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, socio.getNombre());
            ps.setString(2, socio.getEmail());

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    socio.setId(rs.getInt("id"));
                    socio.setFechaAlta(rs.getDate("fecha_alta").toLocalDate());
                }
            }
            return socio;
        } catch (SQLException e) {
            throw new BibliotecaException("Error al guardar socio: " + e.getMessage(), e);
        }
    }

    public Optional<Socio> findById(int id) {
        String sql = "SELECT * FROM socio WHERE id = ?";
        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return Optional.of(mapRow(rs));
                return Optional.empty();
            }
        } catch (SQLException e) {
            throw new BibliotecaException("Error al buscar socio: " + e.getMessage(), e);
        }
    }

    public Optional<Socio> findById(Connection con, int id) throws SQLException {
        String sql = "SELECT * FROM socio WHERE id = ?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return Optional.of(mapRow(rs));
                return Optional.empty();
            }
        }
    }

    public List<Socio> findAll() {
        String sql = "SELECT * FROM socio ORDER BY nombre";
        List<Socio> socios = new ArrayList<>();
        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) socios.add(mapRow(rs));
            return socios;
        } catch (SQLException e) {
            throw new BibliotecaException("Error al listar socios: " + e.getMessage(), e);
        }
    }

    public void update(Socio socio) {
        String sql = "UPDATE socio SET nombre = ?, email = ? WHERE id = ?";
        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, socio.getNombre());
            ps.setString(2, socio.getEmail());
            ps.setInt(3, socio.getId());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new BibliotecaException("Error al actualizar socio: " + e.getMessage(), e);
        }
    }



    public void deleteById(int id) {
        String sql = "DELETE FROM socio WHERE id = ?";
        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new BibliotecaException("Error al eliminar socio: " + e.getMessage(), e);
        }
    }

    private Socio mapRow(ResultSet rs) throws SQLException {
        return new Socio(
                rs.getInt("id"),
                rs.getString("nombre"),
                rs.getString("email"),
                rs.getDate("fecha_alta").toLocalDate()
        );
    }
}
