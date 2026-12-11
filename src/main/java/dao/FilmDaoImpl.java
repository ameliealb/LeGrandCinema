package dao;

import model.Classification;
import model.Film;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class FilmDaoImpl implements FilmDao {

    private final Connection connection;

    public FilmDaoImpl(Connection connection) {
        this.connection = connection;
    }

    @Override
    public List<Film> consulter() {
        List<Film> films = new ArrayList<>();
        try (PreparedStatement pst = connection.prepareStatement("SELECT * FROM film ORDER BY titre");
             ResultSet rs = pst.executeQuery()) {
            while (rs.next()) {
                Film f = new Film(
                        rs.getInt("id_film"),
                        rs.getString("titre"),
                        rs.getInt("duree_min"),
                        rs.getString("genre"),
                        rs.getString("realisateur"),
                        Classification.valueOf(rs.getString("classification"))
                );
                films.add(f);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return films;
    }

    @Override
    public boolean ajouter(Film f) {
        String sql = """
            INSERT INTO film (titre, duree_min, genre, realisateur, classification)
            VALUES (?, ?, ?, ?, ?)""";
        try (PreparedStatement pst = connection.prepareStatement(sql)) {
            pst.setString(1, f.getTitre());
            pst.setInt(2, f.getDureeMin());
            pst.setString(3, f.getGenre());
            pst.setString(4, f.getRealisateur());
            pst.setString(5, f.getClassification().name());
            return pst.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<Film> rechercherParTitre(String titre) {
        List<Film> films = new ArrayList<>();
        try (PreparedStatement pst = connection.prepareStatement(
                "SELECT * FROM film WHERE titre LIKE ?")) {
            pst.setString(1, "%" + titre + "%");
            try (ResultSet rs = pst.executeQuery()) {
                while (rs.next()) {
                    Film f = new Film(
                            rs.getInt("id_film"),
                            rs.getString("titre"),
                            rs.getInt("duree_min"),
                            rs.getString("genre"),
                            rs.getString("realisateur"),
                            Classification.valueOf(rs.getString("classification"))
                    );
                    films.add(f);
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return films;
    }

    @Override
    public List<Film> rechercherParGenre(String genre) {
        List<Film> films = new ArrayList<>();
        try (PreparedStatement pst = connection.prepareStatement(
                "SELECT * FROM film WHERE genre = ?")) {
            pst.setString(1, genre);
            try (ResultSet rs = pst.executeQuery()) {
                while (rs.next()) {
                    Film f = new Film(
                            rs.getInt("id_film"),
                            rs.getString("titre"),
                            rs.getInt("duree_min"),
                            rs.getString("genre"),
                            rs.getString("realisateur"),
                            Classification.valueOf(rs.getString("classification"))
                    );
                    films.add(f);
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return films;
    }

    @Override
    public boolean modifier(Film f) {
        String sql = """
            UPDATE film SET titre = ?, duree_min = ?, genre = ?, realisateur = ?, classification = ?
            WHERE id_film = ?""";
        try (PreparedStatement pst = connection.prepareStatement(sql)) {
            pst.setString(1, f.getTitre());
            pst.setInt(2, f.getDureeMin());
            pst.setString(3, f.getGenre());
            pst.setString(4, f.getRealisateur());
            pst.setString(5, f.getClassification().name());
            pst.setInt(6, f.getIdFilm());
            return pst.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public boolean supprimer(Film f) {
        try (PreparedStatement pst = connection.prepareStatement(
                "DELETE FROM film WHERE id_film = ?")) {
            pst.setInt(1, f.getIdFilm());
            return pst.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
