package com.devgaboo.biblioteca.repository;

import com.devgaboo.biblioteca.exception.BibliotecaException;
import com.devgaboo.biblioteca.model.Libro;
import com.devgaboo.biblioteca.util.DatabaseConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;



public class LibroRepository {

    public Libro save(Libro libro) {


        String sql = "INSERT INTO libro (titulo, isbn, anio, stock, autor_id) " +
                "VALUES (?, ?, ?, ?, ?) RETURNING id";


        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, libro.getTitulo());
            ps.setString(2, libro.getIsbn());
            ps.setObject(3, libro.getAnio(), Types.INTEGER);
            ps.setInt(4, libro.getStock());
            ps.setInt(5, libro.getAutorId());

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    libro.setId(rs.getInt("id"));
                }
            }
            return libro;
        } catch (SQLException e) {
            throw new BibliotecaException("Error al guardar libro: " + e.getMessage(), e);
        }
    }


/// /////////////////////////////

    public Optional<Libro> findById(int id) {
        String sql = "SELECT * FROM libro WHERE id = ?";
        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(mapRow(rs));
                }
                return Optional.empty();
            }
        } catch (SQLException e) {
            throw new BibliotecaException("Error al buscar libro: " + e.getMessage(), e);
        }
    }

    /// ////////////////////////////////////

    public Optional<Libro> findById(Connection con, int id) throws SQLException {
        String sql = "SELECT * FROM libro WHERE id = ?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(mapRow(rs));
                }
                return Optional.empty();
            }
        }
    }


    /// //////////////////////////////////////////////


    public List<Libro> findAll() {
        String sql = "SELECT * FROM libro ORDER BY titulo";
        List<Libro> libros = new ArrayList<>();
        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                libros.add(mapRow(rs));
            }
            return libros;
        } catch (SQLException e) {
            throw new BibliotecaException("Error al listar libros: " + e.getMessage(), e);
        }
    }



    /// ///////////////////////////////////////////


    public void update(Libro libro) {
        String sql = "UPDATE libro SET titulo = ?, isbn = ?, anio = ?, stock = ?, autor_id = ? " +
                "WHERE id = ?";
        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, libro.getTitulo());
            ps.setString(2, libro.getIsbn());
            ps.setObject(3, libro.getAnio(), Types.INTEGER);
            ps.setInt(4, libro.getStock());
            ps.setInt(5, libro.getAutorId());
            ps.setInt(6, libro.getId());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new BibliotecaException("Error al actualizar libro: " + e.getMessage(), e);
        }
    }


    /// ////////////////////////////////////////////////
    public void updateStock(Connection con, int libroId, int delta) throws SQLException {
        String sql = "UPDATE libro SET stock = stock + ? WHERE id = ?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, delta);
            ps.setInt(2, libroId);
            ps.executeUpdate();
        }
    }

    public void deleteById(int id) {
        String sql = "DELETE FROM libro WHERE id = ?";
        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new BibliotecaException("Error al eliminar libro: " + e.getMessage(), e);
        }
    }

    private Libro mapRow(ResultSet rs) throws SQLException {
        return new Libro(
                rs.getInt("id"),
                rs.getString("titulo"),
                rs.getString("isbn"),
                rs.getObject("anio", Integer.class),
                rs.getInt("stock"),
                rs.getInt("autor_id")
        );
    }
}
