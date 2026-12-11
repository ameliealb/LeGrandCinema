package dao;

import model.Client;

import java.util.List;

public interface ClientDao {
    List<Client> consulter();
    Client rechercherParId(int id);
    List<Client> rechercherParNomEtPrenom(String prenom, String nom);
    boolean ajouter(Client c);
    boolean modifier(Client c);
    boolean supprimer(Client c);

}