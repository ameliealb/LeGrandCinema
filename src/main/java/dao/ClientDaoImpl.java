package dao;

import model.Classification;
import model.Client;
import model.Film;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;


public class ClientDaoImpl implements ClientDao{

    private Connection connection;

    public ClientDaoImpl(Connection connection){
        this.connection=connection;
    }

    @Override
    public List<Client> consulter() {
        List<Client> clients = new ArrayList<>();
        try (PreparedStatement pst = connection.prepareStatement("SELECT * FROM client ORDER BY nom");
             ResultSet rs = pst.executeQuery()) {
            while (rs.next()) {
                Client c = new Client(
                        rs.getInt("id_client"),
                        rs.getString("nom"),
                        rs.getString("prenom"),
                        rs.getString("email"),
                        rs.getDate("date_naissance").toLocalDate()
                );
                clients.add(c);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return clients;
    }

        @Override
        public boolean ajouter(Client c)  {
            PreparedStatement pst=null;
            int row=0;
            try {
                PreparedStatement pst2 = this.connection.prepareStatement("""
                 INSERT INTO client(prenom, nom, email, date_naissance) values (?,?, ?,?)
                 """);

                pst2.setString(1,c.getPrenom());
                pst2.setString(2,c.getNom());
                pst2.setString(3,c.getEmail());
                pst.setDate(4, java.sql.Date.valueOf(c.getDateNaiss()));
                row= pst2.executeUpdate();
                System.out.println("ligne insérée:"+ row);

            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
            return Boolean.valueOf(row>0);

        }

        @Override
        public Client rechercherParId(int idClient) {

            try {
                PreparedStatement pst = this.connection.prepareStatement("""
                 SELECT * FROM client WHERE id_client = ?
                 """);
                pst.setInt(1, idClient);


                ResultSet rs = pst.executeQuery();
                if (rs.next()) {
                    return new Client(
                            rs.getInt("id_client"),
                            rs.getString("nom"),
                            rs.getString("prenom"),
                            rs.getString("email"),
                            rs.getDate("date_naissance").toLocalDate());
                }
                rs.close();
                pst.close();
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
            return null;
        }

        @Override
        public List<Client> rechercherParNomEtPrenom(String prenom, String nom) {
            List<Client> clients = new ArrayList<>();

            try {
                PreparedStatement pst = this.connection.prepareStatement("""
                 SELECT * FROM client WHERE prenom = ? AND nom = ?
                 """);
                pst.setString(1, prenom);
                pst.setString(2, nom);


                ResultSet rs = pst.executeQuery();
                if (rs.next()) {
                    Client c = new Client(
                            rs.getString("nom"),
                            rs.getString("prenom"),
                            rs.getString("email"),
                            rs.getDate("date_naissance").toLocalDate());
                    c.setIdClient(rs.getInt("id_client"));
                    clients.add(c);
                }
                rs.close();
                pst.close();
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
            return clients;
        }

        @Override
        public boolean modifier(Client c) {
            int row = 0;

            try {
                PreparedStatement pst = this.connection.prepareStatement("""
                 UPDATE client SET nom = ?, prenom = ?, email = ?,
                 date_naissance = ? WHERE id_client = ?
 """);

                pst.setString(1, c.getNom());
                pst.setString(2, c.getPrenom());
                pst.setString(3, c.getEmail());
                pst.setDate(4, java.sql.Date.valueOf(c.getDateNaiss()));
                pst.setInt(5, c.getIdClient());

                row = pst.executeUpdate();
                pst.close();
            } catch (SQLException ex) {
                throw new RuntimeException(ex);
            }
            return row > 0;
        }

        @Override
        public boolean supprimer(Client c) {
            int row = 0;
            try {
                PreparedStatement pst = this.connection.prepareStatement("""
                 DELETE FROM client WHERE id_client = ?
                 """);
                pst.setInt(1, c.getIdClient());
                row = pst.executeUpdate();
                pst.close();
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
            return row > 0;
        }
    }
