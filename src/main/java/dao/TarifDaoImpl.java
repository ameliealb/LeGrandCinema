package dao;

import model.Tarif;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class TarifDaoImpl implements TarifDao {

    private Connection connection;

    public TarifDaoImpl(Connection connection) { this.connection = connection ; }

    @Override
    public boolean ajouter(Tarif t) {
        String sql = """
            INSERT INTO tarif (id_tarif, libelle, prix)
            VALUES (?, ?, ?)""";
        try (PreparedStatement pst = connection.prepareStatement(sql)) {
            pst.setInt(1, t.getIdtarif());
            pst.setString(2, t.getLibelle());
            pst.setBigDecimal(3, t.getPrix());
            return pst.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Tarif rechercherParLibelle(String libelle) {
        PreparedStatement pst = null;

        try{
            PreparedStatement pst1 = this.connection.prepareStatement("""
            SELECT * FROM tarif WHERE libelle = ?""");

            pst1.setString(1, libelle);
            ResultSet rs = pst1.executeQuery();
            rs.close();
            pst1.close();

        } catch (SQLException e){
            throw new RuntimeException(e);
        }
        return null;
    }
    @Override
    public Tarif rechercherParId(int id) {
        PreparedStatement pst = null;

        try{
            PreparedStatement pst1 = this.connection.prepareStatement("""
            SELECT * FROM tarif WHERE id_tarif = ?""");

            pst1.setInt(1, id);
            ResultSet rs = pst1.executeQuery();
            rs.close();
            pst1.close();

        } catch (SQLException e){
            throw new RuntimeException(e);
        }
        return null;
    }
    @Override
    public List<Tarif> consulter() {
        List<Tarif> tarifs = new ArrayList<>();
        try (PreparedStatement pst = connection.prepareStatement("SELECT * FROM tarif ORDER BY libelle");
             ResultSet rs = pst.executeQuery()) {
            while (rs.next()) {
                Tarif t = new Tarif(
                        rs.getInt("idtarif"),
                        rs.getString("libelle"),
                        rs.getBigDecimal("prix")
                        );
                tarifs.add(t);
            }
            rs.close();
            pst.close();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return tarifs;
    }
    @Override
    public boolean modifier(Tarif t) {
        String sql = """
            UPDATE tarif SET libelle = ?, prix = ?
            WHERE id_tarif = ?""";
        try (PreparedStatement pst = connection.prepareStatement(sql)) {
            pst.setString(1, t.getLibelle());
            pst.setBigDecimal(2, t.getPrix());
            pst.setInt(3, t.getIdtarif());
            return pst.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public boolean supprimer(Tarif t) {
        try (PreparedStatement pst = connection.prepareStatement(
                "DELETE FROM tarif WHERE id_tarif = ?")) {
            pst.setInt(1, t.getIdtarif());
            return pst.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}