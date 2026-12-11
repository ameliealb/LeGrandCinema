package dao;

import model.Film;
import java.util.List;

public interface FilmDao {
    List<Film> consulter();
    boolean ajouter(Film f);
    List<Film> rechercherParTitre(String titre);
    List<Film> rechercherParGenre(String genre);
    boolean modifier(Film f);
    boolean supprimer(Film f);

}