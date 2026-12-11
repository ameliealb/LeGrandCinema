package dao;

import model.Classification;
import model.Equipement;
import model.Film;
import model.Salle;
import model.Seance;

import java.sql.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class SeanceDaoImpl implements SeanceDao {

    private final Connection connection;

    public SeanceDaoImpl(Connection connection) {
        this.connection = connection;
    }


    @Override
    public List<Seance> consulter() {
        List<Seance> seances = new ArrayList<>();
        PreparedStatement pst = null;
        ResultSet rs = null;

        try {
            pst = this.connection.prepareStatement("""
                SELECT se.id_seance, se.debut, se.fin, se.version,
                       f.id_film, f.titre, f.duree_min, f.genre, f.realisateur, f.classification,
                       sa.id_salle, sa.nom, sa.capacite, sa.equipement
                FROM seance se
                JOIN film f   ON f.id_film = se.id_film
                JOIN salle sa ON sa.id_salle = se.id_salle
                ORDER BY se.debut""");
            rs = pst.executeQuery();

            while (rs.next()) {
                Film f = new Film(

                        rs.getInt("id_film"),
                        rs.getString("titre"),
                        rs.getInt("duree_min"),
                        rs.getString("genre"),
                        rs.getString("realisateur"),
                        Classification.valueOf(rs.getString("classification")));
                Salle sa = new Salle(
                        rs.getInt("id_salle"),
                        rs.getString("nom"),
                        rs.getInt("capacite"),
                        Equipement.valueOf(rs.getString("equipement"));
                Seance s = new Seance(
                        rs.getInt("id_seance"),
                        f,
                        sa,
                        rs.getDate("debut").toLocalDateTime(),
                        rs.getDate("fin").toLocalDateTime(),
                        rs.getString("version"));
                seances.add(s);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
            try {
                if (rs != null) rs.close();
                if (pst != null) pst.close();
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        }
        return seances;
    }

    @Override
    public boolean ajouter(Seance s) {
        return false;
    }

    @Override
    public Seance rechercherParId(int idSeance) {
        return null;
    }

    @Override
    public List<Seance> trouverParJour(LocalDate jour) {
        return List.of();
    }

    @Override
    public int compterChevauchements(int idSalle, LocalDateTime debut, LocalDateTime fin) {
        return 0;
    }

    @Override
    public int placesLibres(int idSeance) {
        return 0;
    }
}