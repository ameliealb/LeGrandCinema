package dao;

import model.Tarif;

import java.util.List;

public interface TarifDao {
    List<Tarif> consulter();
    Tarif rechercherParId(int id);
    Tarif rechercherParLibelle(String libelle);
    boolean ajouter(Tarif tarif);
    boolean modifier(Tarif tarif);
    boolean supprimer(Tarif tarif );
}