import dao.FilmDao;
import dao.FilmDaoImpl;
import model.Film;
import util.ConnectionFactory;

import java.sql.SQLException;

public class Main {

    public static void main(String[] args) {
        try {
            FilmDao dao = new FilmDaoImpl(ConnectionFactory.getInstance());
            for (Film f : dao.consulter()) {
                System.out.println(f);
            }
        } catch (SQLException e) {
            System.out.println("Erreur de connexion : " + e.getMessage());
        }
    }
}