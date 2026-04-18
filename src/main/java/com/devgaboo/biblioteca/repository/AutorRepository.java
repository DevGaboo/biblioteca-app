package com.devgaboo.biblioteca.repository;

import com.devgaboo.biblioteca.exception.BibliotecaException;
import com.devgaboo.biblioteca.model.Autor;
import com.devgaboo.biblioteca.util.DatabaseConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class AutorRepository {

    public Autor save(Autor autor) {
        String sql = "INSERT INTO autor (nombre, nacionalidad) VALUES (?, ?) RETURNING id";
        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, autor.getNombre());
            ps.setString(2, autor.getNacionalidad());

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    autor.setId(rs.getInt("id"));
                }
            }
            return autor;
        } catch (SQLException e) {
            throw new BibliotecaException("Error al guardar autor: " + e.getMessage(), e);
        }
    }

    public Optional<Autor> findById(int id) {
        String sql = "SELECT * FROM autor WHERE id = ?";
        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return Optional.of(mapRow(rs));
                return Optional.empty();
            }
        } catch (SQLException e) {
            throw new BibliotecaException("Error al buscar autor: " + e.getMessage(), e);
        }
    }

    public List<Autor> findAll() {
        String sql = "SELECT * FROM autor ORDER BY nombre";
        List<Autor> autores = new ArrayList<>();
        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) autores.add(mapRow(rs));
            return autores;
        } catch (SQLException e) {
            throw new BibliotecaException("Error al listar autores: " + e.getMessage(), e);
        }
    }

    public void update(Autor autor) {
        String sql = "UPDATE autor SET nombre = ?, nacionalidad = ? WHERE id = ?";
        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, autor.getNombre());
            ps.setString(2, autor.getNacionalidad());
            ps.setInt(3, autor.getId());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new BibliotecaException("Error al actualizar autor: " + e.getMessage(), e);
        }
    }

    public void deleteById(int id) {
        String sql = "DELETE FROM autor WHERE id = ?";
        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new BibliotecaException("Error al eliminar autor: " + e.getMessage(), e);
        }
    }

    private Autor mapRow(ResultSet rs) throws SQLException {
        return new Autor(
                rs.getInt("id"),
                rs.getString("nombre"),
                rs.getString("nacionalidad")
        );
    }
}
