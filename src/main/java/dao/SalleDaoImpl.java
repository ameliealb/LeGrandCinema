package dao;

import model.Salle;
import model.Equipement;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class SalleDaoImpl implements SalleDao {

    private final Connection connection;

    public SalleDaoImpl(Connection connection) { this.connection = connection ;}

    @Override
    public List<Salle> consulter() {
        List<Salle> salles = new ArrayList<>();
        try (PreparedStatement pst = connection.prepareStatement("SELECT * FROM salle ORDER BY id");
             ResultSet rs = pst.executeQuery()) {
            while (rs.next()) {
                Salle s = new Salle(
                        rs.getInt("id_salle"),
                        rs.getString("nom"),
                        rs.getInt("capacite"),
                        Equipement.valueOf(rs.getString("equipement"))
                );
                salles.add(s);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return salles;
    }

    @Override
    public boolean ajouter(Salle s) {
        String sql = """
            INSERT INTO salle (nom, capacite, equipement)
            VALUES (?, ?, ?)""";
        try (PreparedStatement pst = connection.prepareStatement(sql)) {
            pst.setString(1, s.getNom());
            pst.setInt(2, s.getCapacite());
            pst.setString(3, s.getEquipement().name());
            return pst.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public boolean modifier(Salle s) {
        String sql = """
            UPDATE salle SET nom = ?, capacite = ?, equipement = ?
            WHERE id_salle = ?""";
        try (PreparedStatement pst = connection.prepareStatement(sql)) {
            pst.setString(1, s.getNom());
            pst.setInt(2, s.getCapacite());
            pst.setString(5, s.getEquipement().name());
            pst.setInt(6, s.getIdSalle());
            return pst.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public boolean supprimer(Salle s) {
        try (PreparedStatement pst = connection.prepareStatement(
                "DELETE FROM salle WHERE id_salle = ?")) {
            pst.setInt(1, s.getIdSalle());
            return pst.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
