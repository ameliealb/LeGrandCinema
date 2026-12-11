package dao;

import model.Seance;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public interface SeanceDao {
    List<Seance> consulter();
    boolean ajouter(Seance s);
    Seance rechercherParId(int idSeance);
    List<Seance> trouverParJour(LocalDate jour);
    int compterChevauchements(int idSalle, LocalDateTime debut, LocalDateTime fin);
    int placesLibres(int idSeance);
}