package dao;

import model.Salle;

import java.util.List;

public interface SalleDao {
    List<Salle> consulter();
    boolean ajouter(Salle s);
    boolean modifier(Salle s);
    boolean supprimer(Salle s);
}