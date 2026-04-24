package com.ejemplo;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Data Access Object para la gestión de libros en la base de datos
 */
public class BibliotecaDAO {
    private static final String URL = "jdbc:mysql://localhost:3306/biblioteca";
    private static final String USER = "root";
    private static final String PASSWORD = "";

    /**
     * Obtiene la conexión a la base de datos
     */
    public static Connection getConexion() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    /**
     * Obtiene todos los libros de la base de datos
     */
    public List<Libro> obtenerTodosLibros() {
        List<Libro> libros = new ArrayList<>();
        String query = "SELECT * FROM libros";

        try (Connection conn = getConexion();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {

            while (rs.next()) {
                Libro libro = new Libro(
                        rs.getInt("id"),
                        rs.getString("titulo"),
                        rs.getString("autor"),
                        rs.getInt("anio_publicacion"),
                        rs.getBoolean("disponible")
                );
                libros.add(libro);
            }
        } catch (SQLException e) {
            System.err.println("Error al obtener libros: " + e.getMessage());
        }
        return libros;
    }

    /**
     * Busca un libro por título
     */
    public List<Libro> buscarPorTitulo(String titulo) {
        List<Libro> libros = new ArrayList<>();
        String query = "SELECT * FROM libros WHERE titulo LIKE ?";

        try (Connection conn = getConexion();
             PreparedStatement pstmt = conn.prepareStatement(query)) {

            pstmt.setString(1, "%" + titulo + "%");
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    Libro libro = new Libro(
                            rs.getInt("id"),
                            rs.getString("titulo"),
                            rs.getString("autor"),
                            rs.getInt("anio_publicacion"),
                            rs.getBoolean("disponible")
                    );
                    libros.add(libro);
                }
            }
        } catch (SQLException e) {
            System.err.println("Error al buscar libro: " + e.getMessage());
        }
        return libros;
    }

    /**
     * Agrega un nuevo libro a la base de datos
     */
    public boolean agregarLibro(String titulo, String autor, int anioPublicacion) {
        String query = "INSERT INTO libros (titulo, autor, anio_publicacion, disponible) VALUES (?, ?, ?, ?)";

        try (Connection conn = getConexion();
             PreparedStatement pstmt = conn.prepareStatement(query)) {

            pstmt.setString(1, titulo);
            pstmt.setString(2, autor);
            pstmt.setInt(3, anioPublicacion);
            pstmt.setBoolean(4, true);

            int rowsInserted = pstmt.executeUpdate();
            return rowsInserted > 0;
        } catch (SQLException e) {
            System.err.println("Error al agregar libro: " + e.getMessage());
            return false;
        }
    }

    /**
     * Elimina un libro de la base de datos
     */
    public boolean eliminarLibro(int id) {
        String query = "DELETE FROM libros WHERE id = ?";

        try (Connection conn = getConexion();
             PreparedStatement pstmt = conn.prepareStatement(query)) {

            pstmt.setInt(1, id);
            int rowsDeleted = pstmt.executeUpdate();
            return rowsDeleted > 0;
        } catch (SQLException e) {
            System.err.println("Error al eliminar libro: " + e.getMessage());
            return false;
        }
    }

    /**
     * Actualiza la disponibilidad de un libro
     */
    public boolean actualizarDisponibilidad(int id, boolean disponible) {
        String query = "UPDATE libros SET disponible = ? WHERE id = ?";

        try (Connection conn = getConexion();
             PreparedStatement pstmt = conn.prepareStatement(query)) {

            pstmt.setBoolean(1, disponible);
            pstmt.setInt(2, id);

            int rowsUpdated = pstmt.executeUpdate();
            return rowsUpdated > 0;
        } catch (SQLException e) {
            System.err.println("Error al actualizar disponibilidad: " + e.getMessage());
            return false;
        }
    }

    /**
     * Obtiene un libro por su ID
     */
    public Libro obtenerPorId(int id) {
        String query = "SELECT * FROM libros WHERE id = ?";

        try (Connection conn = getConexion();
             PreparedStatement pstmt = conn.prepareStatement(query)) {

            pstmt.setInt(1, id);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return new Libro(
                            rs.getInt("id"),
                            rs.getString("titulo"),
                            rs.getString("autor"),
                            rs.getInt("anio_publicacion"),
                            rs.getBoolean("disponible")
                    );
                }
            }
        } catch (SQLException e) {
            System.err.println("Error al obtener libro: " + e.getMessage());
        }
        return null;
    }
}
